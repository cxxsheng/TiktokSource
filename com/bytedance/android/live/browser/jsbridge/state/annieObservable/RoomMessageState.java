package com.bytedance.android.live.browser.jsbridge.state.annieObservable;

import X.AbstractC1428650nAi;
import X.AbstractC1633080sUR;
import X.C04YG;
import X.InterfaceC1702406ep;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.bl.LiveMessage;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageListener;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomMessageState extends AbstractC1428650nAi<JsonObject> {
    public final Gson c;
    public final DataCenter d;
    public final ConcurrentHashMap<MessageType, Pair<AbstractC1633080sUR<JsonObject>, Function0<Unit>>> e;

    @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final /* bridge */ /* synthetic */ Object LIZJ() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider, com.bytedance.android.annie.api.data.subscribe.IDataProvider
    public final String key() {
        return IStateObservingService.ObservableState.RoomMessage.LIZIZ.getKeyString();
    }

    @Override // X.InterfaceC1428420nAL
    public final void onRelease() {
        Collection<Pair<AbstractC1633080sUR<JsonObject>, Function0<Unit>>> collectionValues = this.e.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Function0) ((Pair) it.next()).getSecond()).invoke();
        }
    }

    @Override // X.AbstractC1428650nAi
    public final Observable<JsonObject> LJIIIIZZ(String path) {
        InterfaceC1702406ep<MessageStreamManager> interfaceC1702406epSm1;
        MessageStreamManager value;
        Observable observable;
        Intrinsics.checkNotNullParameter(path, "path");
        for (MessageType messageType : MessageType.values()) {
            if (!Intrinsics.areEqual(messageType.getWsMethod(), path)) {
                String wsMethod = messageType.getWsMethod();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Webcast");
                sb.append(path);
                if (!Intrinsics.areEqual(wsMethod, StringBuilderCache.release(sb))) {
                    String wsMethod2 = messageType.getWsMethod();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("WebcastOpen");
                    sb2.append(path);
                    if (!Intrinsics.areEqual(wsMethod2, StringBuilderCache.release(sb2))) {
                        String wsMethod3 = messageType.getWsMethod();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("WebcastContentOpen");
                        sb3.append(path);
                        if (!Intrinsics.areEqual(wsMethod3, StringBuilderCache.release(sb3))) {
                        }
                    }
                }
            }
            Pair<AbstractC1633080sUR<JsonObject>, Function0<Unit>> pair = this.e.get(messageType);
            if (pair != null) {
                Observable first = pair.getFirst();
                observable = first;
                if (first == null) {
                    return null;
                }
            } else {
                final PublishSubject publishSubjectCreate = PublishSubject.create();
                Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
                Class<? extends BaseLiveMessage> messageClass = LiveMessage.getMessageClass(messageType.getWsMethod());
                if (new SSettingKey<Boolean>() { // from class: X.0Om9
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && IStreamMessage.class.isAssignableFrom(messageClass)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("register stream listener for ");
                    sb4.append(messageType.getWsMethod());
                    ALogger.i("RoomMessageState", StringBuilderCache.release(sb4));
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.d, 0L, 2);
                    if (roomContextLIZLLL == null || (interfaceC1702406epSm1 = roomContextLIZLLL.Sm1()) == null || (value = interfaceC1702406epSm1.getValue()) == null) {
                        return null;
                    }
                    IStreamMessageListener iStreamMessageListener = new IStreamMessageListener() { // from class: X.0mzM
                        @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessageListener
                        public final void onConsumeMessage(IStreamMessage iStreamMessage) {
                            publishSubjectCreate.onNext(GsonProtectorUtils.toJsonTree(this.c, iStreamMessage).getAsJsonObject());
                        }
                    };
                    value.addMessageListener(messageType.getIntType(), iStreamMessageListener);
                    this.e.put(messageType, new Pair<>(publishSubjectCreate, new ALambdaS304S0300000_30(value, messageType, iStreamMessageListener, 9)));
                    observable = publishSubjectCreate;
                } else {
                    IMessageManager iMessageManager = (IMessageManager) this.d.get("data_message_manager", (String) null);
                    if (iMessageManager == null) {
                        return null;
                    }
                    OnMessageListener onMessageListener = new OnMessageListener() { // from class: X.0mzL
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(IMessage iMessage) {
                            publishSubjectCreate.onNext(GsonProtectorUtils.toJsonTree(this.c, iMessage).getAsJsonObject());
                        }
                    };
                    iMessageManager.addMessageListener(messageType.getIntType(), onMessageListener);
                    this.e.put(messageType, new Pair<>(publishSubjectCreate, new ALambdaS555S0200000_30(iMessageManager, onMessageListener, 74)));
                    observable = publishSubjectCreate;
                }
            }
            return observable.map(new AFunctionS463S0100000_30((Function1) AFLambdaS369S0000000_15.get$arr$(34), 23));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomMessageState(Gson jsGson, DataCenter mDataCenter) {
        super(true);
        Intrinsics.checkNotNullParameter(jsGson, "jsGson");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.c = jsGson;
        this.d = mDataCenter;
        this.e = new ConcurrentHashMap<>();
    }
}
