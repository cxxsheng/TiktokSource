package com.bytedance.android.livesdk.gift.grouplive.component.repo;

import X.C07VH;
import X.C1486800ogV;
import X.C1635670sYc;
import X.C1643180skj;
import X.C1646500sq5;
import X.C1647210srE;
import X.C17G4;
import X.C17HY;
import X.C21209117sU;
import X.C2481609hD;
import X.InterfaceC1162704Zy;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdk.gift.grouplive.component.model.ContainerPosition;
import com.bytedance.android.livesdk.gift.grouplive.component.model.Layout;
import com.bytedance.android.livesdk.gift.model.GroupContainerData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class GroupComponentRepo implements C07VH {
    public final CompositeDisposable cd;
    public final GroupComponentDataStore dataStore;
    public long lastMessageCreateTime;
    public final C17G4 roomContext;
    public final InterfaceC1642330sjM roomDataService;
    public final InterfaceC1641580si9 roomMessageService;

    private final IRoom getRoom() {
        return this.roomDataService.k6();
    }

    @Override // X.C07VH
    public void onStop() {
        this.cd.clear();
    }

    private final boolean isGroupLive() {
        return C1647210srE.LIZLLL(getRoom());
    }

    public final void checkIsLiveGroup() {
        if (((Boolean) C1646500sq5.LIZIZ.getValue(null, C1646500sq5.LIZ[0])).booleanValue()) {
            handleMessage(true);
            return;
        }
        if (isGroupLive()) {
            getGroupContainerData();
            handleMessage(false);
        } else {
            if (isGroupLive()) {
                return;
            }
            handleMessage(true);
        }
    }

    @Override // X.C07VH
    public void onStart() {
        InterfaceC1162704Zy<IRoom> interactionDataPrepared = this.roomContext.getInteractionDataPrepared();
        if (interactionDataPrepared.getValue() != null) {
            checkIsLiveGroup();
            return;
        }
        Disposable disposableSubscribe = interactionDataPrepared.onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 296), BalanceExecutionNormalLow.ID));
        if (disposableSubscribe == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
    }

    private final void getGroupContainerData() {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(getRoom().getId()).toString());
        c1635670sYc.LIZ("anchor_id", getRoom().getAnchorId());
        this.cd.add(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/anchor/group_live/get_container/", TypesJVMKt.getJavaType(Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(GroupContainerData.class)))), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).subscribeOn(Schedulers.io()).map(new AFunctionS475S0100000_43(this, 46)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 294), BalanceExecutionNormalLow.ID), new AConsumerS130S0100000_43((Function1) AFLambdaS377S0000000_19.get$arr$(81), BalanceExecutionNormalLow.ID)));
    }

    public final boolean checkGroupContainerType(int i) {
        C21209117sU c21209117sULJIJI;
        GroupComponentDataStore groupComponentDataStore = this.dataStore;
        if (groupComponentDataStore.f.g != null && (c21209117sULJIJI = groupComponentDataStore.LJIJI()) != null && c21209117sULJIJI.LIZ == i) {
            return true;
        }
        return false;
    }

    private final void handleMessage(boolean z) {
        InterfaceC1641580si9 interfaceC1641580si9 = this.roomMessageService;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJJIZL, z, null).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 295), BalanceExecutionNormalLow.ID)), this.cd);
    }

    public final List<C21209117sU> parsePositionJson(List<? extends GroupContainerData> list, long j) {
        Object obj;
        ContainerPosition containerPosition;
        float heightRadio;
        ArrayList arrayList = new ArrayList();
        for (GroupContainerData groupContainerData : list) {
            try {
                ContainerPosition containerPosition2 = (ContainerPosition) GsonHelper.get().fromJson(groupContainerData.getPositionJson(), ContainerPosition.class);
                if (containerPosition2 != null) {
                    Layout layout = containerPosition2.getLayout();
                    containerPosition = containerPosition2;
                    if (layout != null) {
                        float standardHeight = containerPosition2.getStandardHeight() / containerPosition2.getStandardWidth();
                        Layout layout2 = containerPosition2.getLayout();
                        if (layout2 != null) {
                            heightRadio = layout2.getHeightRadio();
                        } else {
                            heightRadio = 1.0f;
                        }
                        layout.setHeightRadio(standardHeight * heightRadio);
                        containerPosition = containerPosition2;
                    }
                } else {
                    containerPosition = new ContainerPosition();
                }
                Result.m1866constructorimpl(containerPosition);
                obj = containerPosition;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.gro6.com3.rep3.gro53", "paposj", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            ContainerPosition containerPosition3 = new ContainerPosition();
            if (Result.m1872isFailureimpl(obj)) {
                obj = containerPosition3;
            }
            arrayList.add(new C21209117sU(groupContainerData.getType(), groupContainerData.getPriority(), groupContainerData.getContainerPayload(), (ContainerPosition) obj, groupContainerData.getUrl(), groupContainerData.getFoldUrl(), groupContainerData.getHorizontalUrl(), groupContainerData.getCanAdjustPosition(), j));
        }
        return arrayList;
    }

    public GroupComponentRepo(InterfaceC1642330sjM roomDataService, GroupComponentDataStore dataStore, C17G4 roomContext, InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.roomDataService = roomDataService;
        this.dataStore = dataStore;
        this.roomContext = roomContext;
        this.roomMessageService = roomMessageService;
        this.cd = new CompositeDisposable();
        this.lastMessageCreateTime = -1L;
    }
}
