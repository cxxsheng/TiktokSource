package X;

import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.145q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202511145q extends DetailFeedAnimConfig {
    public final VideoViewLocation LIZ;
    public final IPlayerManager LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202511145q(VideoViewLocation videoViewLocation, IPlayerManager sharedPlayManager) {
        super(0);
        Intrinsics.checkNotNullParameter(videoViewLocation, "videoViewLocation");
        Intrinsics.checkNotNullParameter(sharedPlayManager, "sharedPlayManager");
        this.LIZ = videoViewLocation;
        this.LIZIZ = sharedPlayManager;
    }
}
