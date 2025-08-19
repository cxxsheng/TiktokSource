package X;

import android.content.Context;
import android.content.res.Configuration;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271890j5s {
    public static InterfaceC1238620iED LIZ;

    public static Context LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 32;
        if (LIZ != null) {
            C1EI9.LIZJ("dux.ThemeHelper", "createForceNightModeContext(): using delegate method");
            InterfaceC1238620iED interfaceC1238620iED = LIZ;
            Intrinsics.checkNotNull(interfaceC1238620iED);
            interfaceC1238620iED.getClass();
            if (!z) {
                i = 16;
            }
            return C12ZW.LIZ(i, context);
        }
        C1EI9.LIZJ("dux.ThemeHelper", "createForceNightModeContext(): using original method");
        Configuration configuration = new Configuration();
        configuration.setTo(context.getResources().getConfiguration());
        if (!z) {
            i = 16;
        }
        configuration.uiMode = (configuration.uiMode & (-49)) | i;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
        Intrinsics.checkNotNullExpressionValue(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, "createConfigurationContext(...)");
        return contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
    }
}
