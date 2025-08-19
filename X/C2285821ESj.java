package X;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import com.ss.android.ugc.aweme.emoji.view.EmojiSpan;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ESj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285821ESj implements TextWatcher, SpanWatcher {
    public final Object a;
    public final AtomicInteger b;

    public C2285821ESj(Object mObject) {
        Intrinsics.checkNotNullParameter(mObject, "mObject");
        this.a = mObject;
        this.b = new AtomicInteger(0);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.text.TextWatcher");
        ((TextWatcher) obj).afterTextChanged(s);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(s, "s");
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.text.TextWatcher");
        ((TextWatcher) obj).beforeTextChanged(s, i, i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(s, "s");
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.text.TextWatcher");
        ((TextWatcher) obj).onTextChanged(s, i, i2, i3);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable text, Object what, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        if (this.b.get() > 0 && (what instanceof EmojiSpan)) {
            return;
        }
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.text.SpanWatcher");
        ((SpanWatcher) obj).onSpanAdded(text, what, i, i2);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable text, Object what, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        if (this.b.get() > 0 && (what instanceof EmojiSpan)) {
            return;
        }
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.text.SpanWatcher");
        ((SpanWatcher) obj).onSpanRemoved(text, what, i, i2);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable text, Object what, int i, int i2, int i3, int i4) {
        int i5 = i3;
        int i6 = i;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(what, "what");
        if (this.b.get() > 0 && (what instanceof EmojiSpan)) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (i6 > i2) {
                i6 = 0;
            }
            if (i5 > i4) {
                i5 = 0;
            }
        }
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.text.SpanWatcher");
        ((SpanWatcher) obj).onSpanChanged(text, what, i6, i2, i5, i4);
    }
}
