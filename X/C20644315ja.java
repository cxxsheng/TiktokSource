package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxViewBuilder;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20644315ja {
    public static final C20644415jb LIZ = new InterfaceC20644215jZ() { // from class: X.15jb
        public boolean LIZ = true;

        @Override // X.InterfaceC20644215jZ
        public final void LIZ(Resources resources, FontMode fontMode) {
            float viewZoom;
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(fontMode, "fontMode");
            try {
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                Configuration configuration = resources.getConfiguration();
                Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
                if (displayMetrics.densityDpi / SystemFontScaleHelper.LIZJ() > 1.05f) {
                    viewZoom = 1.0f;
                } else {
                    viewZoom = fontMode.getViewZoom();
                }
                float f = displayMetrics.density * viewZoom;
                int i = (int) (displayMetrics.densityDpi * viewZoom);
                configuration.screenHeightDp = (int) (configuration.screenHeightDp / viewZoom);
                configuration.screenWidthDp = (int) (configuration.screenWidthDp / viewZoom);
                configuration.fontScale = fontMode.getFontScale();
                configuration.densityDpi = i;
                displayMetrics.density = f;
                displayMetrics.densityDpi = i;
                displayMetrics.scaledDensity = f * fontMode.getFontScale();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, displayMetrics);
                if (this.LIZ) {
                    LynxViewBuilder.setDefaultDensity(Float.valueOf(displayMetrics.density));
                    this.LIZ = false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.aw.lar.str.fon8", "ufoncon", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
        @Override // X.InterfaceC20644215jZ
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZIZ(android.content.res.Resources r8, com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r9) {
            /*
                r7 = this;
                java.lang.String r0 = "resources"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.String r0 = "fontMode"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FontMode.Uninitialized
                r6 = 1
                if (r9 != r0) goto L10
                return r6
            L10:
                android.content.res.Configuration r5 = r8.getConfiguration()
                java.lang.String r0 = "getConfiguration(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
                android.util.DisplayMetrics r2 = r8.getDisplayMetrics()
                float r1 = r9.getViewZoom()
                r0 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 == 0) goto L35
                int r1 = android.os.Build.VERSION.SDK_INT
                r0 = 24
                if (r1 < r0) goto L43
                int r1 = r2.densityDpi
                int r0 = com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontScaleHelper.LIZJ()
                if (r1 == r0) goto L60
            L35:
                r2 = 1
            L36:
                float r1 = r5.fontScale
                float r0 = r9.getFontScale()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 != 0) goto L62
                if (r2 == 0) goto L62
                return r6
            L43:
                float r1 = r2.scaledDensity
                int r0 = r2.densityDpi
                float r0 = (float) r0
                float r1 = r1 / r0
                float r0 = r5.fontScale
                float r1 = r1 / r0
                double r3 = (double) r1
                r1 = 4607204936798154260(0x3ff0147ae147ae14, double:1.005)
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 > 0) goto L60
                r1 = 4607137382803743703(0x3fefd70a3d70a3d7, double:0.995)
                int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r0 > 0) goto L60
                goto L35
            L60:
                r2 = 0
                goto L36
            L62:
                r6 = 0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C20644415jb.LIZIZ(android.content.res.Resources, com.ss.ugc.aweme.large_font_mode_api.enums.FontMode):boolean");
        }
    };
    public static final C20644515jc LIZIZ = new InterfaceC20644215jZ() { // from class: X.15jc
        public float LIZ = 3.0f;

        @Override // X.InterfaceC20644215jZ
        public final void LIZ(Resources resources, FontMode fontMode) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(fontMode, "fontMode");
            Configuration configuration = resources.getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            float fontScale = fontMode.getFontScale();
            configuration.fontScale = fontScale;
            float f = displayMetrics.density;
            displayMetrics.scaledDensity = fontScale * f;
            this.LIZ = f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, displayMetrics);
        }

        @Override // X.InterfaceC20644215jZ
        public final boolean LIZIZ(Resources resources, FontMode fontMode) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(fontMode, "fontMode");
            if (fontMode == FontMode.Uninitialized || (resources.getConfiguration().fontScale == fontMode.getFontScale() && this.LIZ == resources.getDisplayMetrics().density)) {
                return true;
            }
            return false;
        }
    };
}
