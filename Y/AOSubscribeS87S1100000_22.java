package Y;

import X.C1606010rmm;
import X.InterfaceC19544011Rr;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class AOSubscribeS87S1100000_22 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS87S1100000_22 aOSubscribeS87S1100000_22, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.r((Context) aOSubscribeS87S1100000_22.l1, new InterfaceC19544011Rr() { // from class: X.0T8U
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    emitter.onNext(status);
                }
            }, aOSubscribeS87S1100000_22.s0);
        }
    }

    public static final void subscribe$1(AOSubscribeS87S1100000_22 aOSubscribeS87S1100000_22, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.r((Context) aOSubscribeS87S1100000_22.l1, new InterfaceC19544011Rr() { // from class: X.0T8V
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    emitter.onNext(status);
                }
            }, aOSubscribeS87S1100000_22.s0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0Zsf, com.bytedance.ies.xbridge.event.JsEventSubscriber, java.lang.Object] */
    public static final void subscribe$2(AOSubscribeS87S1100000_22 aOSubscribeS87S1100000_22, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aOSubscribeS87S1100000_22.l1;
        ?? r1 = new JsEventSubscriber() { // from class: X.0Zsf
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ObservableEmitter<C18485075s> observableEmitter = emitter;
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                observableEmitter.onNext(new C18485075s(eventName, map));
            }
        };
        objectRef.element = r1;
        String str = aOSubscribeS87S1100000_22.s0;
        Intrinsics.checkNotNull(r1);
        EventCenter.registerJsEventSubscriber(str, r1);
    }

    public static final void subscribe$4(AOSubscribeS87S1100000_22 aOSubscribeS87S1100000_22, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.r((Context) aOSubscribeS87S1100000_22.l1, new InterfaceC19544011Rr() { // from class: X.0T8W
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    emitter.onNext(status);
                }
            }, aOSubscribeS87S1100000_22.s0);
        }
    }

    public static final void subscribe$5(AOSubscribeS87S1100000_22 aOSubscribeS87S1100000_22, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null) {
            gameCPService.r((Context) aOSubscribeS87S1100000_22.l1, new InterfaceC19544011Rr() { // from class: X.0T8X
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    emitter.onNext(status);
                }
            }, aOSubscribeS87S1100000_22.s0);
        }
    }

    public static final void subscribe$3(AOSubscribeS87S1100000_22 aOSubscribeS87S1100000_22, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        String str = aOSubscribeS87S1100000_22.s0;
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_surface", (Surface) aOSubscribeS87S1100000_22.l1);
        iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(str, "command_update_live_cast_surface", bundle);
    }

    public AOSubscribeS87S1100000_22(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
