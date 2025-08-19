package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0yHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855560yHH {
    public static final void LIZ(String str) {
        C530440KkR.LIZ("IncentiveChatCircleGroupManager", str);
    }

    public static final List<Conversation> LIZIZ(List<? extends Conversation> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Conversation conversation : list) {
            if (conversation != null && ConversationExtKt.LLIIIJ(conversation)) {
                arrayList.add(conversation);
            }
        }
        return arrayList;
    }

    public static final String LIZJ(Conversation conversation) {
        List listSorted;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        List<Long> memberIds = conversation.getMemberIds();
        if (memberIds != null && (listSorted = CollectionsKt___CollectionsKt.sorted(memberIds)) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listSorted, "", null, null, 0, null, null, 62, null)) != null) {
            return C0IF4.LJ(strJoinToString$default);
        }
        return null;
    }

    public static final String LJI(Collection<? extends Object> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        if (collection.size() > 50) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("size: ");
            sb.append(collection.size());
            sb.append(", size > ");
            sb.append(50);
            sb.append(" can not log all element");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("size: ");
        sb2.append(collection.size());
        sb2.append(' ');
        sb2.append(collection);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List<Conversation> LJ(boolean z, Set<String> set, String str, List<? extends Conversation> list) {
        String strLIZJ;
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
                String conversationId = ((Conversation) obj).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                if (C1855640yHP.LIZ(incentiveChatModelImpl.LJJIJIL(conversationId))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(LIZJ((Conversation) it.next()));
            }
            set.addAll(CollectionsKt___CollectionsKt.toSet(arrayList2));
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                Conversation conversation = (Conversation) obj2;
                IncentiveChatModelImpl incentiveChatModelImpl2 = C1855400yH1.LIZ;
                String conversationId2 = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                ChatRelation chatRelationLJJIJIL = incentiveChatModelImpl2.LJJIJIL(conversationId2);
                if ((chatRelationLJJIJIL == null || !C1855640yHP.LIZ(chatRelationLJJIJIL)) && (strLIZJ = LIZJ(conversation)) != null && strLIZJ.length() != 0) {
                    if (set.contains(strLIZJ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("filterDuplicateGroup, from: ");
                        sb.append(str);
                        sb.append(", conversationId: ");
                        sb.append(conversation.getConversationId());
                        sb.append(", md5: ");
                        sb.append(strLIZJ);
                        LIZ(StringBuilderCache.release(sb));
                    } else {
                        set.add(strLIZJ);
                    }
                }
                arrayList3.add(obj2);
            }
            return arrayList3;
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(int r20, java.lang.String r21, java.util.List r22, kotlin.jvm.functions.Function1 r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1855560yHH.LIZLLL(int, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0yHI] */
    public static final void LJFF(final int i, final int i2, final int i3, final long j, final long j2, final String str, final List list, final List convIdList, final Set set, final Function1 function1, final Ref.BooleanRef booleanRef, final Ref.IntRef intRef, final Ref.IntRef intRef2, final Ref.IntRef intRef3, final boolean z) {
        if (booleanRef.element && list.size() < i && intRef.element < C1855610yHM.LJIIJ) {
            intRef2.element++;
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            ?? r9 = new IRequestListener<QueryConversationResultBean>() { // from class: X.0yHI
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    intRef.element++;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("query db fail: ");
                    sb.append(iMError);
                    sb.append(", source: ");
                    sb.append(str);
                    sb.append(", retryCount: ");
                    sb.append(intRef.element);
                    sb.append(", nextIndex: ");
                    sb.append(j2);
                    C1855560yHH.LIZ(StringBuilderCache.release(sb));
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    List<Conversation> list2 = list;
                    int i4 = i;
                    Ref.IntRef intRef4 = intRef;
                    String str2 = str;
                    long j3 = j;
                    Ref.IntRef intRef5 = intRef2;
                    Ref.IntRef intRef6 = intRef3;
                    int i5 = i2;
                    List<String> list3 = convIdList;
                    boolean z2 = z;
                    C1855560yHH.LJFF(i4, i5, i3, j3, j2, str2, list2, list3, set, function1, booleanRef2, intRef4, intRef5, intRef6, z2);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(QueryConversationResultBean queryConversationResultBean) {
                    List<Conversation> listLJ;
                    QueryConversationResultBean queryConversationResultBean2 = queryConversationResultBean;
                    if (queryConversationResultBean2 != null) {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        int i4 = i3;
                        Function1<List<? extends Conversation>, Unit> function12 = function1;
                        boolean z2 = z;
                        Set<String> set2 = set;
                        List<Conversation> list2 = list;
                        Ref.IntRef intRef4 = intRef3;
                        int i5 = i;
                        Ref.IntRef intRef5 = intRef;
                        String str2 = str;
                        long j3 = j;
                        Ref.IntRef intRef6 = intRef2;
                        int i6 = i2;
                        List<String> list3 = convIdList;
                        booleanRef2.element = queryConversationResultBean2.LIZIZ;
                        List<Conversation> list4 = queryConversationResultBean2.LIZ;
                        if (list4 != null && (listLJ = C1855560yHH.LJ(z2, set2, "db", C1855560yHH.LIZIZ(list4))) != null) {
                            list2.addAll(listLJ);
                            intRef4.element += listLJ.size();
                        }
                        C1855560yHH.LJFF(i5, i6, i4, j3, queryConversationResultBean2.LIZJ, str2, list2, list3, set2, function12, booleanRef2, intRef5, intRef6, intRef4, z2);
                        return;
                    }
                    Ref.IntRef intRef7 = intRef;
                    long j4 = j2;
                    int i7 = i3;
                    Function1<List<? extends Conversation>, Unit> function13 = function1;
                    Ref.BooleanRef booleanRef3 = booleanRef;
                    List<Conversation> list5 = list;
                    int i8 = i;
                    String str3 = str;
                    long j5 = j;
                    Ref.IntRef intRef8 = intRef2;
                    Ref.IntRef intRef9 = intRef3;
                    int i9 = i2;
                    List<String> list6 = convIdList;
                    boolean z3 = z;
                    Set<String> set3 = set;
                    intRef7.element++;
                    C1855560yHH.LJFF(i8, i9, i7, j5, j4, str3, list5, list6, set3, function13, booleanRef3, intRef7, intRef8, intRef9, z3);
                }
            };
            c20433414qfLIZ.getClass();
            Intrinsics.checkNotNullParameter(convIdList, "convIdList");
            C20433614qh.LJ().t0(i3, j2, r9, convIdList);
            return;
        }
        function1.invoke(CollectionsKt___CollectionsKt.take(list, i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish fetch data from db, source: ");
        sb.append(str);
        sb.append(", cost: ");
        sb.append(System.currentTimeMillis() - j);
        sb.append(", queryCount: ");
        sb.append(intRef2.element);
        sb.append(", pageSize: ");
        sb.append(C1855610yHM.LJIIIZ);
        sb.append(", totalCount: ");
        sb.append(intRef3.element);
        sb.append(", hasMore: ");
        sb.append(booleanRef.element);
        sb.append(", retryCount: ");
        sb.append(intRef.element);
        LIZ(StringBuilderCache.release(sb));
        C1847460y4D.LIZ(intRef2.element, i2, intRef3.element, System.currentTimeMillis() - j, str);
    }
}
