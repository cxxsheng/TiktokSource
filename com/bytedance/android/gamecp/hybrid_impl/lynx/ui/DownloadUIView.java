package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import X.AnonymousClass1201;
import X.C19546711Ss;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC19546311So;
import X.InterfaceC19546411Sp;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DownloadUIView extends LynxUI<View> implements InterfaceC19546311So {
    public boolean a;
    public AnonymousClass1201 b;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            anonymousClass1201.destroy();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadUIView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.a = map.containsKey("onDownloadStateChanged");
        }
    }

    @LynxProp(name = "download-button-config")
    public final void setDownloadButtonConfig(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            HashMap<String, Object> mapAsHashMap = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            anonymousClass1201.LIZIZ(mapAsHashMap);
        }
    }

    @LynxProp(name = "download-info")
    public final void setDownloadInfo(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            HashMap<String, Object> mapAsHashMap = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            anonymousClass1201.LJFF(mapAsHashMap);
        }
    }

    @LynxProp(name = "download-text")
    public final void setDownloadText(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            HashMap<String, Object> mapAsHashMap = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            anonymousClass1201.LIZLLL(mapAsHashMap);
        }
    }

    @LynxProp(name = "download-ui-style")
    public final void setDownloadUIStyle(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            HashMap<String, Object> mapAsHashMap = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            anonymousClass1201.LJ(mapAsHashMap);
        }
    }

    @LynxProp(name = "use-cache-data")
    public final void useCacheData(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            HashMap<String, Object> mapAsHashMap = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            anonymousClass1201.LIZ(mapAsHashMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        com.bytedance.android.gamecp.business.downloadview.DownloadUIView downloadUIViewG;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b == null) {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                downloadUIViewG = iGameCPService.g();
            } else {
                downloadUIViewG = null;
            }
            this.b = downloadUIViewG;
        }
        AnonymousClass1201 anonymousClass1201 = this.b;
        if (anonymousClass1201 != null) {
            anonymousClass1201.LJI(this);
            AnonymousClass1201 anonymousClass12012 = this.b;
            if (anonymousClass12012 != null) {
                LynxContext lynxContext = getLynxContext();
                Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
                View viewCreateView = anonymousClass12012.createView(context, lynxContext);
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return new View(context);
        }
        C1EWE.LIZIZ(6, "DownloadUIView", "IGameCPService createGameCPDownload failed");
        throw new RuntimeException("IGameCPService createGameCPDownload failed");
    }

    @Override // X.InterfaceC19546311So
    public void onEvent(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.a) {
            EventEmitter eventEmitter = getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "onDownloadStateChanged");
            Set<Map.Entry<String, Object>> setEntrySet = params.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                lynxDetailEvent.addDetail((String) entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public final void getCurrentDownloadState(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (callback == null) {
            AnonymousClass1201 anonymousClass1201 = this.b;
            if (anonymousClass1201 != null) {
                HashMap<String, Object> mapAsHashMap = params.asHashMap();
                Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
                anonymousClass1201.LJII(mapAsHashMap, null);
                return;
            }
            return;
        }
        AnonymousClass1201 anonymousClass12012 = this.b;
        if (anonymousClass12012 != null) {
            HashMap<String, Object> mapAsHashMap2 = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap2, "asHashMap(...)");
            anonymousClass12012.LJII(mapAsHashMap2, new C19546711Ss(callback));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.11St] */
    @LynxUIMethod
    public final void performDownloadAction(ReadableMap params, final Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (callback == null) {
            AnonymousClass1201 anonymousClass1201 = this.b;
            if (anonymousClass1201 != null) {
                HashMap<String, Object> mapAsHashMap = params.asHashMap();
                Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
                anonymousClass1201.LIZJ(mapAsHashMap, null);
                return;
            }
            return;
        }
        AnonymousClass1201 anonymousClass12012 = this.b;
        if (anonymousClass12012 != 0) {
            HashMap<String, Object> mapAsHashMap2 = params.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap2, "asHashMap(...)");
            anonymousClass12012.LIZJ(mapAsHashMap2, new InterfaceC19546411Sp() { // from class: X.11St
                @Override // X.InterfaceC19546411Sp
                public final void LIZ(int i, JavaOnlyMap params2) {
                    Intrinsics.checkNotNullParameter(params2, "params");
                    callback.invoke(Integer.valueOf(i), JavaOnlyMap.from(params2));
                }
            });
        }
    }
}
