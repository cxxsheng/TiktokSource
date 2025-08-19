package X;

import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305281F5f implements C1F67 {
    public final /* synthetic */ IAnnieXRedirectProcessor.RedirectCallback LIZ;

    public C2305281F5f(IAnnieXRedirectProcessor.RedirectCallback redirectCallback) {
        this.LIZ = redirectCallback;
    }

    @Override // X.C1F67
    public final void onSuccess(String finalSchema) {
        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
        IAnnieXRedirectProcessor.RedirectCallback redirectCallback = this.LIZ;
        if (redirectCallback != null) {
            redirectCallback.onSuccess(finalSchema);
        }
    }

    @Override // X.C1F67
    public final void onFail(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IAnnieXRedirectProcessor.RedirectCallback redirectCallback = this.LIZ;
        if (redirectCallback != null) {
            redirectCallback.onFail(i, msg);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(BulletEnv.Companion.getInstance().getApplication(), "加载失败，请重试", 0));
    }
}
