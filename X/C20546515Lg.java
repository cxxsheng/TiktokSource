package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.GuideViewType;
import com.ss.android.ugc.aweme.poi.bean.InAppDialogStyle;
import com.ss.android.ugc.aweme.poi.location.permission.PoiCommonInterfaceExperiment;
import com.ss.android.ugc.aweme.poi.location.permission.PoiFrequencyExperiment;
import com.ss.android.ugc.aweme.poi.location.permission.PoiGuideAnimExperiment;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20546515Lg {
    public static Boolean LIZLLL;
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final C20546715Li LIZJ;

    public static boolean LIZ(long j) {
        long millis;
        if (j > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            int iIntValue = ((Number) PoiFrequencyExperiment.LIZ.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    millis = Long.MAX_VALUE;
                } else {
                    millis = TimeUnit.DAYS.toMillis(7L);
                }
            } else {
                millis = TimeUnit.DAYS.toMillis(2L);
            }
            if (jCurrentTimeMillis < millis) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ(FragmentActivity currentActivity) {
        boolean z;
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        TokenCert tokenCert = C19843212df.LIZ;
        C15LU c15lu = new C15LU() { // from class: X.15Lh
            @Override // X.C15LU
            public final void onPermissionGranted() {
                if (C20546515Lg.LIZLLL == null) {
                    C20546515Lg.LIZLLL = Boolean.TRUE;
                    C19843212df.LIZIZ = true;
                }
                Function0<Unit> function0 = this.a.LIZ;
                if (function0 != null) {
                    function0.invoke();
                }
                C19843212df.LIZ();
            }

            @Override // X.C15LU
            public final void LIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (i != 10003 && i != 10007) {
                    if (C20546515Lg.LIZLLL == null) {
                        C20546515Lg.LIZLLL = Boolean.TRUE;
                        C19843212df.LIZIZ = true;
                    }
                } else if (C20546515Lg.LIZLLL == null) {
                    C20546515Lg.LIZLLL = Boolean.FALSE;
                }
                Function0<Unit> function0 = this.a.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // X.C15LU
            public void onPermissionEvent(int i, String eventDesc) {
                Intrinsics.checkNotNullParameter(eventDesc, "eventDesc");
                if (i != 2) {
                    if (i == 3) {
                        this.a.LIZJ.LIZ.storeLong("last_time_displayed_location_service_in_app_dialog", System.currentTimeMillis());
                        return;
                    }
                    return;
                }
                this.a.LIZJ.LIZ.storeLong("last_time_displayed_location_permission_in_app_dialog", System.currentTimeMillis());
            }
        };
        boolean z2 = true;
        if (PoiCommonInterfaceExperiment.LIZIZ() && !LIZ(this.LIZJ.LIZ.getLong("last_time_displayed_location_permission_in_app_dialog", 0L))) {
            z = true;
        } else {
            z = false;
        }
        if (C19843212df.LIZIZ || !PoiCommonInterfaceExperiment.LIZIZ() || LIZ(this.LIZJ.LIZ.getLong("last_time_displayed_location_service_in_app_dialog", 0L)) || !SimpleLocationHelper.Companion.isLocationPermissionsGrantedAllowCache()) {
            z2 = false;
        }
        C15LT c15lt = new C15LT();
        InAppDialogStyle inAppDialogStyle = InAppDialogStyle.BOTTOM;
        c15lt.LJI = inAppDialogStyle;
        C15LZ c15lz = new C15LZ(null, null, null, null);
        c15lz.LJFF = inAppDialogStyle;
        C20545915La c20545915La = new C20545915La(z, z2, c15lt, c15lz);
        c20545915La.LJII = Boolean.valueOf(((Boolean) PoiGuideAnimExperiment.LIZ.getValue()).booleanValue());
        c20545915La.LJFF = GuideViewType.DIALOG;
        PoiServiceImpl.LLJJJJLIIL().LJJJJL(currentActivity, C19843212df.LIZ, "poi_page", c15lu, c20545915La, Boolean.TRUE);
    }

    public C20546515Lg(Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZ = function0;
        this.LIZIZ = function02;
        C20546715Li c20546715Li = new C20546715Li();
        if (c20546715Li.LIZ.getBoolean("has_displayed_location_permission_in_app_dialog", false)) {
            c20546715Li.LIZ.storeLong("last_time_displayed_location_permission_in_app_dialog", System.currentTimeMillis());
            c20546715Li.LIZ.erase("has_displayed_location_permission_in_app_dialog");
        }
        if (c20546715Li.LIZ.getBoolean("has_displayed_location_switch_in_app_dialog", false)) {
            c20546715Li.LIZ.storeLong("last_time_displayed_location_service_in_app_dialog", System.currentTimeMillis());
            c20546715Li.LIZ.erase("has_displayed_location_switch_in_app_dialog");
        }
        this.LIZJ = c20546715Li;
    }
}
