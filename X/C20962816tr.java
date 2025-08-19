package X;

import Y.AObjectS169S0100000_32;
import Y.AObjectS180S0100000_43;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.rxlifecycle.LifecycleEvent;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IMultiLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.16tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20962816tr implements InterfaceC1647280srL, InterfaceC1663606Wp {
    public final int LIZ;
    public final int LIZIZ;
    public final Map<Observer<RevPkState>, Observer<AbstractC20930616of>> LIZJ;

    @Override // X.InterfaceC21046717Hq
    public final C21029317Ay Fc() {
        return new C21029317Ay();
    }

    @Override // X.InterfaceC21046717Hq
    public final boolean LJJLI() {
        return C20903616kJ.LIZIZ();
    }

    @Override // X.InterfaceC1647280srL
    public final AbstractC20930616of LJIIJ() {
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null) {
            return c20905416kbLJJJJL.LIZ();
        }
        return C20930916oi.LIZIZ;
    }

    @Override // X.InterfaceC21046717Hq
    public final void LJJLIIIJ() {
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            interfaceC20887716hkLJIILIIL.LJJLIIIJ();
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final IMultiLiveCoreInfo LLLLLLIL() {
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            return c20903316kGLJJJJIZL.LJII();
        }
        return null;
    }

    @Override // X.InterfaceC21046717Hq
    public final IMultiRtcInfoBridge T2() {
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            return c20903316kGLJJJJIZL.LJIIIIZZ();
        }
        return null;
    }

    @Override // X.InterfaceC21046717Hq
    public final InterfaceC21046917Hs U2() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL == null || (interfaceC20901816k1 = c20905416kbLJJJJL.LIZIZ) == null) {
            return null;
        }
        return interfaceC20901816k1.J1();
    }

    public C20962816tr() {
        Intrinsics.checkNotNullExpressionValue(PublishSubject.create(), "create(...)");
        this.LIZ = 1;
        this.LIZIZ = 2;
        this.LIZJ = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21046717Hq
    public final Long Gc() {
        InterfaceC20912116lg interfaceC20912116lgU1;
        MutableLiveData mutableLiveDataIa0;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (interfaceC20912116lgU1 = interfaceC20901816k1LJIIJ.U1()) != null && (mutableLiveDataIa0 = interfaceC20912116lgU1.Ia0()) != null) {
            return (Long) mutableLiveDataIa0.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC21046717Hq
    public final String LIZ() {
        String strLIZ;
        InterfaceC20963116tu interfaceC20963116tuLJLLLLLL = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).LJLLLLLL();
        if (interfaceC20963116tuLJLLLLLL == null || (strLIZ = interfaceC20963116tuLJLLLLLL.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC21046717Hq
    public final IRoom LIZIZ() {
        InterfaceC20963116tu interfaceC20963116tuLJLLLLLL = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).LJLLLLLL();
        if (interfaceC20963116tuLJLLLLLL != null) {
            return interfaceC20963116tuLJLLLLLL.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC21046717Hq
    public final C316830CNi LJ() {
        InterfaceC20869316em.d2.getClass();
        InterfaceC20869316em interfaceC20869316emLIZ = C20869216el.LIZ();
        if (interfaceC20869316emLIZ != null) {
            return interfaceC20869316emLIZ.LJ();
        }
        return null;
    }

    @Override // X.InterfaceC21046717Hq
    public final RevPkState LJII() {
        RevPkState revPkStateLIZ;
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL == null || (revPkStateLIZ = c20905416kbLJJJJL.LIZ().LIZ()) == null) {
            return RevPkState.DISABLE;
        }
        return revPkStateLIZ;
    }

    @Override // X.InterfaceC1647280srL
    public final C1758080vk3 LJIILIIL() {
        IBattleConfigSetting iBattleConfigSettingXr0;
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null && (iBattleConfigSettingXr0 = interfaceC20912116lgLJJJJ.Xr0()) != null) {
            return new C1758080vk3(iBattleConfigSettingXr0.getPlayMode(), iBattleConfigSettingXr0.getTeamMode(), iBattleConfigSettingXr0.getActivityMode());
        }
        return null;
    }

    @Override // X.InterfaceC21046717Hq
    public final IBaseUser V2() {
        InterfaceC20905916kg interfaceC20905916kgLJII;
        MutableLiveData mutableLiveDataR3;
        IBaseUser iBaseUser;
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL == null || (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) == null || (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) == null || (iBaseUser = (IBaseUser) mutableLiveDataR3.getValue()) == null) {
            return null;
        }
        return iBaseUser;
    }

    @Override // X.InterfaceC21046717Hq
    public final String getInviteMode() {
        String inviteMode;
        InterfaceC20963116tu interfaceC20963116tuLJLLLLLL = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).LJLLLLLL();
        if (interfaceC20963116tuLJLLLLLL == null || (inviteMode = interfaceC20963116tuLJLLLLLL.getInviteMode()) == null) {
            return "";
        }
        return inviteMode;
    }

    @Override // X.InterfaceC1647280srL
    public final String getTheme() {
        String theme;
        InterfaceC20963116tu interfaceC20963116tuLJLLLLLL = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).LJLLLLLL();
        if (interfaceC20963116tuLJLLLLLL == null || (theme = interfaceC20963116tuLJLLLLLL.getTheme()) == null) {
            return "";
        }
        return theme;
    }

    @Override // X.InterfaceC21046717Hq
    public final boolean isMatching() {
        C20903816kL c20903816kLLJIIIZ;
        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
        if ((c20982316x0LJI != null && c20982316x0LJI.LJI) || (c20903816kLLJIIIZ = C20901916k2.LJIIIZ()) == null || c20903816kLLJIIIZ.LIZJ() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21046717Hq
    public final C1479660oUz Bc() {
        C1479660oUz c1479660oUzRB;
        InterfaceC20932116ou interfaceC20932116ouLJJJJJ = C20901916k2.LJJJJJ();
        if (interfaceC20932116ouLJJJJJ != null && (c1479660oUzRB = interfaceC20932116ouLJJJJJ.rB(false)) != null) {
            return c1479660oUzRB;
        }
        int iMax = Math.max(C1621630sBy.LJIL(), C1621630sBy.LJJI());
        int iMin = Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI());
        float f = iMax;
        float f2 = C20963716u0.LIZ;
        return new C1479660oUz((int) (C20963716u0.LIZ * f), iMin / 2, (int) (f * 0.40625f));
    }

    @Override // X.InterfaceC21046717Hq
    public final long Ec() {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20912116lg interfaceC20912116lgU1;
        MutableLiveData<Long> mutableLiveDataBJ;
        Long value;
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && (interfaceC20901816k1 = c20903316kGLJJJJIZL.LIZIZ) != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && (mutableLiveDataBJ = interfaceC20912116lgU1.BJ()) != null && (value = mutableLiveDataBJ.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC21046717Hq
    public final int LJFF() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL;
        if (C20901916k2.LJIILIIL() != null && (interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL()) != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (C270180Abd.LIZ(iLIZJ, 4)) {
            return this.LIZ;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64)) {
            return 0;
        }
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    @Override // X.InterfaceC21046717Hq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.link.data.RevPkResult Dc() {
        /*
            r2 = this;
            X.16lg r0 = X.C20901916k2.LJJJJ()
            if (r0 == 0) goto L57
            androidx.lifecycle.MutableLiveData r0 = r0.cP0()
            if (r0 == 0) goto L57
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L57
            X.16mE r0 = X.C20901916k2.LJIIZILJ()
            if (r0 == 0) goto L57
            X.16k1 r0 = r0.LIZ
            if (r0 == 0) goto L2a
            X.16ge r0 = r0.LLLLZLL()
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.LIZJ()
            if (r0 != 0) goto L2c
        L2a:
            java.lang.String r0 = ""
        L2c:
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult r0 = (com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult) r0
            if (r0 == 0) goto L54
            int[] r1 = X.C20916216mL.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L51
            r0 = 2
            if (r1 == r0) goto L4e
            r0 = 3
            if (r1 != r0) goto L54
            X.16tv r0 = X.C20963216tv.LIZ
        L47:
            if (r0 == 0) goto L57
        L49:
            com.bytedance.android.live.link.data.RevPkResult r0 = r0.LIZ()
            return r0
        L4e:
            X.16tx r0 = X.C20963416tx.LIZ
            goto L47
        L51:
            X.16tw r0 = X.C20963316tw.LIZ
            goto L47
        L54:
            X.16ty r0 = X.C20963516ty.LIZ
            goto L47
        L57:
            X.16ty r0 = X.C20963516ty.LIZ
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20962816tr.Dc():com.bytedance.android.live.link.data.RevPkResult");
    }

    @Override // X.InterfaceC1647280srL
    public final boolean LJIIIZ() {
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL == null || !c20903316kGLJJJJIZL.LJIJI()) {
            return false;
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        if (!((Boolean) C21000716zy.LJJIL.getValue(c21000716zy, C21000716zy.LIZIZ[36])).booleanValue()) {
            return AnonymousClass1768.LJIILL();
        }
        if (!Intrinsics.areEqual(LJIIJ(), C20930816oh.LIZIZ) && !Intrinsics.areEqual(LJIIJ(), C20931116ok.LIZIZ)) {
            return AnonymousClass1768.LIZLLL();
        }
        return AnonymousClass1768.LJIILL();
    }

    @Override // X.InterfaceC21046717Hq
    public final void W2(boolean z) {
        InterfaceC20932116ou interfaceC20932116ouLJJJJJ = C20901916k2.LJJJJJ();
        if (interfaceC20932116ouLJJJJJ != null) {
            interfaceC20932116ouLJJJJJ.Wy(z);
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final void LIZJ(Observer<Long> newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<Long> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.d) != null) {
            mutableLiveData.removeObserver(newObserver);
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final void LIZLLL(Observer<Long> newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<Long> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.d) != null) {
            mutableLiveData.observeForever(newObserver);
        }
    }

    @Override // X.InterfaceC1647280srL
    public final void LJIIJJI(Observer<AbstractC20930616of> newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<AbstractC20930616of> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.b) != null) {
            mutableLiveData.removeObserver(newObserver);
        }
    }

    @Override // X.InterfaceC1647280srL
    public final void LJIIL(AObjectS169S0100000_32 newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<IBaseUser> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.c) != null) {
            mutableLiveData.removeObserver(newObserver);
        }
    }

    @Override // X.InterfaceC1647280srL
    public final void LJIILJJIL(AObjectS169S0100000_32 newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<IBaseUser> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.c) != null) {
            mutableLiveData.observeForever(newObserver);
        }
    }

    @Override // X.InterfaceC1647280srL
    public final void LJIILL(Observer<AbstractC20930616of> newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<AbstractC20930616of> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.b) != null) {
            mutableLiveData.observeForever(newObserver);
        }
    }

    @Override // X.InterfaceC1647280srL
    public final void LJIILLIIL(AObjectS169S0100000_32 newObserver) {
        NextLiveData<Boolean> nextLiveDataM41;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataM41 = interfaceC20896516jALIZ.M41()) != null) {
            nextLiveDataM41.observeForever(newObserver);
        }
    }

    @Override // X.InterfaceC1647280srL
    public final void LJIIZILJ(AObjectS169S0100000_32 newObserver) {
        NextLiveData<Boolean> nextLiveDataM41;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataM41 = interfaceC20896516jALIZ.M41()) != null) {
            nextLiveDataM41.removeObserver(newObserver);
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final void X2(boolean z) {
        NextLiveData<Boolean> nextLiveDataHj0;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataHj0 = interfaceC20896516jALIZ.hj0()) != null) {
            nextLiveDataHj0.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final void LJI(Observer<RevPkState> newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<AbstractC20930616of> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(newObserver, (MediatorLiveData<Integer>) 56);
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.b) != null) {
            mutableLiveData.observeForever(aObjectS180S0100000_43);
        }
        ((HashMap) this.LIZJ).put(newObserver, aObjectS180S0100000_43);
    }

    @Override // X.InterfaceC21046717Hq
    public final void LJIIIIZZ(Observer<RevPkState> newObserver) {
        C20883716h6 c20883716h6;
        MutableLiveData<AbstractC20930616of> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        androidx.lifecycle.Observer<? super AbstractC20930616of> observer = (androidx.lifecycle.Observer) ((HashMap) this.LIZJ).get(newObserver);
        if (observer == null) {
            return;
        }
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.b) != null) {
            mutableLiveData.removeObserver(observer);
        }
        ((HashMap) this.LIZJ).remove(newObserver);
    }

    @Override // X.InterfaceC21046717Hq
    public final HashMap<String, String> h1(String targetUid) {
        Map<String, String> mapKmpMapOf;
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        HashMap<String, String> map = new HashMap<>();
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI == null || (mapKmpMapOf = iPKLinkBizDataServiceLJJJI.h1(targetUid)) == null) {
            mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
        }
        map.putAll(mapKmpMapOf);
        return map;
    }

    @Override // X.InterfaceC21046717Hq
    public final void Hc(Object obj) {
        String str;
        IRoom iRoomK6;
        ObservableTransformer c1636400sZn;
        FragmentActivity fragmentActivity = (FragmentActivity) ModelUtilsKt.LIZ(FragmentActivity.class, obj);
        if (fragmentActivity == null) {
            return;
        }
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        if (!c17pt.isLogin()) {
            C20963016tt c20963016ttUT = c17pt.UT();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1fc);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c20963016ttUT.setMessage(strLJJIII);
            c20963016ttUT.LIZJ = "feedback";
            c20963016ttUT.LJ = 0;
            Observable<IBaseUser> observableRh1 = c17pt.rh1(fragmentActivity, c20963016ttUT);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            LifecycleEvent lifecycleEvent = LifecycleEvent.DESTROY;
            if (fragmentActivity instanceof AppCompatActivity) {
                C21233417wP<LifecycleEvent> c21233417wPLIZ = C21233417wP.LIZ(fragmentActivity.getSupportFragmentManager());
                if (lifecycleEvent != null) {
                    c1636400sZn = new C1636400sZn(c21233417wPLIZ.LIZ, lifecycleEvent);
                } else {
                    throw new NullPointerException("event == null");
                }
            } else {
                c1636400sZn = new ObservableTransformer() { // from class: X.0PPL
                    @Override // io.reactivex.ObservableTransformer
                    public final ObservableSource apply(Observable observable) {
                        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                        return observable;
                    }
                };
            }
            observableRh1.compose(c1636400sZn).subscribe(new LiveEmptyObserver());
            return;
        }
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null && c20903316kGLJJJJIZL.LIZ() == 0) {
            str = PkFeedbackDialog.ANCHOR;
        } else {
            str = PkFeedbackDialog.PK;
        }
        if (C270180Abd.LIZ(((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService().LIZJ(), 64)) {
            str = PkFeedbackDialog.MULTI_LINK;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            PkFeedbackDialog.Companion.getClass();
            PkFeedbackDialog pkFeedbackDialogLIZ = C210230178n.LIZ(false, iRoomK6, str, null, null);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            pkFeedbackDialogLIZ.show(supportFragmentManager, PkFeedbackDialog.TAG);
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final void Ac(String uid, String openId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(openId, "openId");
        InterfaceC20932116ou interfaceC20932116ouLJJJJJ = C20901916k2.LJJJJJ();
        if (interfaceC20932116ouLJJJJJ != null) {
            interfaceC20932116ouLJJJJJ.Ac(uid, openId);
        }
    }

    @Override // X.InterfaceC21046717Hq
    public final void Cc(boolean z, Boolean bool, List list, String tag) {
        C20992216yb c20992216ybD0;
        int size;
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC643860P7d interfaceC643860P7dLIZIZ;
        InterfaceC20993016yj interfaceC20993016yjLIZ;
        Object objLIZJ;
        C20993716yq c20993716yq;
        C0P9U c0p9uLIZIZ;
        String idString;
        String idString2;
        String strLIZJ;
        int i;
        int i2;
        InterfaceC643860P7d interfaceC643860P7dLIZIZ2;
        InterfaceC20993016yj interfaceC20993016yjLIZ2;
        C20993716yq c20993716yq2;
        C0P9U c0p9uLIZJ;
        C20903316kG c20903316kGLLLIIII;
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20992216ybD0 = interfaceC20901816k1LJIIJ.D0()) != null && c20992216ybD0.LJ() && list != null && (size = list.size()) != 0) {
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            InterfaceC20901816k1 interfaceC20901816k1 = c20992216ybD0.LIZIZ;
            if (interfaceC20901816k1 != null && (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) != null) {
                c20991216yRLJLJLJ = interfaceC20862716diLJJZZIII.LJLJLJ();
            } else {
                c20991216yRLJLJLJ = null;
            }
            if (!z && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                objLIZJ = null;
            } else {
                C20992516ye c20992516yeLIZ = c20992216ybD0.LIZ();
                if (c20992516yeLIZ != null && (c0p9uLIZIZ = c20992516yeLIZ.LIZIZ(4)) != null) {
                    interfaceC643860P7dLIZIZ = C0P9T.LIZIZ(c0p9uLIZIZ);
                } else {
                    interfaceC643860P7dLIZIZ = null;
                }
                C20992516ye c20992516yeLIZ2 = c20992216ybD0.LIZ();
                if (c20992516yeLIZ2 != null) {
                    interfaceC20993016yjLIZ = c20992516yeLIZ2.LIZ(4);
                } else {
                    interfaceC20993016yjLIZ = null;
                }
                objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7N.class), new C0P6O(interfaceC643860P7dLIZIZ, interfaceC20993016yjLIZ));
                if (!(objLIZJ instanceof C0P7N)) {
                    objLIZJ = null;
                }
                if (c20991216yRLJLJLJ != null) {
                    if (objLIZJ != null) {
                        c20993716yq = new C20993716yq(objLIZJ);
                    } else {
                        c20993716yq = null;
                    }
                    c20991216yRLJLJLJ.LLIIII(c20993716yq);
                }
            }
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
                    Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
                    IBaseUser user = iLinkPlayerInfoBridge.getUser();
                    if (user != null && user.getIdString() != null) {
                        IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
                        if (user2 != null) {
                            idString = user2.getIdString();
                        } else {
                            idString = null;
                        }
                        if (currentUser != null) {
                            idString2 = currentUser.getIdString();
                        } else {
                            idString2 = null;
                        }
                        if (!Intrinsics.areEqual(idString, idString2)) {
                            iLinkPlayerInfoBridge.getUserPositionFlex();
                            InterfaceC20901816k1 interfaceC20901816k12 = c20992216ybD0.LIZIZ;
                            if (interfaceC20901816k12 != null && (c20903316kGLLLIIII = interfaceC20901816k12.LLLIIII()) != null) {
                                strLIZJ = c20903316kGLLLIIII.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(iLinkPlayerInfoBridge.getInteractId(), strLIZJ);
                            String str = "";
                            if (zAreEqual) {
                                i2 = 1;
                            } else if (Intrinsics.areEqual(iLinkPlayerInfoBridge.getInteractId(), ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).getSelfAnchorLinkMicId())) {
                                i2 = 0;
                            } else {
                                String interactId = iLinkPlayerInfoBridge.getInteractId();
                                if (interactId == null) {
                                    interactId = "";
                                }
                                C20938216pt c20938216ptLIZ = C20905316ka.LIZ(interactId);
                                if (c20938216ptLIZ != null) {
                                    i = c20938216ptLIZ.LIZJ;
                                } else {
                                    i = -1;
                                }
                                i2 = i + 2;
                            }
                            C20992516ye c20992516yeLIZ3 = c20992216ybD0.LIZ();
                            if (c20992516yeLIZ3 != null && (c0p9uLIZJ = c20992516yeLIZ3.LIZJ(4, i2, size)) != null) {
                                interfaceC643860P7dLIZIZ2 = C0P9T.LIZIZ(c0p9uLIZJ);
                            } else {
                                interfaceC643860P7dLIZIZ2 = null;
                            }
                            C20992516ye c20992516yeLIZ4 = c20992216ybD0.LIZ();
                            if (c20992516yeLIZ4 != null) {
                                interfaceC20993016yjLIZ2 = c20992516yeLIZ4.LIZ(4);
                            } else {
                                interfaceC20993016yjLIZ2 = null;
                            }
                            Object objLIZJ2 = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(C0P7N.class), new C0P6O(interfaceC643860P7dLIZIZ2, interfaceC20993016yjLIZ2));
                            if (!(objLIZJ2 instanceof C0P7N)) {
                                objLIZJ2 = null;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onlineList updateSpatialAudioPosition selfSpatialPosition = ");
                            sb.append(objLIZJ);
                            sb.append(", realPosition = ");
                            sb.append(i2);
                            sb.append(", interactId = ");
                            sb.append(iLinkPlayerInfoBridge.getInteractId());
                            sb.append(", guestPosition : ");
                            sb.append(objLIZJ2);
                            C0P9T.LIZ(tag, StringBuilderCache.release(sb));
                            if (c20991216yRLJLJLJ != null) {
                                String interactId2 = iLinkPlayerInfoBridge.getInteractId();
                                if (interactId2 != null) {
                                    str = interactId2;
                                }
                                if (objLIZJ2 != null) {
                                    c20993716yq2 = new C20993716yq(objLIZJ2);
                                } else {
                                    c20993716yq2 = null;
                                }
                                c20991216yRLJLJLJ.LLJJL(str, c20993716yq2);
                            }
                        }
                    }
                }
            }
            if (z && c20991216yRLJLJLJ != null) {
                c20991216yRLJLJLJ.LIZLLL();
            }
        }
    }
}
