package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataSourcePriority;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataUpdateSource;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855500yHB implements InterfaceC785870UlS {
    public static volatile boolean LIZJ;
    public static Disposable LIZLLL;
    public static final C1855500yHB LIZ = new C1855500yHB();
    public static final CopyOnWriteArrayList<InterfaceC1855470yH8> LIZIZ = new CopyOnWriteArrayList<>();
    public static final C1855520yHD LJ = new InterfaceC1710080uUd() { // from class: X.0yHD
        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ int getSortSeq() {
            return 0;
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onAddMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onCreateConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLoadMember2(String str, List list) {
            IConversationObserver.CC.$default$onLoadMember2(this, str, list);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onPreloadMember(Map map) {
            IConversationObserver.CC.$default$onPreloadMember(this, map);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onRemoveMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
            IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
            IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
            IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onUpdateConversation(Conversation conversation, int i) {
            if (conversation != null && conversation.getConversationId() != null && ConversationExtKt.LJJL(conversation) != null) {
                C1855500yHB c1855500yHB = C1855500yHB.LIZ;
                C1855500yHB.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(conversation), DataUpdateSource.EXT);
            }
        }
    };

    @Override // X.InterfaceC785870UlS
    public final boolean Q0() {
        return LIZJ;
    }

    @Override // X.InterfaceC785870UlS
    public final int getPriority() {
        return DataSourcePriority.LOCAL_DATA_SOURCE.getPriority();
    }

    @Override // X.InterfaceC785870UlS
    public final void LJJIIJZLJL() {
        if (C1855610yHM.LJIIL) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setIncentiveChatGroupOnFlagList(C1855610yHM.LIZJ);
        }
        Disposable disposable = LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        LIZLLL = Single.create(C1855550yHG.LIZ).doOnDispose(new Action() { // from class: X.0yHN
            @Override // io.reactivex.functions.Action
            public final void run() {
                C1855560yHH.LIZ("LocalCircleGroupDataDataSource dispose");
            }
        }).subscribe((Consumer) new Consumer() { // from class: X.0yHC
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C1855530yHE c1855530yHE = (C1855530yHE) obj;
                C1855500yHB c1855500yHB = C1855500yHB.LIZ;
                C1855500yHB.LIZJ = false;
                C1855500yHB.LIZIZ(c1855530yHE.LIZ, DataUpdateSource.DB);
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setIncentiveChatLocalCircleGroupTimestamp(C1737530vCu.LIZIZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocalCircleGroupDataDataSource finish fetch data from db, cost: ");
                sb.append(c1855530yHE.LIZIZ);
                sb.append(", queryCount: ");
                sb.append(c1855530yHE.LIZJ);
                sb.append(", pageSize: ");
                sb.append(c1855530yHE.LIZLLL);
                sb.append(", totalCount: ");
                sb.append(c1855530yHE.LJ);
                C1855560yHH.LIZ(StringBuilderCache.release(sb));
                C1847460y4D.LIZ(c1855530yHE.LIZJ, c1855530yHE.LIZLLL, c1855530yHE.LJ, c1855530yHE.LIZIZ, "scan_db");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // X.InterfaceC785870UlS
    public final boolean LIZ(boolean z) {
        boolean z2;
        if (!C1855610yHM.LIZIZ) {
            return false;
        }
        if (!z) {
            IMKevaConfig.Companion.getClass();
            if (C1750190vXK.LIZ().getIncentiveChatLocalCircleGroupTimestamp() > 0) {
                if (C1750190vXK.LIZ().getIncentiveChatLocalCircleGroupTimestamp() <= C1737530vCu.LIZIZ() - (C1855610yHM.LJ * 3600000)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocalCircleGroupDataDataSource checkFrequency: ");
                sb.append(z2);
                C1855560yHH.LIZ(StringBuilderCache.release(sb));
                if (!z2) {
                    if (!C1855610yHM.LJIIL) {
                        return false;
                    }
                    List<String> incentiveChatGroupOnFlagList = C1750190vXK.LIZ().getIncentiveChatGroupOnFlagList();
                    ?? EmptyList = incentiveChatGroupOnFlagList;
                    if (incentiveChatGroupOnFlagList == null) {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> list = C1855610yHM.LIZJ;
                    ?? EmptyList2 = list;
                    if (list == null) {
                        EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (EmptyList.size() == EmptyList2.size() && EmptyList.containsAll(EmptyList2) && EmptyList2.containsAll(EmptyList)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void LIZIZ(List list, DataUpdateSource dataUpdateSource) {
        String conversationId;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Conversation conversation = (Conversation) it.next();
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            if (C1748690vUu.LIZ(conversationId)) {
                Intrinsics.checkNotNull(conversation);
                map.put(conversation.getConversationId(), ConversationExtKt.LLIIIL(conversation));
            }
        }
        if (!map.isEmpty()) {
            Iterator<InterfaceC1855470yH8> it2 = LIZIZ.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(map, dataUpdateSource);
            }
        }
    }
}
