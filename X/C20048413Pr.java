package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.13Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20048413Pr implements InterfaceC879650YWa {
    @Override // X.InterfaceC879650YWa
    public final Video LIZ(Aweme aweme) {
        if (aweme != null && aweme.getLongVideos() != null && aweme.getLongVideos().size() > 0) {
            return aweme.getLongVideos().get(0).getVideo();
        }
        return null;
    }
}
