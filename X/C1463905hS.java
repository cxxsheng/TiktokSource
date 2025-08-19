package X;

import android.os.Build;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1463905hS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (charSequence == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            view.announceForAccessibility(charSequence);
            return;
        }
        if (Intrinsics.areEqual(view.getAccessibilityPaneTitle(), charSequence)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) charSequence);
            sb.append((char) 8203);
            view.setAccessibilityPaneTitle(StringBuilderCache.release(sb));
            return;
        }
        view.setAccessibilityPaneTitle(charSequence);
    }
}
