package com.bytedance.android.live.lynx.ui;

import X.C1674900tZt;
import X.C1674910tZu;
import X.InterfaceC1674920tZv;
import X.InterfaceC1682930tmq;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.lynx.ui.GameFeedVideoView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GameFeedVideoView extends LynxUI<View> {
    public InterfaceC1674920tZv a;
    public boolean b;

    @LynxUIMethod
    public final void pause() {
        C1674910tZu c1674910tZuLIZ;
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LIZIZ();
        }
    }

    @LynxUIMethod
    public final void play() {
        C1674910tZu c1674910tZuLIZ;
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LIZJ();
        }
    }

    @LynxUIMethod
    public final void playFeedVideoIfNeeded() {
        C1674910tZu c1674910tZuLIZ;
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LIZ();
        }
    }

    @LynxUIMethod
    public final void stop() {
        C1674910tZu c1674910tZuLIZ;
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LJIIIZ();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        InterfaceC1674920tZv interfaceC1674920tZv;
        C1674910tZu c1674910tZuLIZ;
        super.destroy();
        if (!this.b && (interfaceC1674920tZv = this.a) != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LIZLLL();
        }
        this.b = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameFeedVideoView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        C1674910tZu c1674910tZuLIZ;
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LJFF(z);
        }
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        C1674910tZu c1674910tZuLIZ;
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LJI(z);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setScaleType(String type) {
        C1674910tZu c1674910tZuLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LJIIIIZZ(type);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        View viewLIZJ;
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        C1674900tZt c1674900tZtLLLLLLJ = null;
        if (iHostGameCP != null) {
            c1674900tZtLLLLLLJ = iHostGameCP.LLLLLLJ();
        }
        this.a = c1674900tZtLLLLLLJ;
        if (context == null || c1674900tZtLLLLLLJ == null || (viewLIZJ = c1674900tZtLLLLLLJ.LIZJ(context)) == null) {
            return new View(context);
        }
        return viewLIZJ;
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        InterfaceC1674920tZv interfaceC1674920tZv;
        C1674910tZu c1674910tZuLIZ;
        C1674910tZu c1674910tZuLIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1674920tZv interfaceC1674920tZv2 = this.a;
        if (interfaceC1674920tZv2 != null && (c1674910tZuLIZ2 = interfaceC1674920tZv2.LIZ()) != null) {
            c1674910tZuLIZ2.LJ((float) params.getDouble("position", 0.0d));
        }
        if (params.hasKey("play") && params.getBoolean("play") && (interfaceC1674920tZv = this.a) != null && (c1674910tZuLIZ = interfaceC1674920tZv.LIZ()) != null) {
            c1674910tZuLIZ.LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tmn] */
    @LynxProp(name = "video-data")
    public final void bindVideoData(ReadableMap params) {
        Boolean boolValueOf;
        C1674910tZu c1674910tZuLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1674920tZv interfaceC1674920tZv = this.a;
        if (interfaceC1674920tZv != null) {
            HashMap<String, Object> hashMap = params.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            boolValueOf = Boolean.valueOf(interfaceC1674920tZv.LIZIZ(hashMap));
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            Pair[] pairArr = new Pair[3];
            String string = params.getString("associatedFeedId");
            if (string == null) {
                string = "";
            }
            pairArr[0] = TuplesKt.to("sourceId", string);
            pairArr[1] = TuplesKt.to("err_code", -1801);
            pairArr[2] = TuplesKt.to("err_msg", "relate video fail!");
            LIZ("onError", MapsKt__MapsKt.mutableMapOf(pairArr));
            return;
        }
        InterfaceC1674920tZv interfaceC1674920tZv2 = this.a;
        if (interfaceC1674920tZv2 != null && (c1674910tZuLIZ = interfaceC1674920tZv2.LIZ()) != 0) {
            c1674910tZuLIZ.LJII(new InterfaceC1682930tmq() { // from class: X.0tmn
                @Override // X.InterfaceC1682930tmq
                public final /* synthetic */ void LIZ() {
                }

                @Override // X.InterfaceC1682930tmq
                public final void LJIJJ() {
                    this.LIZ.LIZ("onReady", new LinkedHashMap());
                }

                @Override // X.InterfaceC1682930tmq
                public final void onBuffering() {
                    this.LIZ.LIZ("onBufferingChange", new LinkedHashMap());
                }

                @Override // X.InterfaceC1682930tmq
                public final void onPlayCompleted(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr2 = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr2[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onEnded", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }

                @Override // X.InterfaceC1682930tmq
                public final void onPlayPause(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr2 = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr2[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onPause", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }

                @Override // X.InterfaceC1682930tmq
                public final void onPlayStop(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr2 = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr2[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onStop", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }

                @Override // X.InterfaceC1682930tmq
                public final void onPlaying(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr2 = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr2[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onPlay", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }

                @Override // X.InterfaceC1682930tmq
                public final void onPlayProgressChange(String str, long j, long j2) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr2 = new Pair[3];
                    if (str == null) {
                        str = "";
                    }
                    pairArr2[0] = TuplesKt.to("sourceId", str);
                    pairArr2[1] = TuplesKt.to("current", Long.valueOf(j));
                    pairArr2[2] = TuplesKt.to("total", Long.valueOf(j2));
                    gameFeedVideoView.LIZ("onTimeUpdate", MapsKt__MapsKt.mutableMapOf(pairArr2));
                }
            });
        }
    }

    public final void LIZ(String str, Map<String, Object> map) {
        EventEmitter eventEmitter;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && key.length() != 0) {
                    lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
                }
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
