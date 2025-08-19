package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C865590Xqk {
    @JvmStatic
    public static C860410XiO LIZ(FragmentActivity activity, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C860410XiO) ViewModelProviders.of(activity).get("FollowEnterDetailViewModel", C860410XiO.class);
    }
}
