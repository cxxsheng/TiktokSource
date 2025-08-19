package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1444405eJ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.text.SpannableStringBuilder] */
    public static final void LIZ(TextView textView, final FragmentActivity activity, TextView textView2, final Aweme aweme, String str) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T t2 = str;
        if (str == null) {
            t2 = "此文稿由人工智能识别，仅供参考";
        }
        objectRef.element = t2;
        VisualSpeechMiscHelper.LIZ.getClass();
        if (VisualSpeechMiscHelper.LIZ(aweme) && (drawable = ContextCompat.getDrawable(activity, R.drawable.__res_0x7f082e77)) != null) {
            float f = 12;
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
            CenterImageSpan centerImageSpan = new CenterImageSpan(drawable);
            ?? spannableStringBuilder = new SpannableStringBuilder((CharSequence) objectRef.element);
            int length = ((CharSequence) objectRef.element).length();
            int i = length + 1;
            spannableStringBuilder.append("?");
            spannableStringBuilder.setSpan(centerImageSpan, length, i, 33);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.05eI
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    VisualSpeechMiscHelper visualSpeechMiscHelper = VisualSpeechMiscHelper.LIZ;
                    Aweme aweme2 = aweme;
                    FragmentActivity fragmentActivity = activity;
                    visualSpeechMiscHelper.getClass();
                    VisualSpeechMiscHelper.LIZIZ(fragmentActivity, aweme2, true);
                }
            }, length, i, 33);
            objectRef.element = spannableStringBuilder;
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        textView2.setText((CharSequence) objectRef.element);
    }
}
