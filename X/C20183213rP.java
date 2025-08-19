package X;

import com.bytedance.android.shopping.api.video.AVScene;
import com.ss.android.ugc.aweme.commerce.sdk.videosession.VideoPlayInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13rP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20183213rP {
    public final OnUIPlayListener LIZ;
    public final boolean LIZIZ;
    public final AVScene LIZJ;
    public IPlayerManager LIZLLL;
    public Aweme LJ;
    public final VideoSurfaceHolderImpl LJFF;
    public final C19518811Hz LJI;

    public C20183213rP(KeepSurfaceTextureView keepSurfaceTextureView, OnUIPlayListener mPlayListener, AVScene scene) {
        Intrinsics.checkNotNullParameter(mPlayListener, "mPlayListener");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = mPlayListener;
        this.LIZIZ = false;
        this.LIZJ = scene;
        this.LJFF = VideoSurfaceHolderImpl.LJJIIJ(keepSurfaceTextureView);
        IPlayerManager iPlayerManager = this.LIZLLL;
        if (iPlayerManager != null) {
            iPlayerManager.getDuration();
        }
        C19518811Hz c19518811Hz = new C19518811Hz();
        c19518811Hz.LIZ.put(VideoPlayInfo.class, new ALambdaS924S0100000_40(this, 44));
        AFLambdaS386S0000000_28 videoProvider = AFLambdaS386S0000000_28.get$arr$(29);
        Intrinsics.checkNotNullParameter(videoProvider, "videoProvider");
        c19518811Hz.LIZ.put(Aweme.class, videoProvider);
        this.LJI = c19518811Hz;
    }
}
