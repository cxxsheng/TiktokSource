package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694730u5s {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, String eventType, VideoItemParams videoItemParams, Aweme aweme, long j, C1694570u5c factory) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        LynxViewPreloadManager lynxViewPreloadManager = LynxViewPreloadManager.LIZ;
        LynxViewPreloadManager.LJFF(fragmentActivity, eventType, videoItemParams, aweme, j, factory);
    }
}
