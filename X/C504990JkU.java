package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504990JkU {
    @JvmStatic
    public static SessionListUserActiveViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (SessionListUserActiveViewModel) ViewModelProviders.of(activity).get(SessionListUserActiveViewModel.class);
    }
}
