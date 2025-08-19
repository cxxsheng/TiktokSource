package X;

import android.content.Context;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.lynx.media.playable.IVideoEnginePlayable;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2350441Gsp implements IVideoEnginePlayable {
    public final Context LIZ;
    public C2350491Gsu LIZIZ;
    public C2350551Gt0 LIZJ;
    public WeakReference<TTVideoEngine> LIZLLL;
    public Map<Integer, ? extends Pair<? extends Object, ? extends IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> LJ;

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void destroy() {
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null && c2350491Gsu.LIZIZ()) {
            C2350571Gt2 c2350571Gt2 = c2350491Gsu.b;
            if (c2350571Gt2.a != null) {
                WeakHandler weakHandler = c2350571Gt2.f4928t;
                if (weakHandler != null) {
                    QmiHandler.removeMessages2(weakHandler, 201);
                }
                c2350571Gt2.f4927m = false;
                c2350571Gt2.o = false;
                c2350571Gt2.a.releaseAsync();
                c2350571Gt2.a = null;
            }
        }
    }

    public AbstractC2350441Gsp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJ(InterfaceC2343931GiK interfaceC2343931GiK) {
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null) {
            c2350491Gsu.LIZLLL();
        }
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJIIJJI(InterfaceC2350661GtB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null) {
            c2350491Gsu.setMediaVideoEngineCallback(callback);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void setDataSource(DataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null) {
            c2350491Gsu.setDataSource(dataSource);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void setVideoEngineCallback(VideoEngineCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null) {
            c2350491Gsu.setVideoEngineCallback(callback);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void setVideoEngineInfoListener(VideoEngineInfoListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null) {
            c2350491Gsu.setVideoEngineInfoListener(callback);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LIZIZ(InterfaceC2343931GiK interfaceC2343931GiK) {
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null && c2350491Gsu.LIZIZ()) {
            C2350571Gt2 c2350571Gt2 = c2350491Gsu.b;
            if (c2350571Gt2.a != null) {
                c2350571Gt2.a.stop();
            }
        }
        if (interfaceC2343931GiK != null) {
            interfaceC2343931GiK.LIZ(0, null, 0, null);
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final void LJIIIIZZ(Map<Integer, ? extends Pair<? extends Object, ? extends IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        WeakReference<TTVideoEngine> weakReference = this.LIZLLL;
        if (weakReference != null && weakReference.get() != null) {
            LJIILL(options);
        } else {
            this.LJ = options;
        }
    }

    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
    public final int LIZJ(C1GZW c1gzw) {
        boolean z;
        C2350491Gsu c2350491Gsu = this.LIZIZ;
        if (c2350491Gsu != null && !c2350491Gsu.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (c1gzw != null) {
                c1gzw.LIZ(7, null, -1, "player is not prepared");
            }
            return -1;
        }
        if (c1gzw != null) {
            c1gzw.LIZ(0, new C2350451Gsq(this), 0, null);
        }
        C2350491Gsu c2350491Gsu2 = this.LIZIZ;
        if (c2350491Gsu2 == null) {
            return -1;
        }
        return c2350491Gsu2.getDuration();
    }

    public boolean LJIILLIIL(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.containsKey("muted") && !params.containsKey("loop") && !params.containsKey("speed")) {
            return false;
        }
        return true;
    }

    public final void LJIILL(Map<Integer, ? extends Pair<? extends Object, ? extends IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType>> options) {
        TTVideoEngine tTVideoEngine;
        Intrinsics.checkNotNullParameter(options, "options");
        WeakReference<TTVideoEngine> weakReference = this.LIZLLL;
        if (weakReference != null && (tTVideoEngine = weakReference.get()) != null) {
            Iterator<T> it = options.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int i = C2349251Gqu.LIZ[((IVideoEnginePlayable.IVideoEnginePlayablePlayOptionType) ((Pair) entry.getValue()).getSecond()).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                tTVideoEngine.setFloatOption(((Number) entry.getKey()).intValue(), ((Float) ((Pair) entry.getValue()).getFirst()).floatValue());
                            }
                        } else {
                            tTVideoEngine.setLongOption(((Number) entry.getKey()).intValue(), ((Long) ((Pair) entry.getValue()).getFirst()).longValue());
                        }
                    } else {
                        tTVideoEngine.setIntOption(((Number) entry.getKey()).intValue(), ((Integer) ((Pair) entry.getValue()).getFirst()).intValue());
                    }
                } else {
                    tTVideoEngine.setStringOption(((Number) entry.getKey()).intValue(), (String) ((Pair) entry.getValue()).getFirst());
                }
            }
        }
    }
}
