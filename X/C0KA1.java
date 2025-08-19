package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KA1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KA1 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ() {
        Map<String, ChatRelation> mapLJIJ = C1855070yGU.LIZIZ.LJI().LJIJ(ActivityType.Both, 0);
        ArrayList arrayList = new ArrayList();
        if (mapLJIJ.isEmpty()) {
            return null;
        }
        for (ChatRelation chatRelation : mapLJIJ.values()) {
            if (chatRelation.getConversationId() != null) {
                arrayList.add(chatRelation);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryIncentiveRelations- hasIncentiveRelation size=");
        sb.append(arrayList.size());
        IMLog.LIZIZ("IncentiveChatShareUtil", StringBuilderCache.release(sb));
        return arrayList;
    }

    public static Observable LIZIZ(final int i, final List incentiveRelations) {
        Intrinsics.checkNotNullParameter(incentiveRelations, "incentiveRelations");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0Lqm
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<Pair<IMContact, ChatRelation>>> emitter) {
                Object next;
                Object next2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<ChatRelation> list = incentiveRelations;
                ArrayList arrayList = new ArrayList();
                for (T t2 : list) {
                    if (((ChatRelation) t2).isGroupChat()) {
                        arrayList.add(t2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ChatRelation chatRelation = (ChatRelation) it.next();
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(chatRelation.getConversationId());
                    if (conversationLJII != null && conversationLJII.isGroupChat() && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
                        arrayList2.add(new Pair(ConversationExtKt.LLLF(conversationLJII), chatRelation));
                    }
                }
                if (!arrayList2.isEmpty()) {
                    IMChatShareHelper.LIZ.getClass();
                    List<C1842020xvR> listLJJI = C1754050vdY.LJ().LJJI();
                    if (listLJJI == null) {
                        listLJJI = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listLJJI.isEmpty()) {
                        for (C1842020xvR c1842020xvR : listLJJI) {
                            Iterator it2 = arrayList2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (Intrinsics.areEqual(((IMConversation) ((Pair) next2).getFirst()).getConversationId(), c1842020xvR.LIZ())) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            Pair pair = (Pair) next2;
                            if (pair != null) {
                                linkedHashMap.put(((IMConversation) pair.getFirst()).getConversationId(), pair);
                                if (linkedHashMap.size() >= i) {
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Pair pair2 = (Pair) it3.next();
                            linkedHashMap.put(((IMConversation) pair2.getFirst()).getConversationId(), pair2);
                            if (linkedHashMap.size() >= i) {
                                break;
                            }
                        }
                    }
                }
                if (linkedHashMap.size() < i) {
                    List<ChatRelation> list2 = incentiveRelations;
                    ArrayList arrayList3 = new ArrayList();
                    for (T t3 : list2) {
                        if (!((ChatRelation) t3).isGroupChat()) {
                            arrayList3.add(t3);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        ChatRelation chatRelation2 = (ChatRelation) it4.next();
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(chatRelation2.getConversationId());
                        if (conversationLJII2 != null && conversationLJII2.isSingleChat() && conversationLJII2.isSingleChat()) {
                            long jLJ = C1754620veT.LJ(conversationLJII2.getConversationId());
                            String strLJIJ = ConversationExtKt.LJIJ(conversationLJII2);
                            C0FF8 c0ff8 = new C0FF8();
                            String strValueOf = String.valueOf(jLJ);
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LIZ = strValueOf;
                            userRequestParam.LIZIZ = strLJIJ;
                            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                            UserRequestParam userRequestParam2 = c0ff8.LIZ;
                            userRequestParam2.LJ = "feedFastShare";
                            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam2, null);
                            if (iMUserLJIILJJIL != null && !Intrinsics.areEqual(iMUserLJIILJJIL.getSecUid(), C568800MCl.LIZJ()) && iMUserLJIILJJIL.getFollowStatus() == 2) {
                                String uid = iMUserLJIILJJIL.getUid();
                                if (uid == null) {
                                    uid = "";
                                }
                                if (!C1849720y7r.LIZIZ(true).contains(uid)) {
                                    arrayList4.add(new Pair(iMUserLJIILJJIL, chatRelation2));
                                }
                            }
                        }
                    }
                    if (linkedHashMap.size() < i && (true ^ arrayList4.isEmpty())) {
                        Set setLIZIZ = TopKFriendsManager.LIZIZ();
                        if (setLIZIZ == null) {
                            setLIZIZ = SetsKt__SetsKt.emptySet();
                        }
                        for (Object obj : setLIZIZ) {
                            Iterator it5 = arrayList4.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next = it5.next();
                                    if (Intrinsics.areEqual(((IMContact) ((Pair) next).getFirst()).getSecUid(), obj)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            Pair pair3 = (Pair) next;
                            if (pair3 != null && ((ChatRelation) pair3.getSecond()).getConversationId() != null) {
                                String conversationId = ((ChatRelation) pair3.getSecond()).getConversationId();
                                Intrinsics.checkNotNull(conversationId);
                                linkedHashMap.put(conversationId, pair3);
                                if (linkedHashMap.size() >= i) {
                                    break;
                                }
                            }
                        }
                    }
                    if (linkedHashMap.size() < i) {
                        for (Pair pair4 : CollectionsKt___CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList2)) {
                            if (((ChatRelation) pair4.getSecond()).getConversationId() != null) {
                                String conversationId2 = ((ChatRelation) pair4.getSecond()).getConversationId();
                                Intrinsics.checkNotNull(conversationId2);
                                linkedHashMap.put(conversationId2, pair4);
                                if (linkedHashMap.size() >= i) {
                                    break;
                                }
                            }
                        }
                    }
                }
                IMLog.LIZIZ("IncentiveChatShareUtil", "queryIncentiveShareData data.size=" + linkedHashMap.size() + ",cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                Collection collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                emitter.onNext(CollectionsKt___CollectionsKt.toMutableList(collectionValues));
                emitter.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
