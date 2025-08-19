package Y;

import X.C1754050vdY;
import X.C1754620veT;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceHandleResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.AutoGreetingEmojiBarLogic;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AOSubscribeS777S0100000_34 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<ResourceHandleResponse> observableEmitter) {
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
        }
    }

    public AOSubscribeS777S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS777S0100000_34 aOSubscribeS777S0100000_34, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        GreetEmojiList greetEmojiListFetchFromMessage = ((AutoGreetingEmojiBarLogic) aOSubscribeS777S0100000_34.l0).fetchFromMessage();
        if (greetEmojiListFetchFromMessage != null) {
            emitter.onNext(greetEmojiListFetchFromMessage);
        } else {
            emitter.onError(new Exception("empty"));
        }
    }

    public static final void subscribe$0(AOSubscribeS777S0100000_34 aOSubscribeS777S0100000_34, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(EmojiApiUtil.LIZIZ.handleResources(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(((Resources) aOSubscribeS777S0100000_34.l0).getId())).toString(), 1, CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(((Resources) aOSubscribeS777S0100000_34.l0).getStickerType())).toString()).get());
        it.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS777S0100000_34 aOSubscribeS777S0100000_34, ObservableEmitter observableEmitter) {
        Conversation conversation = (Conversation) aOSubscribeS777S0100000_34.l0;
        if (conversation.isSingleChat()) {
            String string = Long.toString(C1754620veT.LJ(conversation.getConversationId()));
            if (C1754050vdY.LJ().LJJLIIIJILLIZJL(string)) {
                Keva keva = C1754050vdY.LJ().LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append("_");
                sb.append("enterprise_user_notice");
                keva.storeBoolean(StringBuilderCache.release(sb), false);
            }
            if (IMKevaConfig.get().hasVirtualAccountNoticeShown(string) && conversation.isDisplayed()) {
                IMKevaConfig.get().setVirtualAccountNoticeShown(string, false);
            }
        }
        observableEmitter.onComplete();
    }
}
