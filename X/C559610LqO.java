package X;

import android.text.TextUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.recallnotice.ImRecallNoticeDeleteMaxSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559610LqO {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Map<String, List<Message>> LIZIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZJ = new LinkedHashMap();

    public static List LIZ(String str) {
        Map<String, List<Message>> map = LIZIZ;
        List list = (List) ((LinkedHashMap) map).get(str);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            map.put(str, arrayList);
            return arrayList;
        }
        return list;
    }

    public static void LIZJ(Message message) {
        C559630LqQ.LIZ();
        if (message == null || MsgExtKt.LIZIZ(message)) {
            return;
        }
        String uuid = message.getUuid();
        if (TextUtils.isEmpty(uuid)) {
            C559630LqQ.LJFF("uuid should not be empty", false, false, false, 14);
            return;
        }
        Set<String> set = LIZ;
        if (set.contains(uuid)) {
            return;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (LIZ(conversationId).size() > ((Number) ImRecallNoticeDeleteMaxSize.LIZ.getValue()).intValue()) {
            return;
        }
        Intrinsics.checkNotNull(uuid);
        set.add(uuid);
        String conversationId2 = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        LIZ(conversationId2).add(message);
    }

    public static void LIZIZ(String conversationId) {
        Object next;
        long jLongValue;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C559630LqQ.LIZ();
        final List listLIZ = LIZ(conversationId);
        if (listLIZ.isEmpty()) {
            return;
        }
        LIZIZ.remove(conversationId);
        Iterator it = listLIZ.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                long createdAt = ((Message) next).getCreatedAt();
                do {
                    Object next2 = it.next();
                    long createdAt2 = ((Message) next2).getCreatedAt();
                    if (createdAt < createdAt2) {
                        next = next2;
                        createdAt = createdAt2;
                    }
                } while (it.hasNext());
            }
        }
        Message message = (Message) next;
        if (message != null) {
            String conversationId2 = message.getConversationId();
            if (TextUtils.isEmpty(conversationId2)) {
                C559630LqQ.LJFF("conversationId is not found", false, false, false, 14);
            } else {
                Map<String, Long> map = LIZJ;
                Long l = (Long) ((LinkedHashMap) map).get(conversationId2);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue < message.getCreatedAt()) {
                    map.put(conversationId2, Long.valueOf(message.getCreatedAt()));
                }
            }
        }
        CommonExtKt.LIZIZ(new IRequestListener<Boolean>() { // from class: X.0LqP
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Boolean bool) {
                C559630LqQ.LIZ();
                Iterator<T> it2 = listLIZ.iterator();
                while (it2.hasNext()) {
                    C559610LqO.LIZ.remove(((Message) it2.next()).getUuid());
                }
            }
        }, listLIZ);
    }
}
