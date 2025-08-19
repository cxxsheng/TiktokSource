package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1146490fpc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    @Override // java.lang.Runnable
    public final void run() {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        Context context = this.a;
        String str = this.b;
        int i = this.c;
        int i2 = this.d;
        luckyDogApiConfigManager.getClass();
        ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
        if (iLuckyDogAppConfig != null && iLuckyDogAppConfig.showToast(context, str, i, i2)) {
            return;
        }
        int i3 = this.c;
        if (i3 == 0) {
            ToastUtil.LIZ(this.d, this.a, this.b);
            return;
        }
        Context context2 = this.a;
        String str2 = this.b;
        int i4 = this.d;
        Context applicationContext = context2.getApplicationContext();
        View viewInflate = LayoutInflater.from(applicationContext).inflate(R.layout.__res_0x7f0d235d, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b)).setText(str2);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_icon)).setImageResource(i3);
        ToastUtil.LIZIZ(applicationContext, i4, viewInflate);
    }

    public RunnableC1146490fpc(Context context, String str, int i, int i2) {
        this.a = context;
        this.b = str;
        this.c = i;
        this.d = i2;
    }
}
