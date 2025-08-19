package X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2ViewPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.common.preload.BasePreloadService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990190blW extends BasePreloadService {
    public static final C990190blW LIZLLL = new C990190blW();
    public static final C996960bwR LJ = new C996960bwR();
    public static final SparseArray<Integer> LJFF = new SparseArray<>();

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final String name() {
        return "view_layout_preload";
    }

    public C990190blW() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZJ() {
        Context context;
        if (((Boolean) NearbyC2ViewPreloadExp.LIZIZ.getValue()).booleanValue() && ((Number) NearbyC2ViewPreloadExp.LIZJ.getValue()).intValue() > 0) {
            Object mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner instanceof Activity) {
                context = (Context) mainActivityLifecycleOwner;
            } else {
                context = null;
            }
            LJIIJ(context);
            return;
        }
        Log.INSTANCE.d("PreInflateViewTask", "未命中实验");
    }

    public static void LJIIJ(Context context) {
        if (context == null) {
            return;
        }
        Nita nita = Nita.INSTANCE;
        C996960bwR c996960bwR = LJ;
        c996960bwR.getClass();
        if (!nita.hasNitaView("FeedCardNitaView")) {
            nita.addNitaView(c996960bwR);
        }
        nita.preCreateView("FeedCardNitaView", ((Number) NearbyC2ViewPreloadExp.LIZJ.getValue()).intValue(), context);
        for (int i : c996960bwR.layoutResIds()) {
            LJFF.put(i, Integer.valueOf(((Number) NearbyC2ViewPreloadExp.LIZJ.getValue()).intValue()));
        }
        Log.INSTANCE.d("PreInflateViewTask", "开始预解析View");
    }

    @Override // X.InterfaceC989970blA
    public final void LIZIZ(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        Nita nita = Nita.INSTANCE;
        LJ.getClass();
        Context context = fragment.getContext();
        nita.getClass();
        Nita.LJ(context, "FeedCardNitaView");
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.BasePreloadService
    public final boolean LJI(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (((Boolean) NearbyC2ViewPreloadExp.LIZLLL.getValue()).booleanValue() || super.LJI(fragment, nearbyPageType)) {
            return true;
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (!(mainActivityLifecycleOwner instanceof Activity)) {
            mainActivityLifecycleOwner = null;
        }
        if (!Intrinsics.areEqual(mainActivityLifecycleOwner, fragment.getActivity())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC989970blA
    public final void LJ(Fragment fragment, final NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (((Boolean) NearbyC2ViewPreloadExp.LIZIZ.getValue()).booleanValue() && ((Number) NearbyC2ViewPreloadExp.LIZJ.getValue()).intValue() > 0) {
            final Context context = fragment.getContext();
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(nearbyPageType);
            if (nearbyC2FmpManagerLIZIZ != null) {
                nearbyC2FmpManagerLIZIZ.LIZIZ(new InterfaceC987570bhI() { // from class: X.0bep
                    @Override // X.InterfaceC987570bhI
                    public final void LJ(boolean z) {
                    }

                    @Override // X.InterfaceC987570bhI
                    public final void LJJI() {
                    }

                    @Override // X.InterfaceC987570bhI
                    public final void LJJIIJZLJL() {
                    }

                    @Override // X.InterfaceC987570bhI
                    public final void LIZIZ() {
                        C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(nearbyPageType);
                        if (nearbyC2FmpManagerLIZIZ2 != null) {
                            nearbyC2FmpManagerLIZIZ2.LJJJLL(this);
                        }
                        C990190blW c990190blW = C990190blW.LIZLLL;
                        Context context2 = context;
                        c990190blW.getClass();
                        C990190blW.LJIIJ(context2);
                    }

                    @Override // X.InterfaceC987570bhI
                    public final void LJIIIIZZ(String area, boolean z) {
                        Intrinsics.checkNotNullParameter(area, "area");
                    }
                });
                return;
            }
            return;
        }
        Log.INSTANCE.d("PreInflateViewTask", "未命中实验");
    }

    public static View LJIIIZ(Context context, int i, ViewGroup viewGroup) throws Throwable {
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = LJFF.get(i);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (((Boolean) NearbyC2ViewPreloadExp.LIZIZ.getValue()).booleanValue() && iIntValue > 0) {
            try {
                C996960bwR c996960bwR = LJ;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                objCreateFailure = c996960bwR.getView(i, (Activity) context, true);
                Log.INSTANCE.d("PreInflateViewTask", "预取view成功");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.op.v.pre128", "gvinn", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Log.INSTANCE.d("PreInflateViewTask", "预取view失败，走到兜底逻辑2");
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(objCreateFailure, "inflate(...)");
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = (View) objCreateFailure;
        } else {
            Log.INSTANCE.d("PreInflateViewTask", "未命中实验");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Log.INSTANCE.d("PreInflateViewTask", "预取view失败，走到兜底逻辑1");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        }
        if (iIntValue > 0) {
            LJFF.put(i, Integer.valueOf(iIntValue - 1));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
