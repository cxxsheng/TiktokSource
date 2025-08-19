package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.decoupling.service.PluginResourcesAdaptAdaptServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ZW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZW {
    public static final int LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZ(16, context), i);
    }

    public static final Context LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Resources resources = C840820Wrt.LIZJ().getResources();
        Configuration configuration = new Configuration();
        configuration.setTo(resources.getConfiguration());
        configuration.uiMode = i | (configuration.uiMode & (-49));
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context.getApplicationContext(), configuration);
        PluginResourcesAdaptAdaptServiceImpl.LIZIZ().supportAssetManager(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getAssets());
        Intrinsics.checkNotNull(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
        return contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
    }

    public static final Drawable LIZJ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        }
        return ContextCompat.getDrawable(LIZ(16, context), i);
    }

    public static final Drawable LIZLLL(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        }
        return ContextCompat.getDrawable(LIZ(32, context), i);
    }
}
