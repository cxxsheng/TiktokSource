package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hD5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199480hD5 {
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
