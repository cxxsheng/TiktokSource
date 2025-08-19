package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19256110Ey {
    public Context LIZ;
    public Context LIZIZ;

    public final int LIZ(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nightThemedContext");
            context = null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public final Drawable LIZIZ(int i) {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nightThemedContext");
            context = null;
        }
        return ContextCompat.getDrawable(context, i);
    }

    public final int LIZJ(int i) {
        Context context = this.LIZIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("whiteThemedContext");
            context = null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public final Drawable LIZLLL(int i) {
        Context context = this.LIZIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("whiteThemedContext");
            context = null;
        }
        return ContextCompat.getDrawable(context, i);
    }

    public C19256110Ey(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Resources resources = application.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        Configuration configuration = new Configuration(resources.getConfiguration());
        configuration.uiMode = 32;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(application, configuration);
        Intrinsics.checkNotNullExpressionValue(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, "createConfigurationContext(...)");
        this.LIZ = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
        Resources resources2 = application.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        Configuration configuration2 = new Configuration(resources2.getConfiguration());
        configuration2.uiMode = 16;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(application, configuration2);
        Intrinsics.checkNotNullExpressionValue(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext2, "createConfigurationContext(...)");
        this.LIZIZ = contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext2;
    }
}
