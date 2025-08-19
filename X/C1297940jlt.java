package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jlt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297940jlt {
    public static final C1297950jlu LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (C1297950jlu) ViewModelProviders.of(fragmentActivity).get(C1297950jlu.class);
    }
}
