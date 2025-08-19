package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.android.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.android.rifle.xbridge.RifleXBridgeImplProvider;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513400pNP extends AbstractC1513340pNJ {
    @Override // X.AbstractC1513340pNJ
    public final void LIZ(C1513350pNK c1513350pNK, C1513360pNL c1513360pNL, XBridgePlatformType xBridgePlatformType) {
        String str = c1513350pNK.LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("schema");
            str = null;
        }
        boolean z = c1513350pNK.LIZIZ;
        boolean z2 = c1513350pNK.LIZJ;
        Context contextLIZJ = C1513410pNQ.LIZJ(getContextProviderFactory());
        if (contextLIZJ == null) {
            c1513360pNL.LIZ("Context not provided in host");
            return;
        }
        if (z2 && C1531970prM.LIZLLL(str)) {
            if (C1531970prM.LJFF(contextLIZJ, str, true)) {
                c1513360pNL.LIZIZ(new C1513370pNM(), "");
            } else {
                c1513360pNL.LIZ("useSysBrowser but open Browser failed");
            }
        } else {
            IHostRouterDepend iHostRouterDepend = C1544500qBZ.LJII;
            if (iHostRouterDepend != null) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(schema)");
                String scheme = uri.getScheme();
                if (scheme != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    Intrinsics.checkExpressionValueIsNotNull(scheme.toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
                    if (!iHostRouterDepend.openHostScheme(str)) {
                        RifleSettingManager.LIZJ.getClass();
                        C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
                        if (c1541010q5wLIZ != null && c1541010q5wLIZ.LIZLLL()) {
                            RifleEventCenter.LIZLLL.getClass();
                            C1515000pPz.LIZ().LIZ(EventType.X_OPEN, new C1513440pNT(str));
                            c1513360pNL.LIZIZ(new C1513370pNM(), "");
                        } else {
                            RifleXBridgeImplProvider.Companion.getClass();
                            InterfaceC1513460pNV interfaceC1513460pNV = RifleXBridgeImplProvider.depend;
                            if (interfaceC1513460pNV != null && interfaceC1513460pNV.LIZ(contextLIZJ, str)) {
                                c1513360pNL.LIZIZ(new C1513370pNM(), "");
                            } else {
                                c1513360pNL.LIZ("open host scheme failed");
                            }
                        }
                    } else {
                        c1513360pNL.LIZIZ(new C1513370pNM(), "");
                    }
                } else {
                    c1513360pNL.LIZ("open scheme failed, scheme is null");
                }
            }
        }
        if (z) {
            Context context = (Context) provideContext(Context.class);
            if (xBridgePlatformType != XBridgePlatformType.WEB && xBridgePlatformType != XBridgePlatformType.LYNX) {
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            } else {
                C1513410pNQ.LIZ(getContextProviderFactory(), xBridgePlatformType);
            }
        }
        c1513360pNL.LIZIZ(new C1513370pNM(), "");
    }
}
