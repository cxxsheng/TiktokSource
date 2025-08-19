package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.live.IMSongGroupLiveViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504980JkT {
    @JvmStatic
    public static IMSongGroupLiveViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (IMSongGroupLiveViewModel) ViewModelProviders.of(activity).get(IMSongGroupLiveViewModel.class);
    }
}
