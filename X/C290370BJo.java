package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290370BJo {
    public static final void LIZ(FragmentManager manager, DialogFragment dialogFragment, String str) {
        Intrinsics.checkNotNullParameter(dialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        dialogFragment.show(manager, str);
    }
}
