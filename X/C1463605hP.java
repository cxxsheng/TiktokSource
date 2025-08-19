package X;

import android.os.Build;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1463605hP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 28) {
            if (Intrinsics.areEqual(view.getAccessibilityPaneTitle(), charSequence)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) charSequence);
                sb.append((char) 8203);
                view.setAccessibilityPaneTitle(StringBuilderCache.release(sb));
                return;
            }
            view.setAccessibilityPaneTitle(charSequence);
            return;
        }
        view.announceForAccessibility(charSequence);
    }
}
