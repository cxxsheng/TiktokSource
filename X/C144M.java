package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;

/* renamed from: X.144M, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C144M {
    void LIZIZ(Video video);

    void LIZJ(OnUIPlayListener onUIPlayListener);

    void LIZLLL(Aweme aweme);

    IPlayerManager getPlayerManager();

    void setPlayListener(OnUIPlayListener onUIPlayListener);
}
