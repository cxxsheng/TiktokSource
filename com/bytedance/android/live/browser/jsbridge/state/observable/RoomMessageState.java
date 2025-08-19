package com.bytedance.android.live.browser.jsbridge.state.observable;

import X.AbstractC1633080sUR;
import X.InterfaceC1428390nAI;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseObservableState;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class RoomMessageState extends BaseObservableState<JsonObject> {
    public final Gson e;
    public final DataCenter f;
    public final ConcurrentHashMap<MessageType, Pair<AbstractC1633080sUR<JsonObject>, Function0<Unit>>> g;

    @Override // X.AbstractC1428660nAj
    public final /* bridge */ /* synthetic */ Object LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1428660nAj
    public final InterfaceC1428390nAI LJ() {
        return IStateObservingService.ObservableState.RoomMessage.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState
    public final void LJIIIZ() {
        Collection<Pair<AbstractC1633080sUR<JsonObject>, Function0<Unit>>> collectionValues = this.g.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Function0) ((Pair) it.next()).getSecond()).invoke();
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState, com.bytedance.android.live.browser.jsbridge.IStateObservingService.IObservableState
    public final Observable<JsonElement> LIZ(String keyParam) {
        String str;
        Observable observable;
        Intrinsics.checkNotNullParameter(keyParam, "keyParam");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) keyParam, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() > 1 && (str = (String) listSplit$default.get(1)) != null) {
            for (MessageType messageType : MessageType.values()) {
                if (!Intrinsics.areEqual(messageType.getWsMethod(), str)) {
                    String wsMethod = messageType.getWsMethod();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Webcast");
                    sb.append(str);
                    if (!Intrinsics.areEqual(wsMethod, StringBuilderCache.release(sb))) {
                        String wsMethod2 = messageType.getWsMethod();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("WebcastOpen");
                        sb2.append(str);
                        if (!Intrinsics.areEqual(wsMethod2, StringBuilderCache.release(sb2))) {
                            String wsMethod3 = messageType.getWsMethod();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("WebcastContentOpen");
                            sb3.append(str);
                            if (!Intrinsics.areEqual(wsMethod3, StringBuilderCache.release(sb3))) {
                            }
                        }
                    }
                }
                Pair<AbstractC1633080sUR<JsonObject>, Function0<Unit>> pair = this.g.get(messageType);
                if (pair != null) {
                    Observable first = pair.getFirst();
                    observable = first;
                    if (first != null) {
                        observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(str, this, 7), 341));
                    }
                } else {
                    IMessageManager iMessageManager = (IMessageManager) this.f.get("data_message_manager", (String) null);
                    if (iMessageManager != null) {
                        final PublishSubject publishSubjectCreate = PublishSubject.create();
                        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
                        OnMessageListener onMessageListener = new OnMessageListener() { // from class: X.0myM
                            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                            public final void onMessage(IMessage iMessage) {
                                publishSubjectCreate.onNext(GsonProtectorUtils.toJsonTree(this.e, iMessage).getAsJsonObject());
                            }
                        };
                        iMessageManager.addMessageListener(messageType.getIntType(), onMessageListener);
                        this.g.put(messageType, new Pair<>(publishSubjectCreate, new ALambdaS555S0200000_30(iMessageManager, onMessageListener, 75)));
                        observable = publishSubjectCreate;
                        observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(str, this, 7), 341));
                    }
                }
                return super.LIZ(keyParam);
            }
            return super.LIZ(keyParam);
        }
        return super.LIZ(keyParam);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomMessageState(Gson jsGson, DataCenter mDataCenter) {
        super(true);
        Intrinsics.checkNotNullParameter(jsGson, "jsGson");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.e = jsGson;
        this.f = mDataCenter;
        this.g = new ConcurrentHashMap<>();
    }
}
