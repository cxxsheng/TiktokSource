package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16PW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PW {
    public DitoDataCenter LIZ;
    public boolean LIZIZ;

    public static boolean LIZ() {
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_large_screen_adapt_enable", 0) != 1) {
            return false;
        }
        InterfaceC1915280zpb interfaceC1915280zpbLJIJ = HostServiceUtilsKt.LJIJ();
        if (!interfaceC1915280zpbLJIJ.isFoldDevice() && !interfaceC1915280zpbLJIJ.isPad()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        InterfaceC1915280zpb interfaceC1915280zpbLJIJ = HostServiceUtilsKt.LJIJ();
        DuxWindowAdaptManager.INSTANCE.getClass();
        DuxWindowAdaptManager.LJI(null);
        DuxWindowAdaptManager.LJI(null);
        boolean zLJIL = interfaceC1915280zpbLJIJ.LJIL();
        if (HostServiceUtilsKt.LJIJJ().LIZ("poi_large_screen_adapt_enable", 0) != 1 || !zLJIL) {
            return false;
        }
        InterfaceC1915280zpb interfaceC1915280zpbLJIJ2 = HostServiceUtilsKt.LJIJ();
        if (!interfaceC1915280zpbLJIJ2.isFoldDevice() && !interfaceC1915280zpbLJIJ2.isPad()) {
            return false;
        }
        return true;
    }

    public final void LJ(int i, ViewGroup viewGroup) throws JSONException {
        MutableLiveData mutableLiveDataLJJJJZI;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        MutableLiveData mutableLiveDataLJJJJZI2;
        if (i > 0) {
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.gravity = 17;
                    layoutParams2.width = i;
                }
            } else {
                layoutParams2 = null;
            }
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("break_point_width", i);
            DitoDataCenter ditoDataCenter = this.LIZ;
            if (ditoDataCenter != null && (mutableLiveDataLJJJJZI2 = ditoDataCenter.LJJJJZI(1, "break_point_info")) != null) {
                mutableLiveDataLJJJJZI2.setValue(jSONObject);
            }
            C1918330zuW.LIZJ = i;
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("break_point_width", C1539820q41.LIZIZ());
        DitoDataCenter ditoDataCenter2 = this.LIZ;
        if (ditoDataCenter2 != null && (mutableLiveDataLJJJJZI = ditoDataCenter2.LJJJJZI(1, "break_point_info")) != null) {
            mutableLiveDataLJJJJZI.setValue(jSONObject2);
        }
        C1918330zuW.LIZJ = 0;
    }

    public static int LIZLLL(Fragment fragment, boolean z, boolean z2) {
        if (z2 && LIZ()) {
            if (LIZIZ() && z) {
                return HostServiceUtilsKt.LJIJ().LIZ();
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            FragmentActivity activity = fragment.getActivity();
            if (!(activity instanceof Context)) {
                activity = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((Context) activity);
            duxWindowAdaptManager.getClass();
            BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
            if (HostServiceUtilsKt.LJIJ().isFoldDevice()) {
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL)) {
                    if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ)) {
                        return C1906080zal.LIZIZ(375);
                    }
                    if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                        return C1906080zal.LIZIZ(390);
                    }
                    return C1906080zal.LIZIZ(390);
                }
                return DuxWindowAdaptManager.LJI(null).LIZJ;
            }
            if (HostServiceUtilsKt.LJIJ().isPad()) {
                if (!HostServiceUtilsKt.LJIJ().LIZIZ()) {
                    if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ)) {
                        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                            return C1906080zal.LIZIZ(540);
                        }
                        return C1906080zal.LIZIZ(620);
                    }
                    return C1906080zal.LIZIZ(540);
                }
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ)) {
                    if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                        return C1906080zal.LIZIZ(540);
                    }
                    return C1906080zal.LIZIZ(390);
                }
                return C1906080zal.LIZIZ(390);
            }
            return 0;
        }
        return 0;
    }

    public final void LIZJ(DitoDataCenter dataCenter, final ViewGroup viewGroup, final Fragment fragment, final boolean z, final boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z && viewGroup != null) {
            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
        }
        this.LIZ = dataCenter;
        DuxWindowAdaptManager.INSTANCE.getClass();
        FragmentActivity fragmentActivity = null;
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        if (availableWindowSizeLJI.LIZJ > availableWindowSizeLJI.LIZLLL) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LIZIZ = z3;
        if (LIZ()) {
            LJ(LIZLLL(fragment, z, z2), viewGroup);
            FragmentActivity activity = fragment.getActivity();
            if (activity instanceof Context) {
                fragmentActivity = activity;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((Context) fragmentActivity);
            breakPointConfig.setOrientation(1);
            ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
            ((C16QI) LifeServiceManager.LIZ(C16QI.class)).LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.16Pl
                /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
                
                    if (X.C16PW.LIZIZ() != false) goto L10;
                 */
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChange(com.bytedance.dux.window.bean.BreakPointUpdate r7) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "breakPointUpdate"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        boolean r0 = r4
                        r3 = 0
                        if (r0 != 0) goto L42
                        boolean r0 = r5
                        if (r0 != 0) goto L42
                        com.bytedance.dux.window.bean.AvailableWindowSize r0 = r7.getPageSize()
                        float r1 = r0.getWidth()
                        com.bytedance.dux.window.bean.AvailableWindowSize r0 = r7.getPageSize()
                        float r0 = r0.getHeight()
                        int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                        if (r0 > 0) goto L2d
                        X.16PW r0 = r3
                        r0.getClass()
                        boolean r0 = X.C16PW.LIZIZ()
                        if (r0 == 0) goto L42
                    L2d:
                        androidx.fragment.app.Fragment r1 = r2
                        boolean r0 = r1 instanceof com.bytedance.locallife.dito.core.DitoFragment
                        if (r0 == 0) goto L41
                        com.bytedance.locallife.dito.core.DitoFragment r1 = (com.bytedance.locallife.dito.core.DitoFragment) r1
                        if (r1 == 0) goto L41
                        com.bytedance.locallife.dito.interact.AbstractInteractBehavior r1 = r1.gW()
                        if (r1 == 0) goto L41
                        r0 = 5
                        r1.setState(r0)
                    L41:
                        return
                    L42:
                        X.16PW r0 = r3
                        boolean r2 = r0.LIZIZ
                        com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
                        r0.getClass()
                        com.bytedance.dux.window.bean.AvailableWindowSize r0 = com.bytedance.dux.window.DuxWindowAdaptManager.LJI(r3)
                        int r1 = r0.LIZJ
                        int r0 = r0.LIZLLL
                        if (r1 <= r0) goto L59
                        r0 = 1
                    L56:
                        if (r2 == r0) goto L5b
                        return
                    L59:
                        r0 = 0
                        goto L56
                    L5b:
                        android.view.ViewGroup r1 = r1
                        if (r1 == 0) goto L41
                        X.16Q3 r0 = new X.16Q3
                        X.16PW r3 = r3
                        androidx.fragment.app.Fragment r2 = r2
                        boolean r4 = r5
                        boolean r5 = r4
                        r0.<init>()
                        t.TimonTransmit.android_view_View_post(r1, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20812216Pl.onChange(com.bytedance.dux.window.bean.BreakPointUpdate):void");
                }
            });
            dataCenter.LJJJJI().observe(fragment, new Observer() { // from class: X.0orX
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Number) obj).intValue() == 5) {
                        ConcurrentHashMap<Class<?>, Object> concurrentHashMap2 = LifeServiceManager.LIZ;
                        ((C16QI) LifeServiceManager.LIZ(C16QI.class)).release();
                    }
                }
            });
        }
    }
}
