package X;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17M4, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17M4 implements C17E5 {
    public final MessageHub LIZ;

    public C17M4(MessageHub real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    @Override // X.C17E5
    public final Observable LIZ(final Class type, final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.17M5
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<T> emitter) {
                final OnMessageListener onMessageListener;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (InterfaceC21248217yn.class.isAssignableFrom(type)) {
                    final Class<T> cls = type;
                    onMessageListener = new OnMessageListener() { // from class: X.04WV
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(IMessage iMessage) {
                            Emitter emitter2 = emitter;
                            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<*>");
                            Object objCallCastToWithoutTypeChecking = ModelUtilsKt.callCastToWithoutTypeChecking((FlexModel) iMessage, cls);
                            Intrinsics.checkNotNull(objCallCastToWithoutTypeChecking, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.service.link.RevMessageHubImpl.observe");
                            emitter2.onNext(objCallCastToWithoutTypeChecking);
                        }
                    };
                } else {
                    onMessageListener = new OnMessageListener() { // from class: X.04WU
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(IMessage iMessage) {
                            Emitter emitter2 = emitter;
                            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.service.link.RevMessageHubImpl.observe");
                            emitter2.onNext(iMessage);
                        }
                    };
                }
                final C17M4 c17m4 = this;
                final String str = key;
                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.17M6
                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        c17m4.LIZ.removeMessageListener(str, onMessageListener);
                    }
                });
                this.LIZ.addMessageListener(key, onMessageListener);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxCompatKt.LIZLLL(observableCreate);
    }
}
