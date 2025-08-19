package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21421718lg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final int i2, final float f, final String str) {
        Context applicationContext;
        Context applicationContext2;
        if (!ExtensionsKt.isMainThread()) {
            ExtensionsKt.runOnUiThread(new Runnable() { // from class: X.18lh
                @Override // java.lang.Runnable
                public final void run() {
                    String message = str;
                    int i3 = i;
                    int i4 = i2;
                    float f2 = f;
                    Intrinsics.checkNotNullParameter(message, "$message");
                    C21421718lg.LIZ(i3, i4, f2, message);
                }
            });
            return;
        }
        View view = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null && (applicationContext2 = applicationContext.getApplicationContext()) != null) {
            if (Build.VERSION.SDK_INT >= 30 && C440450H8u.c.get()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext2, str, i));
                return;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext2, i2);
            float fDip2Px = UIUtils.dip2Px(applicationContext2, f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            gradientDrawable.setCornerRadius(fDip2Px);
            View viewInflate = LayoutInflater.from(applicationContext2).inflate(R.layout.__res_0x7f0d20c7, (ViewGroup) null);
            if (viewInflate != null) {
                viewInflate.setBackground(gradientDrawable);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b)).setText(str);
                view = viewInflate;
            }
            Toast toast = new Toast(applicationContext2);
            toast.setGravity(17, 0, 0);
            toast.setDuration(i);
            toast.setView(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        }
    }
}
