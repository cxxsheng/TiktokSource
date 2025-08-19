package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.model.VideoRef;
import defpackage.v2;

/* renamed from: X.1Gsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2350491Gsu extends FrameLayout {
    public C2350551Gt0 a;
    public C2350571Gt2 b;
    public VideoEngineCallback c;
    public VideoEngineInfoListener d;
    public InterfaceC2350661GtB e;
    public DataSource f;

    public final boolean LIZJ() {
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2 != null && c2350571Gt2.f4927m) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.a != null && this.b != null) {
            return true;
        }
        LLog.e("BaseMediaView", "setUpController first before any action");
        return false;
    }

    public final void LIZLLL() {
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2.a != null) {
            c2350571Gt2.a.pause();
        }
    }

    public int getDuration() {
        if (!LIZIZ()) {
            return -1;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2.a != null) {
            return c2350571Gt2.a.getDuration();
        }
        return 0;
    }

    public void setDataSource(DataSource dataSource) {
        this.f = dataSource;
    }

    public void setMediaVideoEngineCallback(InterfaceC2350661GtB interfaceC2350661GtB) {
        this.e = interfaceC2350661GtB;
    }

    public C2350491Gsu(Context context) {
        super(context, null, 0);
    }

    public void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.c = videoEngineCallback;
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2 != null) {
            c2350571Gt2.e = videoEngineCallback;
        }
    }

    public void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        this.d = videoEngineInfoListener;
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2 != null) {
            c2350571Gt2.f = videoEngineInfoListener;
        }
    }

    public void setLoop(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2.a != null) {
            c2350571Gt2.a.setLooping(z);
        }
    }

    public void setMute(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2.a != null) {
            c2350571Gt2.a.setIsMute(z);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.med.v.BaseMediaView", "com_bytedance_lynx_media_view_BaseMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setResolution(String str) {
        Resolution resolution;
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        Resolution[] resolutionArrValues = Resolution.values();
        int length = resolutionArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                resolution = resolutionArrValues[i];
                if (TextUtils.equals(str, resolution.toString(VideoRef.TYPE_VIDEO))) {
                    break;
                } else {
                    i++;
                }
            } else {
                resolution = Resolution.Standard;
                break;
            }
        }
        if (c2350571Gt2.a != null) {
            c2350571Gt2.a.configResolution(resolution);
        }
    }

    public void setSpeed(float f) {
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2.a != null) {
            if (c2350571Gt2.i.getSpeed() == -1.0f) {
                c2350571Gt2.i.setSpeed(1.0f);
            }
            PlaybackParams playbackParams = c2350571Gt2.i;
            playbackParams.setSpeed(f);
            c2350571Gt2.a.setPlaybackParams(playbackParams);
        }
    }

    public C2350491Gsu(Context context, int i) {
        super(context, null, 0);
    }

    public void LJ(C2350551Gt0 c2350551Gt0, InterfaceC2350621Gt7 interfaceC2350621Gt7) {
        if (this.a == c2350551Gt0) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = new C2350571Gt2(getContext(), c2350551Gt0);
        this.b = c2350571Gt2;
        c2350571Gt2.h = interfaceC2350621Gt7;
        VideoEngineCallback videoEngineCallback = this.c;
        if (videoEngineCallback != null) {
            c2350571Gt2.e = videoEngineCallback;
        }
        VideoEngineInfoListener videoEngineInfoListener = this.d;
        if (videoEngineInfoListener != null) {
            c2350571Gt2.f = videoEngineInfoListener;
        }
        DataSource dataSource = this.f;
        if (dataSource != null) {
            c2350571Gt2.g = dataSource;
        }
        this.a = c2350551Gt0;
    }
}
