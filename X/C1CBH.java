package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CBH, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CBH extends C1CBK implements InterfaceC2230391CBe {
    public WeakReference<Context> H;
    public C1462705hG I;

    public void LJIJJLI(boolean z, Events$OnVideoLogicEvent.Action action) {
    }

    @Override // X.C1CBK
    public final void LJIIIZ() {
        super.LJIIIZ();
        LIZIZ(new C1CBA(107));
    }

    @Override // X.C1CBK
    public void LJIIJ() {
        super.LJIIJ();
        LIZIZ(new C1CBA(105));
    }

    @Override // X.C1CBK
    public final void LJIILL() {
        super.LJIILL();
        LIZIZ(new C1CBA(101));
    }

    @Override // X.C1CAS
    public final VideoGestureSupportViewGroup getPluginMainContainer() {
        C1462705hG c1462705hG = this.I;
        if (c1462705hG != null) {
            return c1462705hG.getPluginMainContainer();
        }
        return null;
    }

    @Override // X.C1CAS
    public final Context getContext() {
        WeakReference<Context> weakReference = this.H;
        if (weakReference != null && weakReference.get() != null) {
            return this.H.get();
        }
        return null;
    }

    public C1CBH(C484670Iso c484670Iso) {
        super(c484670Iso);
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onError(Error error) {
        super.onError(error);
        LIZIZ(new C1CBA(110));
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        super.onRenderStart(tTVideoEngine);
        LIZIZ(new C1CBA(109));
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onPrepare(TTVideoEngine tTVideoEngine) {
        super.onPrepare(tTVideoEngine);
        LIZIZ(new C1CBA(100));
        VideoModelWrap videoModelWrap = this.z;
        if (videoModelWrap != null) {
            if (!videoModelWrap.needSkipPosterOnceForLoop) {
                if (this.g) {
                    Bundle bundle = new Bundle();
                    bundle.putString("poster", this.z.poster);
                    LIZIZ(new C1CBA(208, bundle));
                    this.g = false;
                    return;
                }
                return;
            }
            videoModelWrap.needSkipPosterOnceForLoop = false;
        }
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        super.onPrepared(tTVideoEngine);
        C1CBA c1cba = new C1CBA(108);
        if (this.h != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("duration", this.h.getDuration());
            c1cba.LIZIZ = bundle;
        }
        LIZIZ(c1cba);
    }

    @Override // X.AbstractC2230091CAa, X.C1CAS
    public void LIZ(C1CAZ c1caz) {
        int i = c1caz.LIZ;
        if (i == 2009) {
            int iIntValue = ((Integer) c1caz.LIZIZ).intValue();
            if (iIntValue >= 0) {
                LJIILLIIL(iIntValue, null, Events$OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE);
                return;
            }
            return;
        }
        if (i != 2015) {
            return;
        }
        final float fFloatValue = ((Float) c1caz.LIZIZ).floatValue();
        this.e.setSpeed(fFloatValue);
        this.h.setPlaybackParams(this.e);
        Bundle bundle = new Bundle();
        bundle.putFloat("speed", fFloatValue);
        LIZIZ(new C1CBA(120, bundle));
        this.b.onEvent(new Events$OnVideoLogicEvent(Events$OnVideoLogicEvent.Action.SET_SPEED_BY_UI_CONTROLS));
        this.b.onEvent(new C1CBU(fFloatValue) { // from class: X.1CBO
            public final float LIZIZ;

            {
                super("onVideoPlaybackRate");
                this.LIZIZ = fFloatValue;
            }

            @Override // X.C1CBU
            public final JSONObject LIZ(JSONObject jsonObject) throws JSONException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                jsonObject.put("playbackRate", Float.valueOf(this.LIZIZ));
                return jsonObject;
            }
        });
    }

    @Override // X.AbstractC2230091CAa, X.C1CAS
    public final void execCommand(int i) {
        if (i != 1002) {
            if (i != 1004) {
                if (i != 2010) {
                    if (i != 2007) {
                        if (i != 2008) {
                            switch (i) {
                                case 2012:
                                    C1CBD.LIZ("retry");
                                    int i2 = this.l;
                                    if (i2 > 0) {
                                        this.n = i2;
                                    }
                                    VideoModelWrap videoModelWrap = this.z;
                                    if (videoModelWrap != null) {
                                        LJIILJJIL(videoModelWrap, true);
                                        break;
                                    }
                                    break;
                                case 2013:
                                    LJIIZILJ(true, Events$OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS);
                                    break;
                                case 2014:
                                    LJIIZILJ(false, Events$OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS);
                                    break;
                            }
                            return;
                        }
                        LJIILIIL(Events$OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE);
                        return;
                    }
                    LJIJI(Events$OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE);
                    return;
                }
                HandlerC1234310i7G handlerC1234310i7G = this.y;
                if (handlerC1234310i7G == null) {
                    return;
                }
                QmiHandler.removeMessages2(handlerC1234310i7G, 101);
                return;
            }
            if (!this.i.e) {
                return;
            }
            LJIJJLI(false, Events$OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_UI_CONTROLS);
            return;
        }
        LJIJJLI(!this.i.e, Events$OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_UI_CONTROLS);
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        super.onCompletion(tTVideoEngine);
        TTVideoEngine tTVideoEngine2 = this.h;
        if ((tTVideoEngine2 != null && tTVideoEngine2.getPlaybackState() == 0 && this.k) || this.f) {
            C1CBA c1cba = new C1CBA(208);
            if (this.z != null) {
                Bundle bundle = new Bundle();
                bundle.putString("poster", this.z.poster);
                c1cba.LIZIZ = bundle;
            }
            LIZIZ(c1cba);
            C1CBA c1cba2 = new C1CBA(102);
            if (this.h != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("duration", this.h.getDuration());
                c1cba2.LIZIZ = bundle2;
            }
            LIZIZ(c1cba2);
        }
    }

    @Override // X.C1CBK
    public void LJIIJJI(int i, int i2) {
        C1CBA c1cba = new C1CBA(111);
        Bundle bundle = new Bundle();
        bundle.putInt("duration", this.f4623m);
        bundle.putInt("position", this.l);
        c1cba.LIZIZ = bundle;
        LIZIZ(c1cba);
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("percent", i);
        LIZIZ(new C1CBA(106, bundle));
    }

    public void onFullScreen(boolean z, int i) {
        C1CBA c1cba = new C1CBA(202);
        Bundle bundle = new Bundle();
        bundle.putBoolean("fullscreen", z);
        bundle.putInt("orientation", i);
        c1cba.LIZIZ = bundle;
        LIZIZ(c1cba);
    }

    @Override // X.C1CBK, com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        super.onPlaybackStateChanged(tTVideoEngine, i);
        if (i == 1) {
            LIZIZ(new C1CBA(103));
        } else {
            if (i != 2) {
                return;
            }
            LIZIZ(new C1CBA(104));
        }
    }
}
