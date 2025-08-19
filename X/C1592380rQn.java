package X;

import android.text.Spannable;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592380rQn {
    public static final C1592390rQo LIZ = new Spannable.Factory() { // from class: X.0rQo
        @Override // android.text.Spannable.Factory
        public final Spannable newSpannable(CharSequence charSequence) {
            Spannable spannable;
            if (!(charSequence instanceof Spannable) || (spannable = (Spannable) charSequence) == null) {
                Spannable spannableNewSpannable = super.newSpannable(charSequence);
                Intrinsics.checkNotNullExpressionValue(spannableNewSpannable, "newSpannable(...)");
                return spannableNewSpannable;
            }
            return spannable;
        }
    };
    public static final int LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rQo] */
    static {
        Object value = PublicScreenABHelper.LJJIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZIZ = 1000 / ((Number) value).intValue();
    }

    public static void LIZ(TextView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSpannableFactory(LIZ);
        if (view instanceof NoMoreSpaceTextView) {
            ((NoMoreSpaceTextView) view).setAlwaysInvalidateIntervalInMS(LIZIZ);
        }
    }

    public static void LIZIZ(TextView view, CharSequence chatSequence) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(chatSequence, "chatSequence");
        if (!Intrinsics.areEqual(view.getText(), chatSequence)) {
            view.setText(chatSequence, TextView.BufferType.SPANNABLE);
        }
    }
}
