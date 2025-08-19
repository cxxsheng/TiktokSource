package Y;

import X.C1723450uqC;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AOSubscribeS31S1000000_8 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<UrlModel> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS31S1000000_8(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS31S1000000_8 aOSubscribeS31S1000000_8, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1723450uqC.LIZ().LJIIIIZZ(aOSubscribeS31S1000000_8.s0, new IRequestListener<Conversation>() { // from class: X.0Erq
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                ObservableEmitter<UrlModel> observableEmitter = emitter;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getConversationFailed, pre error is (");
                sb.append(iMError);
                sb.append(')');
                observableEmitter.onError(new Exception(StringBuilderCache.release(sb)));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                UrlModel urlModelLJJLL;
                Conversation conversation2 = conversation;
                if (conversation2 != null && (urlModelLJJLL = ConversationExtKt.LJJLL(conversation2)) != null) {
                    emitter.onNext(urlModelLJJLL);
                    emitter.onComplete();
                } else {
                    emitter.onError(new Exception("getPetAIAvatar no local"));
                }
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS31S1000000_8 aOSubscribeS31S1000000_8, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Boolean.valueOf(IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getShareService().LJJLIL(aOSubscribeS31S1000000_8.s0, true)));
        emitter.onComplete();
    }
}
