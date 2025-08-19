package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19394310nS {
    @JvmStatic
    public static C19394410nT LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C19394410nT) ViewModelProviders.of(activity).get("MixFansNoticeAddFriendsViewModel", C19394410nT.class);
    }
}
