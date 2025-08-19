package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.EmptyException;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705510uNG extends AbstractC1705450uNA<C1705440uN9> {
    public static final /* synthetic */ int d = 0;
    public ListLogicApi a;
    public final C1708860uSf b = new C1708860uSf();
    public final C1708870uSg c = C1708870uSg.LIZ;

    public final boolean bl1(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.c.getClass();
        return C1708870uSg.LJ(sessionInfo);
    }

    public final Observable<C1705440uN9> Zk1(Message message) {
        List<AbstractC1707310uQA> list;
        Intrinsics.checkNotNullParameter(message, "message");
        this.c.getClass();
        C1705440uN9 c1705440uN9LIZ = C1708870uSg.LIZ(message);
        if (c1705440uN9LIZ != null && (list = c1705440uN9LIZ.LIZ) != null && !list.isEmpty()) {
            Observable<C1705440uN9> observableJust = Observable.just(c1705440uN9LIZ);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        Observable<C1705440uN9> observableError = Observable.error(new EmptyException("not find emoji"));
        Intrinsics.checkNotNull(observableError);
        return observableError;
    }

    public final boolean al1(Message message, SessionInfo sessionInfo) {
        List<Message> adapterList;
        Message message2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        ListLogicApi listLogicApi = this.a;
        String uniqueId = null;
        if (listLogicApi != null) {
            adapterList = listLogicApi.getAdapterList();
        } else {
            adapterList = null;
        }
        if (adapterList != null && (message2 = (Message) CollectionsKt___CollectionsKt.getOrNull(adapterList, 0)) != null) {
            uniqueId = message2.getUniqueId();
        }
        if (!Intrinsics.areEqual(uniqueId, message.getUniqueId())) {
            return false;
        }
        this.c.getClass();
        return C1708870uSg.LIZLLL(message, sessionInfo);
    }

    @Override // X.AbstractC1705450uNA
    public final Map<String, String> Yk1(AbstractC1707310uQA info, SessionInfo sessionInfo, Message message) {
        String str;
        String displayName;
        String str2;
        String strValueOf;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = info instanceof C1707320uQB;
        if (z) {
            str = "system_emoji";
        } else if (info instanceof C1707330uQC) {
            str = "lite_emoji";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        linkedHashMap.put("emoji_type", str);
        if (z) {
            displayName = ((C1707320uQB) info).LIZJ.LJ;
        } else if (info instanceof C1707330uQC) {
            displayName = ((C1707330uQC) info).LIZJ.getDisplayName();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (displayName != null) {
            linkedHashMap.put("emoji_name", displayName);
        }
        linkedHashMap.put("emoji_source", "system_provided");
        linkedHashMap.put("reply_message_type", "lite_emoji");
        linkedHashMap.put("conversation_id", sessionInfo.getConversationId());
        boolean z2 = sessionInfo instanceof SingleSessionInfo;
        if (z2 && (strValueOf = String.valueOf(message.getSender())) != null) {
            linkedHashMap.put("to_user_id", strValueOf);
        }
        linkedHashMap.put("emoji_rank", String.valueOf(info.LIZIZ));
        if (z2) {
            str2 = "private";
        } else if (sessionInfo instanceof GroupSessionInfo) {
            str2 = "group";
        } else {
            str2 = "";
        }
        linkedHashMap.put("chat_type", str2);
        return linkedHashMap;
    }
}
