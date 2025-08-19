package X;

import android.app.Activity;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.timon.permission_keeper.IPermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.collect.setting.PoiCollectPageLocationSetting;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917880ztn {
    public static final C1917880ztn LIZ = new C1917880ztn();
    public static final SparseArray<CopyOnWriteArrayList<InterfaceC1917800ztf>> LIZIZ = new SparseArray<>();

    public final synchronized void LIZ(int i) {
        SparseArray<CopyOnWriteArrayList<InterfaceC1917800ztf>> sparseArray = LIZIZ;
        CopyOnWriteArrayList<InterfaceC1917800ztf> copyOnWriteArrayList = sparseArray.get(i);
        sparseArray.remove(i);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1917800ztf> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().TN();
            }
        }
    }

    public static void LIZJ(FragmentActivity fragmentActivity, DitoViewModel ditoViewModel, final Function0 function0, final Function0 function02) {
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            TokenCert tokenCertWith = TokenCert.Companion.with("request_real_location_poi_colllect_list_page");
            C15LU c15lu = new C15LU() { // from class: X.0zto
                @Override // X.C15LU
                public final void onPermissionGranted() {
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // X.C15LU
                public void onPermissionEvent(int i, String str) {
                    C20546815Lj.onPermissionEvent(this, i, str);
                }

                @Override // X.C15LU
                public final void LIZ(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
            };
            C20545915La c20545915La = new C20545915La();
            if (!C163D.LIZIZ(ditoViewModel)) {
                c20545915La.LJIIIIZZ = "scene_type_collect_full_page";
            }
            iPoiServiceLLJJJJLIIL.LJJJJL(fragmentActivity, tokenCertWith, "collect_page", c15lu, c20545915La, Boolean.FALSE);
        }
    }

    public final synchronized void LIZIZ(FragmentActivity fragmentActivity, InterfaceC1917800ztf listener, DitoViewModel ditoViewModel, boolean z) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        SparseArray<CopyOnWriteArrayList<InterfaceC1917800ztf>> sparseArray = LIZIZ;
        int iHashCode2 = 0;
        if (fragmentActivity != null) {
            iHashCode = fragmentActivity.hashCode();
        } else {
            iHashCode = 0;
        }
        CopyOnWriteArrayList<InterfaceC1917800ztf> copyOnWriteArrayList = sparseArray.get(iHashCode);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(listener);
        } else {
            IPermissionKeeperBusinessService iPermissionKeeperBusinessServiceLIZ = PermissionKeeperBusinessService.LIZ();
            if ((!C163D.LIZIZ(ditoViewModel) || ((Boolean) PoiCollectPageLocationSetting.LIZJ.getValue()).booleanValue()) && iPermissionKeeperBusinessServiceLIZ.isEnable() && !z && !C163C.LJIIJ(ditoViewModel)) {
                if (fragmentActivity != null) {
                    iHashCode2 = fragmentActivity.hashCode();
                }
                CopyOnWriteArrayList<InterfaceC1917800ztf> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList2.add(listener);
                sparseArray.put(iHashCode2, copyOnWriteArrayList2);
                LIZJ(fragmentActivity, ditoViewModel, new ALambdaS868S0100000_37((Activity) fragmentActivity, 292), new ALambdaS868S0100000_37((Activity) fragmentActivity, 293));
            } else {
                listener.TN();
            }
        }
    }
}
