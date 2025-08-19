package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842310xvu extends AbstractC1842320xvv<Conversation> {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842310xvu(RelationFilterParams parameters) {
        super(parameters);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    public final List<Conversation> LIZ(List<? extends Conversation> list) {
        long jMax;
        int i;
        Intrinsics.checkNotNullParameter(list, "list");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Conversation conversation : list) {
            Message lastMessage = conversation.getLastMessage();
            if (lastMessage != null) {
                jMax = lastMessage.getCreatedAt();
            } else {
                jMax = 0;
            }
            if (conversation.isStickTop()) {
                jMax = Math.max(jMax, conversation.getUpdatedTime());
            }
            linkedHashMap.put(conversation, Long.valueOf(jMax));
            if (conversation.isStickTop()) {
                i = 50;
            } else {
                i = 0;
            }
            linkedHashMap2.put(conversation, Integer.valueOf(i));
        }
        return CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02Cp
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Integer num = linkedHashMap2.get(obj);
                Integer num2 = linkedHashMap2.get(obj2);
                if (Intrinsics.areEqual(num, num2)) {
                    return ComparisonsKt__ComparisonsKt.compareValues(linkedHashMap.get(obj2), linkedHashMap.get(obj));
                }
                return ComparisonsKt__ComparisonsKt.compareValues(num2, num);
            }
        });
    }
}
