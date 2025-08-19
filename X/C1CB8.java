package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.TextureView;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.ss.ttvideoengine.TTVideoEngine;
import defpackage.v2;

/* renamed from: X.1CB8, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CB8 extends RelativeLayout {
    public C1CBH a;
    public final C484670Iso b;

    public C1CBH getVideoController() {
        return this.a;
    }

    public TextureView getRenderView() {
        C1462705hG c1462705hG = this.a.I;
        if (c1462705hG != null) {
            return c1462705hG.getVideoView().getRenderView();
        }
        return null;
    }

    public final void LIZ(Events$OnVideoLogicEvent.Action action) {
        C1CBH c1cbh = this.a;
        if (c1cbh != null) {
            c1cbh.b.onEvent(new Events$OnVideoLogicEvent(action));
            C1CBD.LIZ("stopVideo");
            c1cbh.LIZLLL();
            TTVideoEngine tTVideoEngine = c1cbh.h;
            if (tTVideoEngine != null) {
                tTVideoEngine.stop();
            }
            c1cbh.LJIILLIIL(0, Boolean.TRUE, Events$OnVideoLogicEvent.Action.SEEK_BY_STOP);
            c1cbh.LIZIZ(new C1CBA(113));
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.vi.TTVideoView", "com_minigame_merge_miniapp_video_TTVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1CB8(C484670Iso c484670Iso, Context context) {
        super(context, null, 0);
        this.b = c484670Iso;
    }
}
