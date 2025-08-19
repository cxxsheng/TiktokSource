package X;

import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidComposeView;

/* renamed from: X.0FMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393100FMr {
    public static final C393100FMr LIZ = new C393100FMr();

    public final void LIZ(AndroidComposeView androidComposeView) {
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }
}
