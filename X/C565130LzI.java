package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565130LzI {
    public static final LifecycleCoroutineScope LIZ(QContext qContext) {
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        return LifecycleOwnerKt.getLifecycleScope(qContext.lifecycleOwner());
    }
}
