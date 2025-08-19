package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0X0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845930X0i {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
    }

    public static GradientDrawable LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(context.getColorStateList(R.color.__res_0x7f06012a));
            gradientDrawable.setCornerRadius(i);
            return gradientDrawable;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.not8.mom12", "crec24dra1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZLLL(TextView textView, String str, int i) {
        TextPaint paint;
        if (textView != null) {
            paint = textView.getPaint();
        } else {
            paint = null;
        }
        if (paint == null) {
            return true;
        }
        if ((str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "\n", false, 2, (Object) null)) && paint.measureText(str) < i) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.widget.TextView r11, java.lang.String r12, int r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C845930X0i.LIZJ(android.widget.TextView, java.lang.String, int, int, boolean):java.lang.String");
    }
}
