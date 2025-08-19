package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20223013xp {
    @JvmStatic
    public static C20223213xr LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C20223213xr) ViewModelProviders.of(activity).get("tag_follow_feed_trigger", C20223213xr.class);
    }
}
