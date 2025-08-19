package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.settings.DitoCommonSetting;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.model.response.exceptions.ApiException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1913350zmU implements InterfaceC1908640zet {
    public static C1913370zmW LJII(DitoViewModel ditoViewModel) {
        Map<String, C1913370zmW> ditoRecoveryConfig = DitoCommonSettings.LIZ().getDitoRecoveryConfig();
        if (ditoRecoveryConfig != null) {
            return ditoRecoveryConfig.get(ditoViewModel.d);
        }
        return null;
    }

    @Override // X.InterfaceC1908640zet
    public final boolean LIZIZ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        C1913400zmZ c1913400zmZLJI = LJI(ditoViewModel);
        if (c1913400zmZLJI == null || !Intrinsics.areEqual(c1913400zmZLJI.LIZ(), Boolean.TRUE)) {
            return false;
        }
        LIZ(ditoViewModel);
        return true;
    }

    public static ViewGroup LJ(DitoViewModel ditoViewModel) {
        int i = ditoViewModel.a.cW().LJ.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
            } else {
                return ditoViewModel.a.kW();
            }
        }
        return ditoViewModel.a.kW();
    }

    public static C1913400zmZ LJI(DitoViewModel ditoViewModel) {
        Map<String, C1913400zmZ> ditoPageRecoveryConfig;
        DitoPageInfo pageInfo;
        C1913400zmZ disasterRecoveryConfig;
        DitoPage ditoPage = ditoViewModel.y;
        if (ditoPage == null || (pageInfo = ditoPage.getPageInfo()) == null || (disasterRecoveryConfig = pageInfo.getDisasterRecoveryConfig()) == null) {
            DitoCommonSetting ditoCommonSetting = DitoCommonSettings.LIZ;
            String str = ditoViewModel.d;
            if (str != null && (ditoPageRecoveryConfig = DitoCommonSettings.LIZ().getDitoPageRecoveryConfig()) != null) {
                return ditoPageRecoveryConfig.get(str);
            }
            return null;
        }
        return disasterRecoveryConfig;
    }

    @Override // X.InterfaceC1908640zet
    public final boolean LIZ(DitoViewModel ditoViewModel) {
        C1913400zmZ c1913400zmZLJI;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Dito dito = Dito.LIZ;
        Intrinsics.checkNotNullParameter(dito, "<this>");
        InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(dito);
        Context contextLIZIZ = null;
        if (interfaceC1912690zlQLIZLLL != null) {
            interfaceC1912690zlQLIZLLL.LJ();
            C1913410zma c1913410zma = C1913410zma.LIZ;
            if (c1913410zma != null) {
                contextLIZIZ = c1913410zma.LIZIZ();
            }
        }
        if (contextLIZIZ == null || !C433140Grt.LIZ(contextLIZIZ) || (c1913400zmZLJI = LJI(ditoViewModel)) == null || (strLIZIZ = c1913400zmZLJI.LIZIZ()) == null) {
            return false;
        }
        return LIZLLL(ditoViewModel, strLIZIZ);
    }

    public Integer LJFF(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof ApiException) {
            return Integer.valueOf(((ApiException) throwable).getErrorCode());
        }
        if (throwable instanceof CronetIOException) {
            return Integer.valueOf(((CronetIOException) throwable).getStatusCode());
        }
        return null;
    }

    public static boolean LIZLLL(DitoViewModel ditoViewModel, String str) {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downgrade by h5, originalH5Url ");
        sb.append(str);
        c1916390zrO.i("PageRecovery", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            return false;
        }
        String strZW = ditoViewModel.a.zW(str);
        ViewGroup viewGroupLJ = LJ(ditoViewModel);
        if (viewGroupLJ == null) {
            return false;
        }
        try {
            Context context = viewGroupLJ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "containerView.context");
            BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
            viewGroupLJ.addView(bulletContainerView, new ViewGroup.LayoutParams(-1, -1));
            bulletContainerView.setBackgroundColor(-1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("final h5 url ");
            sb2.append(strZW);
            c1916390zrO.i("PageRecovery", StringBuilderCache.release(sb2));
            Uri uri = Uri.parse(strZW);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(h5Url)");
            bulletContainerView.loadUri(uri, null, null);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.rec40.dit20", "dow2bh5", "java/lang/Throwable", ProfileManager.VERSION);
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("failed to downgrade by h5 ");
            sb3.append(th.getMessage());
            c1916390zrO2.e("PageRecovery", StringBuilderCache.release(sb3));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0249 A[PHI: r0 r11
      0x0249: PHI (r0v48 java.util.List<java.lang.Integer>) = (r0v35 java.util.List<java.lang.Integer>), (r0v50 java.util.List<java.lang.Integer>) binds: [B:112:0x0247, B:110:0x0241] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r11v2 X.01Mv) = (r11v1 X.01Mv), (r11v4 X.01Mv) binds: [B:112:0x0247, B:110:0x0241] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x024f A[PHI: r0
      0x024f: PHI (r0v47 java.util.List<java.lang.Integer>) = (r0v35 java.util.List<java.lang.Integer>), (r0v48 java.util.List<java.lang.Integer>) binds: [B:112:0x0247, B:114:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1908640zet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r19, boolean r20, java.lang.Throwable r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1913350zmU.LIZJ(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, boolean, java.lang.Throwable):boolean");
    }

    public static void LJIIIIZZ(String str, String str2, C1913370zmW c1913370zmW, DitoViewModel ditoViewModel) {
        Dito dito = Dito.LIZ;
        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
        if (interfaceC1293750jf8LJII != null) {
            ((C1906390zbG) interfaceC1293750jf8LJII).LIZIZ("dito_recovery_backup", MapsKt__MapsKt.mapOf(TuplesKt.to("type", str), TuplesKt.to("status_code", str2), TuplesKt.to(Scene.SCENE_SERVICE, ditoViewModel.d), TuplesKt.to("static_schema_title", c1913370zmW.LIZLLL()), TuplesKt.to("biz_code", C1912220zkf.LIZLLL(ditoViewModel))));
        }
    }
}
