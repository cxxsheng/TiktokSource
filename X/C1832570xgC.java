package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832570xgC {
    public static final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZ(32, context), R.color.TextSecondary);
    }

    public static final Drawable LIZJ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context baseContext = context;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        }
        return ContextCompat.getDrawable(LIZ(32, context), i);
    }

    public static final Context LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Resources resources = platformAbility.getApplication().getApplicationContext().getResources();
        Configuration configuration = new Configuration();
        configuration.setTo(resources.getConfiguration());
        configuration.uiMode = i | (configuration.uiMode & (-49));
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context.getApplicationContext(), configuration);
        InterfaceC1740700vI1 application = platformAbility.getApplication();
        AssetManager assets = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        application.supportAssetManager(assets);
        Intrinsics.checkNotNull(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
        return contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
    }
}
