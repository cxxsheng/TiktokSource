package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620230OEg {
    public static final LifecycleOwner LIZ(QContext qContext) {
        LifecycleOwner viewLifecycleOwner;
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Fragment fragment = qContext.getFragment();
        if (fragment == null || (viewLifecycleOwner = fragment.getViewLifecycleOwner()) == null) {
            return qContext.lifecycleOwner();
        }
        return viewLifecycleOwner;
    }
}
