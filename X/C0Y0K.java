package X;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0Y0K, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y0K extends AccessibilityDelegateCompat {
    public final int a;
    public final TextView b;
    public final C0Y0J c;

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        int i;
        CharSequence text;
        Character orNull;
        char cCharValue;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        C0Y0J c0y0j = this.c;
        if (c0y0j != null) {
            i = c0y0j.get();
        } else {
            i = this.a;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SearchTool.LJIIIIZZ(i));
        TextView textView = this.b;
        if (textView == null || (text = textView.getText()) == null || (orNull = StringsKt___StringsKt.getOrNull(text, 0)) == null || '0' > (cCharValue = orNull.charValue()) || cCharValue >= ':') {
            text = "";
        }
        sb.append((Object) text);
        host.setContentDescription(StringBuilderCache.release(sb));
        super.onInitializeAccessibilityEvent(host, event);
    }

    public C0Y0K(int i, TextView textView, C0Y0J c0y0j) {
        this.a = i;
        this.b = textView;
        this.c = c0y0j;
    }
}
