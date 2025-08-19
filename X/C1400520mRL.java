package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400520mRL {
    public static InterfaceC1400690mRc LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null) {
            return null;
        }
        Fragment fragment = videoItemParams.fragment;
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        return C1301480jrb.LIZ(fragment).Yk1(aweme);
    }
}
