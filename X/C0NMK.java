package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NMK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NMK {
    public static final void LIZ(QUIManager qUIManager, QUIModule root, Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(qUIManager, "<this>");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        if (fragment != null) {
            qUIManager.setFragment(fragment);
        }
        qUIManager.init(root, context, true);
    }
}
