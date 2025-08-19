package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import X.C1674880tZr;
import X.InterfaceC1674860tZp;
import X.InterfaceC1674890tZs;
import X.InterfaceC1678060tez;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GameFeedVideoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GameFeedVideoView extends LynxUI<View> {
    public InterfaceC1674890tZs a;
    public boolean b;

    @LynxUIMethod
    public final void pause() {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.pause();
        }
    }

    @LynxUIMethod
    public final void play() {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.play();
        }
    }

    @LynxUIMethod
    public final void stop() {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.stop();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        InterfaceC1674890tZs interfaceC1674890tZs;
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        super.destroy();
        if (!this.b && (interfaceC1674890tZs = this.a) != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.release();
        }
        this.b = true;
    }

    @LynxUIMethod
    public final void playFeedVideoIfNeeded() {
        Boolean boolValueOf;
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playFeedVideoIfNeeded,");
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null) {
            boolValueOf = Boolean.valueOf(interfaceC1674890tZs.LIZJ());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        InterfaceC1674890tZs interfaceC1674890tZs2 = this.a;
        if (interfaceC1674890tZs2 != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs2.LIZ()) != null) {
            interfaceC1674860tZpLIZ.LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameFeedVideoView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "loop")
    public final void setLoop(boolean z) {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.setLoop(z);
        }
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.setMute(z);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        View view;
        InterfaceC1674890tZs interfaceC1674890tZsLIZ = HostProxy.getHostService().getHostPlayCardService().LIZ();
        this.a = interfaceC1674890tZsLIZ;
        if (context == null || interfaceC1674890tZsLIZ == null || (view = interfaceC1674890tZsLIZ.getView(context)) == null) {
            return new View(context);
        }
        return view;
    }

    @LynxProp(name = "objectfit")
    public final void setScaleType(String type) {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1674890tZs interfaceC1674890tZs = this.a;
        if (interfaceC1674890tZs != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.LIZ(type);
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        InterfaceC1674890tZs interfaceC1674890tZs;
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        InterfaceC1674860tZp interfaceC1674860tZpLIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1674890tZs interfaceC1674890tZs2 = this.a;
        if (interfaceC1674890tZs2 != null && (interfaceC1674860tZpLIZ2 = interfaceC1674890tZs2.LIZ()) != null) {
            interfaceC1674860tZpLIZ2.seek((float) params.getDouble("position", 0.0d));
        }
        if (params.hasKey("play") && params.getBoolean("play") && (interfaceC1674890tZs = this.a) != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs.LIZ()) != null) {
            interfaceC1674860tZpLIZ.play();
        }
    }

    @LynxProp(name = "video-data")
    public final void bindVideoData(ReadableMap params) {
        InterfaceC1674860tZp interfaceC1674860tZpLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getInt("videoDataType", 0) == 0) {
            String vid = params.getString("associatedFeedId", "");
            C1674880tZr c1674880tZr = InterfaceC1674890tZs.LIZ;
            Intrinsics.checkNotNull(vid);
            c1674880tZr.getClass();
            Intrinsics.checkNotNullParameter(vid, "vid");
            Pair<Boolean, Object> pair = C1674880tZr.LIZIZ.get(vid);
            if (pair == null) {
                LIZ("onError", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sourceId", vid), TuplesKt.to("err_code", -1801), TuplesKt.to("err_msg", "relate video fail!")));
                return;
            }
            InterfaceC1674890tZs interfaceC1674890tZs = this.a;
            if (interfaceC1674890tZs != null) {
                interfaceC1674890tZs.bind(pair.getSecond());
            }
            InterfaceC1674890tZs interfaceC1674890tZs2 = this.a;
            if (interfaceC1674890tZs2 != null) {
                interfaceC1674890tZs2.LIZIZ(pair.getFirst().booleanValue());
            }
        } else {
            String string = params.getString("videoModel");
            InterfaceC1674890tZs interfaceC1674890tZs3 = this.a;
            if (interfaceC1674890tZs3 != null) {
                interfaceC1674890tZs3.bind(string);
            }
        }
        InterfaceC1674890tZs interfaceC1674890tZs4 = this.a;
        if (interfaceC1674890tZs4 != null && (interfaceC1674860tZpLIZ = interfaceC1674890tZs4.LIZ()) != null) {
            interfaceC1674860tZpLIZ.LIZIZ(new InterfaceC1678060tez() { // from class: X.0tmm
                @Override // X.InterfaceC1678060tez
                public final void onItemSelected(int i) {
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayPrepare(String str) {
                    this.LIZ.LIZ("onReady", new LinkedHashMap());
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayPause(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onPause", MapsKt__MapsKt.mutableMapOf(pairArr));
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayStop(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onStop", MapsKt__MapsKt.mutableMapOf(pairArr));
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlaying(String str) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onPlay", MapsKt__MapsKt.mutableMapOf(pairArr));
                }

                @Override // X.InterfaceC1678060tez
                public final void onBuffering(String str, boolean z) {
                    this.LIZ.LIZ("onBufferingChange", new LinkedHashMap());
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayCompleted(String str, int i) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr = new Pair[1];
                    if (str == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("sourceId", str);
                    gameFeedVideoView.LIZ("onEnded", MapsKt__MapsKt.mutableMapOf(pairArr));
                }

                @Override // X.InterfaceC1678060tez
                public final void onPlayProgressChange(String str, long j, long j2) {
                    GameFeedVideoView gameFeedVideoView = this.LIZ;
                    Pair[] pairArr = new Pair[3];
                    if (str == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("sourceId", str);
                    pairArr[1] = TuplesKt.to("current", Long.valueOf(j));
                    pairArr[2] = TuplesKt.to("total", Long.valueOf(j2));
                    gameFeedVideoView.LIZ("onTimeUpdate", MapsKt__MapsKt.mutableMapOf(pairArr));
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
                if (entry.getKey().length() > 0) {
                    lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
                }
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
