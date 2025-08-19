package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C458610Hrs implements InterfaceC1297820jlh {
    public final AppCompatActivity a;
    public final int b;
    public final int c;

    @Override // X.InterfaceC1297820jlh
    public void LIZ(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Resources resources = this.a.getBaseContext().getResources();
        Configuration configuration = this.a.getBaseContext().getResources().getConfiguration();
        if (configuration != null) {
            configuration.mcc = newBase.getResources().getConfiguration().mcc;
        } else {
            configuration = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources, configuration, this.a.getBaseContext().getResources().getDisplayMetrics());
    }

    @Override // X.InterfaceC1297820jlh
    public Context LIZIZ(Context originContext) {
        Intrinsics.checkNotNullParameter(originContext, "originContext");
        Configuration configuration = new Configuration(originContext.getResources().getConfiguration());
        configuration.mcc = this.c;
        configuration.uiMode = (this.b & 48) | (configuration.uiMode & (-49));
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(originContext, configuration);
        Intrinsics.checkNotNullExpressionValue(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, "createConfigurationContext(...)");
        return contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext;
    }

    @Override // X.InterfaceC1297820jlh
    public void LIZJ(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        if ((this.b & 48) == 16) {
            this.a.getDelegate().setLocalNightMode(1);
        } else {
            this.a.getDelegate().setLocalNightMode(2);
        }
    }

    public C458610Hrs(AppCompatActivity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = i;
        this.c = i2;
    }
}
