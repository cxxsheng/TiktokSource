package com.bytedance.android.livesdk.crash;

import X.C04YF;
import X.C636870Ori;
import X.C927540a8T;
import X.InterfaceC1162204Zt;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveAnchorCrashObserver {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ = "anchor";
    public final CompositeDisposable LIZIZ = new CompositeDisposable();

    public final void LIZ(Room room) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(":anchor enter");
        ALogger.i("LiveCrashTagRecorder", StringBuilderCache.release(sb));
        C636870Ori.LIZLLL(hashCode());
        Map mapLIZIZ = C927540a8T.LIZIZ(room);
        mapLIZIZ.put("live_room_source", this.LIZ);
        C636870Ori.LIZJ(hashCode(), mapLIZIZ);
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtHn1 = middlewareRoomContextLIZ.Hn1()) != null && (observableOnValueChanged = interfaceC1162204ZtHn1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 391), 170))) != null) {
            this.LIZIZ.add(disposableSubscribe);
        }
    }

    public final void LIZIZ(String tag, String tagValue) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(tagValue, "tagValue");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(":anchor update");
        ALogger.i("LiveCrashTagRecorder", StringBuilderCache.release(sb));
        C636870Ori.LIZIZ(hashCode(), tag, tagValue);
    }
}
