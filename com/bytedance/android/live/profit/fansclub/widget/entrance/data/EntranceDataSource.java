package com.bytedance.android.live.profit.fansclub.widget.entrance.data;

import X.AbstractC21084817Wh;
import X.C07VH;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1584160rDX;
import X.C15979067i;
import X.C1635710sYg;
import X.C1647210srE;
import X.C1649360suh;
import X.C17HW;
import X.C17PT;
import X.C17SV;
import X.C17X1;
import X.C17X2;
import X.C17XG;
import X.C17XJ;
import X.C21068617Qb;
import X.C21075617St;
import X.C21075717Su;
import X.C21085317Wm;
import X.C21085917Ws;
import X.C21086617Wz;
import X.C21102417bH;
import X.C2481609hD;
import X.C658270Pl8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1486810ogW;
import X.InterfaceC1487320ohL;
import X.InterfaceC1576830r1i;
import X.InterfaceC15980067j;
import X.InterfaceC1605870rmY;
import X.InterfaceC1614080rzn;
import X.InterfaceC1628450sMy;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1931707ai;
import X.InterfaceC21085217Wl;
import X.InterfaceC289520BGh;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IAnchorCommonVipInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.ISubscribe;
import com.bytedance.android.live.commonui.LIVE_FOLLOW_ANCHORSELF_ENABLE;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.widget.entrance.facade.EntranceMVIFacade;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class EntranceDataSource implements C07VH {
    public final InterfaceC1605870rmY a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1487320ohL c;
    public DataCenter d;
    public Context e;
    public final CompositeDisposable f;
    public boolean g;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final IRoom getRoom() {
        return this.b.k6();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.clear();
    }

    public final long LIZLLL() {
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ = LIZJ();
        if (iAnchorCommonVipInfoLIZJ != null) {
            return iAnchorCommonVipInfoLIZJ.getVipType();
        }
        return -1L;
    }

    public final long LJIIIIZZ() {
        return getRoom().getId();
    }

    public final C17PT LJIIIZ() {
        return (C17PT) C658270Pl8.LIZ(C17PT.class);
    }

    public final long LJIIJ() {
        C1584160rDX c1584160rDXLJIIJJI = LJIIJJI();
        if (c1584160rDXLJIIJJI != null) {
            return c1584160rDXLJIIJJI.LJIIJ;
        }
        return 0L;
    }

    public final int LJIILIIL() {
        C1584160rDX c1584160rDXLJIIJJI = LJIIJJI();
        if (c1584160rDXLJIIJJI != null) {
            return c1584160rDXLJIIJJI.LIZLLL;
        }
        return 0;
    }

    public final boolean LJIILLIIL() {
        if (!LJIILL() && !LJIJI()) {
            return false;
        }
        return true;
    }

    public final Context getContext() {
        Context context = this.e;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            return null;
        }
        return context;
    }

    public final String LIZIZ() {
        String idString;
        IBaseUser owner = getRoom().getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    public final IAnchorCommonVipInfo LIZJ() {
        IBaseUser owner = getRoom().getOwner();
        if (owner != null) {
            return owner.getCommonVipInfo();
        }
        return null;
    }

    public final C17X1 LJFF() {
        InterfaceC1162204Zt<? extends C17X2> profile;
        C17X2 value;
        InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.a).LIZ();
        if (interfaceC1614080rznLIZ != null && (profile = interfaceC1614080rznLIZ.getProfile()) != null && (value = profile.getValue()) != null) {
            return value.LIZ;
        }
        return null;
    }

    public final C21086617Wz LJII() {
        C21086617Wz c21086617Wz;
        C17X1 c17x1LJFF = LJFF();
        if (c17x1LJFF == null || (c21086617Wz = c17x1LJFF.LIZJ) == null) {
            return new C21086617Wz(0);
        }
        return c21086617Wz;
    }

    public final C1584160rDX LJIIJJI() {
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        InterfaceC1576830r1i interfaceC1576830r1iLIZIZ = C1635710sYg.LIZ(this.a).LIZIZ();
        if (interfaceC1576830r1iLIZIZ != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLIZIZ.sQ0()) != null) {
            return interfaceC1162204ZtSQ0.getValue();
        }
        return null;
    }

    public final boolean LJIL() {
        if (LJIJ()) {
            return true;
        }
        InterfaceC21085217Wl interfaceC21085217Wl = (InterfaceC21085217Wl) C658270Pl8.LIZ(InterfaceC21085217Wl.class);
        getRoom().getOwner();
        return interfaceC21085217Wl.s61(getRoom());
    }

    public final boolean LJIILJJIL() {
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        C17XJ c17xj;
        InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.a).LIZ();
        if (interfaceC1614080rznLIZ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && (c17xj = value.LIZ) != null && c17xj.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LJIJ() {
        if (LIVE_FOLLOW_ANCHORSELF_ENABLE.INSTANCE.getValue().booleanValue()) {
            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            if (currentUserId == null) {
                currentUserId = "";
            }
            if (TextUtils.equals(currentUserId, LIZIZ()) && !TextUtils.isEmpty(LIZIZ())) {
                return true;
            }
            return false;
        }
        return this.b.isAnchor();
    }

    public final boolean LJIJI() {
        IAnchorCommonVipInfo iAnchorCommonVipInfoLIZJ;
        if (getRoom().isMergeVSRoom() || (iAnchorCommonVipInfoLIZJ = LIZJ()) == null || !iAnchorCommonVipInfoLIZJ.showVipEntrance() || !((Boolean) C17SV.LJIIJ.getValue(null, C17SV.LIZ[9])).booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJ() {
        IRoomAuthStatus roomAuthStatus = getRoom().getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.getEcomFansClubAuth() == 1 && !((InterfaceC1931707ai) C1486650ogG.LIZJ(InterfaceC1931707ai.class)).enableEcomFansClubReverse() && !getRoom().isMergeVSRoom()) {
            return true;
        }
        return false;
    }

    public final boolean LJJIFFI() {
        InterfaceC1614080rzn interfaceC1614080rznLIZ;
        InterfaceC1162204Zt<? extends Integer> scene;
        if (getRoom().isMergeVSRoom() && (interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.a).LIZ()) != null && (scene = interfaceC1614080rznLIZ.getScene()) != null && scene.getValue().intValue() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ() {
        if (LJIJ()) {
            return false;
        }
        Preference preference = C17HW.LIZJ;
        KProperty<?>[] kPropertyArr = C17HW.LIZ;
        if (!C21102417bH.LIZJ(new C21075617St(((Number) preference.getValue(null, kPropertyArr[1])).longValue()))) {
            preference.setValue(null, kPropertyArr[1], Long.valueOf(C21075717Su.LIZIZ().a));
            ArrayList arrayList = new ArrayList();
            arrayList.add(LIZIZ());
            C17HW.LIZLLL.setValue(null, kPropertyArr[2], arrayList);
            return true;
        }
        Preference preference2 = C17HW.LIZLLL;
        List list = (List) preference2.getValue(null, kPropertyArr[2]);
        if (list.size() >= 3 || list.contains(LIZIZ())) {
            return false;
        }
        list.add(LIZIZ());
        preference2.setValue(null, kPropertyArr[2], list);
        return true;
    }

    public final boolean LJIILL() {
        ISubscribe subscribe;
        if (!getRoom().isMergeVSRoom()) {
            if (LJIJ()) {
                Boolean bool = (Boolean) ((Map) C1649360suh.LIZJ.getValue(null, C1649360suh.LIZ[1])).get(LIZIZ());
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
            IBaseUser owner = getRoom().getOwner();
            if (owner != null && (subscribe = owner.getSubscribe()) != null && subscribe.getOpen() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJI() {
        if (!C1647210srE.LIZ(getRoom()) && LJIILL() && !LJIJ()) {
            if (LJIJJ()) {
                if (!LJIILJJIL()) {
                    return true;
                }
            } else {
                InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.a).LIZ();
                if (interfaceC1614080rznLIZ == null || !interfaceC1614080rznLIZ.isMember()) {
                    return true;
                }
            }
        }
        if (C1647210srE.LIZ(getRoom()) || !LJIJI() || LJIJ()) {
            return false;
        }
        return true;
    }

    public static final void LJJII(EntranceDataSource entranceDataSource, IRoom iRoom) {
        InterfaceC289520BGh c21085317Wm;
        if (LIVE_FOLLOW_ANCHORSELF_ENABLE.INSTANCE.getValue().booleanValue() && entranceDataSource.LJIJ()) {
            return;
        }
        if (C17SV.LIZIZ()) {
            ((InterfaceC21085217Wl) C658270Pl8.LIZ(InterfaceC21085217Wl.class)).XD0(iRoom.getOwner(), "EntranceDataSource-subscribeEvent", iRoom, true, AFLambdaS402S0000000_43.get$arr$(24));
            return;
        }
        if (entranceDataSource.LJIJ()) {
            return;
        }
        InterfaceC21085217Wl interfaceC21085217Wl = (InterfaceC21085217Wl) C658270Pl8.LIZ(InterfaceC21085217Wl.class);
        iRoom.getOwner();
        boolean zS61 = interfaceC21085217Wl.s61(iRoom);
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        if (entranceMVIFacadeLIZIZ == null) {
            return;
        }
        if (zS61) {
            c21085317Wm = new C21085917Ws();
        } else {
            c21085317Wm = new C21085317Wm();
        }
        entranceMVIFacadeLIZIZ.LIZ(c21085317Wm);
    }

    public final void LJIIZILJ(Context context, DataCenter dataCenter) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = context;
        this.d = dataCenter;
        InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ(this.a).LIZ();
        if (interfaceC1614080rznLIZ != null) {
            RxUtilKt.LIZIZ(interfaceC1614080rznLIZ.getProfile().onValueChanged().subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS402S0000000_43.get$arr$(21), 4)), this.f);
            RxUtilKt.LIZIZ(interfaceC1614080rznLIZ.Jj().onValueChanged().subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS402S0000000_43.get$arr$(22), 4)), this.f);
        }
        InterfaceC1576830r1i interfaceC1576830r1iLIZIZ = C1635710sYg.LIZ(this.a).LIZIZ();
        if (interfaceC1576830r1iLIZIZ != null) {
            RxUtilKt.LIZIZ(interfaceC1576830r1iLIZIZ.sQ0().onValueChanged().subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS402S0000000_43.get$arr$(23), 4)), this.f);
        }
        Observable<IFollowPair> observableFollowStateChanged = LJIIIZ().followStateChanged();
        final ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 109);
        RxUtilKt.LIZIZ(observableFollowStateChanged.filter(new Predicate(aLambdaS927S0100000_43) { // from class: X.0Ugt
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS927S0100000_43, "function");
                this.a = aLambdaS927S0100000_43;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 110), 4)), this.f);
        RxUtilKt.LIZIZ(LJIIIZ().currentUserStateChange().LJJIJ(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 111), 4)), this.f);
        if (((Boolean) C17SV.LJI.getValue(null, C17SV.LIZ[5])).booleanValue()) {
            InterfaceC1162704Zy<IRoom> interactionDataPrepared = this.c.getRoomContext().getInteractionDataPrepared();
            IRoom value = interactionDataPrepared.getValue();
            if (value != null) {
                LJJII(this, value);
            } else {
                Disposable disposableSubscribe2 = RxUtilKt.LJ(interactionDataPrepared.onValueChanged()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 112), 4));
                if (disposableSubscribe2 != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.f);
                }
            }
        }
        if (LIZJ() != null) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1628450sMy interfaceC1628450sMy = (InterfaceC1628450sMy) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
            if (interfaceC1628450sMy != null) {
                C2481609hD.LIZIZ.getClass();
                Observable observableI91 = interfaceC1628450sMy.i91(C2481609hD.LJJJJ, false, null);
                if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 114), 4))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.f);
                }
            }
        }
        EntranceMVIFacade entranceMVIFacadeLIZIZ = C21068617Qb.LIZIZ();
        if (entranceMVIFacadeLIZIZ != null) {
            entranceMVIFacadeLIZIZ.LIZ(new AbstractC21084817Wh() { // from class: X.17Wo
            });
        }
    }

    public EntranceDataSource(InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService, InterfaceC1487320ohL revRoomService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        this.a = inst;
        this.b = roomDataService;
        this.c = revRoomService;
        this.f = new CompositeDisposable();
    }

    public final void LJJ(IBaseUser iBaseUser, String source, boolean z, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LJIJ()) {
            callback.invoke(Boolean.TRUE);
        } else {
            ((InterfaceC21085217Wl) C658270Pl8.LIZ(InterfaceC21085217Wl.class)).XD0(iBaseUser, source, getRoom(), z, callback);
        }
    }
}
