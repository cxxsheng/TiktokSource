package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05LQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05LQ {
    public static final C05LQ LIZ = new C05LQ();

    public static C05LR LIZ(TextView protoView, CharSequence text) {
        Intrinsics.checkNotNullParameter(protoView, "protoView");
        Intrinsics.checkNotNullParameter(text, "text");
        if (protoView.getWidth() <= 0) {
            return new C05LR(0);
        }
        DmtTextView dmtTextView = new DmtTextView(protoView.getContext());
        dmtTextView.setTextSize(0, protoView.getTextSize());
        dmtTextView.setLineSpacing(protoView.getLineSpacingExtra(), protoView.getLineSpacingMultiplier());
        dmtTextView.setTypeface(protoView.getTypeface());
        dmtTextView.setIncludeFontPadding(protoView.getIncludeFontPadding());
        dmtTextView.setText(text);
        dmtTextView.measure(View.MeasureSpec.makeMeasureSpec(protoView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return new C05LR(Integer.valueOf(dmtTextView.getMeasuredWidth()), Integer.valueOf(dmtTextView.getMeasuredHeight()), Integer.valueOf(dmtTextView.getLineCount()));
    }
}
