package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454580HlN {
    public static String LIZ;
    public static long LIZIZ;
    public static String LIZJ;
    public static long LIZLLL;

    public static void LIZIZ(Context context, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (context != null && !TextUtils.isEmpty(msg)) {
            if (!Intrinsics.areEqual(msg, LIZ) || System.currentTimeMillis() - LIZIZ >= 2500) {
                LIZ = msg;
                LIZIZ = System.currentTimeMillis();
                TextView textView = new TextView(new ContextThemeWrapper(context, R.style.__res_0x7f1205f9));
                textView.setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f08046c));
                textView.setText(msg);
                if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                    Toast toast = new Toast(context);
                    toast.setGravity(17, 0, 0);
                    toast.setView(textView);
                    toast.setDuration(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                    return;
                }
                try {
                    Toast toast2 = new Toast(context);
                    toast2.setGravity(17, 0, 0);
                    toast2.setView(textView);
                    toast2.setDuration(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.v.toa.UIToastUtil", "innerShowTextToast", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void LIZ(Context context, Drawable img, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(img, "img");
        if (context != null && !TextUtils.isEmpty(msg)) {
            if (!Intrinsics.areEqual(msg, LIZJ) || System.currentTimeMillis() - LIZLLL >= 2500) {
                LIZJ = msg;
                LIZLLL = System.currentTimeMillis();
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0249, (ViewGroup) null);
                if (viewInflate != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sa_res_0x7f0aae58);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "it.findViewById(R.id.toast_img)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "it.findViewById(R.id.toast_text)");
                    ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(msg);
                    ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageDrawable(img);
                    if (NotificationManagerCompat.from(context).areNotificationsEnabled()) {
                        Toast toast = new Toast(context);
                        toast.setGravity(17, 0, 0);
                        toast.setView(viewInflate);
                        toast.setDuration(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                        return;
                    }
                    try {
                        Toast toast2 = new Toast(context);
                        toast2.setGravity(17, 0, 0);
                        toast2.setView(viewInflate);
                        toast2.setDuration(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.v.toa.UIToastUtil", "innerShowImageToast", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
