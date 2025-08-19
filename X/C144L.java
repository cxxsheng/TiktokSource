package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECLegacyVideoPlayer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144L, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C144L extends ECVideoPlayerView implements C144M {
    public ArrayList<OnUIPlayListener> n;

    @Override // X.C144M
    public IPlayerManager getPlayerManager() {
        C144M c144m;
        IECVideoPlayer player = getPlayer();
        if (!(player instanceof C144M) || (c144m = (C144M) player) == null) {
            return null;
        }
        return c144m.getPlayerManager();
    }

    @Override // com.bytedance.android.shopping.api.video.ECVideoPlayerView
    public Surface getSurface() {
        ECLegacyVideoPlayer eCLegacyVideoPlayer;
        if (getPlayer() instanceof ECLegacyVideoPlayer) {
            IECVideoPlayer player = getPlayer();
            if (!(player instanceof ECLegacyVideoPlayer) || (eCLegacyVideoPlayer = (ECLegacyVideoPlayer) player) == null) {
                return null;
            }
            return eCLegacyVideoPlayer.g;
        }
        return super.getSurface();
    }

    @Override // com.bytedance.android.shopping.api.video.ECVideoPlayerView
    public TextureView getTextureView() {
        ECLegacyVideoPlayer eCLegacyVideoPlayer;
        if (getPlayer() instanceof ECLegacyVideoPlayer) {
            IECVideoPlayer player = getPlayer();
            if (!(player instanceof ECLegacyVideoPlayer) || (eCLegacyVideoPlayer = (ECLegacyVideoPlayer) player) == null) {
                return null;
            }
            return eCLegacyVideoPlayer.h;
        }
        return super.getTextureView();
    }

    @Override // com.bytedance.android.shopping.api.video.ECVideoPlayerView
    public final void ensurePlayerReady() {
        C144M c144m;
        if (this.n == null) {
            this.n = new ArrayList<>();
        }
        if (getPlayer() == null) {
            super.ensurePlayerReady();
        }
        IECVideoPlayer player = getPlayer();
        if (player instanceof C144M) {
            c144m = (C144M) player;
        } else {
            c144m = null;
        }
        LJI(c144m);
    }

    @Override // X.C144M
    public final void LIZIZ(Video video) {
        C144M c144m;
        Intrinsics.checkNotNullParameter(video, "video");
        IECVideoPlayer player = getPlayer();
        if ((player instanceof C144M) && (c144m = (C144M) player) != null) {
            c144m.LIZIZ(video);
            LJFF(video.getHeight(), video.getWidth());
        }
    }

    @Override // X.C144M
    public final void LIZJ(OnUIPlayListener playListener) {
        C144M c144m;
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        IECVideoPlayer player = getPlayer();
        if ((player instanceof C144M) && (c144m = (C144M) player) != null) {
            c144m.LIZJ(playListener);
            return;
        }
        ArrayList<OnUIPlayListener> arrayList = this.n;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(playListener);
    }

    @Override // X.C144M
    public void setPlayListener(OnUIPlayListener playListener) {
        C144M c144m;
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        ensurePlayerReady();
        IECVideoPlayer player = getPlayer();
        if ((player instanceof C144M) && (c144m = (C144M) player) != null) {
            c144m.setPlayListener(playListener);
            return;
        }
        ArrayList<OnUIPlayListener> arrayList = this.n;
        if (arrayList == null) {
            return;
        }
        arrayList.add(playListener);
    }

    @Override // X.C144M
    public final void LIZLLL(Aweme awe) {
        C144M c144m;
        int height;
        Intrinsics.checkNotNullParameter(awe, "awe");
        ensurePlayerReady();
        IECVideoPlayer player = getPlayer();
        if ((player instanceof C144M) && (c144m = (C144M) player) != null) {
            c144m.LIZLLL(awe);
            Video video = awe.getVideo();
            int width = 0;
            if (video != null) {
                height = video.getHeight();
            } else {
                height = 0;
            }
            Video video2 = awe.getVideo();
            if (video2 != null) {
                width = video2.getWidth();
            }
            LJFF(height, width);
        }
    }

    public final void LJI(C144M c144m) {
        if (c144m != null) {
            if (this.n == null) {
                this.n = new ArrayList<>();
            }
            ArrayList<OnUIPlayListener> arrayList = this.n;
            if (arrayList != null) {
                Iterator<OnUIPlayListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    c144m.setPlayListener(it.next());
                }
            }
            ArrayList<OnUIPlayListener> arrayList2 = this.n;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
    }

    @Override // com.bytedance.android.shopping.api.video.ECVideoPlayerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.sim16.ECAwemeVideoPlayerView", "com_ss_android_ugc_aweme_commerce_sdk_hostimpl_simvideo_ECAwemeVideoPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C144L(Context context, SimPlayerStrategyConfig simPlayerStrategyConfig) {
        super(context, null, 0, simPlayerStrategyConfig);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
