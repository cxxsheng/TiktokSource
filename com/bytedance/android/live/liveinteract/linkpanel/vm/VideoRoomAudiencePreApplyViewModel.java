package com.bytedance.android.live.liveinteract.linkpanel.vm;

import X.AbstractC19783912Ly;
import X.C0CJY;
import X.C0CP7;
import X.C0CP9;
import X.C12M5;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C1GK3;
import X.C1GK9;
import X.C1GKM;
import X.C1I65;
import X.C1I66;
import X.C294150BYc;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC295130Bam;
import X.InterfaceC315710CJa;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.VideoRoomAudiencePreApplyDialog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyListData;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class VideoRoomAudiencePreApplyViewModel extends C1627510sLS {
    public final InterfaceC295130Bam b;
    public final DataCenter c;
    public String d;
    public final C294150BYc e;
    public final C294150BYc f;
    public boolean g;
    public final MutableLiveData<IText> h;
    public final MutableLiveData<PrepareApplyUser> i;
    public final MutableLiveData<List<Object>> j;
    public final CompositeDisposable k;
    public boolean l;

    public final void Zk1(IRoom iRoom) {
        if (iRoom != null) {
            Single<AbstractC19783912Ly> singlePrepareApplyCancel = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApplyCancel(iRoom.getRoomId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.k.add(singlePrepareApplyCancel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 241), 109), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(70), 109)));
        }
    }

    public final void bl1(IRoom iRoom) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IPrepareApplyResult>> singlePrepareApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApply(iRoom.getId(), 4, 2, 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.k.add(singlePrepareApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 37), 109), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, this, iRoom, 9), 109)));
    }

    public VideoRoomAudiencePreApplyViewModel(VideoRoomAudiencePreApplyDialog callback, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
        this.c = dataCenter;
        this.d = "";
        this.e = new C294150BYc(0);
        this.f = new C294150BYc(1);
        this.g = true;
        MutableLiveData<IText> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(null);
        this.h = mutableLiveData;
        MutableLiveData<PrepareApplyUser> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(null);
        this.i = mutableLiveData2;
        MutableLiveData<List<Object>> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(null);
        this.j = mutableLiveData3;
        this.k = new CompositeDisposable();
    }

    public final void al1(Context context, final IRoom iRoom) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (iRoom != null) {
            OperateType operateType = OperateType.PRE_APPLY;
            ArrayList arrayList = new ArrayList();
            arrayList.add(C0CP9.LIZ(operateType, 2));
            arrayList.add(new C1GK9(context, operateType, 2));
            arrayList.add(new C1I66(context, operateType, 2));
            arrayList.add(new C1GKM(context));
            arrayList.add(new C1GK3(context, operateType, 2));
            arrayList.add(new C1I65(context, operateType, 2));
            arrayList.add(new C0CP7(context, operateType));
            C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Bap
                @Override // X.InterfaceC315710CJa
                public final void LIZ(BaseCheckException exception) throws JSONException {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    InteractLinkFullLinkMonitor.LJ(OperateType.PRE_APPLY.ordinal(), 2, exception);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                    C0CB7.LJJJJI(exception);
                }

                @Override // X.InterfaceC315710CJa
                public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                    this.LIZ.bl1(iRoom);
                    InteractLinkFullLinkMonitor.LJFF(OperateType.PRE_APPLY.ordinal(), 2);
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                    C0CB7.LJJJJIZL();
                }
            });
        }
    }

    public final void cl1(IRoom iRoom, boolean z) {
        if (z) {
            this.d = "";
            List<Object> value = this.j.getValue();
            if (value != null) {
                value.clear();
            }
            if (iRoom == null || this.l) {
                return;
            }
        } else if (!this.g || iRoom == null || this.l) {
            return;
        }
        this.l = true;
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        Intrinsics.checkNotNull(iRoom);
        Single<C941030aUE<PrepareApplyListData>> prepareApplyList = linkApi.getPrepareApplyList(iRoom.getId(), this.d, 50);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(prepareApplyList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 242), 109), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 243), 109)), this.k);
    }
}
