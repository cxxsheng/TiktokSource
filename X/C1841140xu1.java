package X;

import android.util.Range;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841140xu1 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static AbstractC559790Lqg LIZ(String type, C1841200xu7 c1841200xu7) {
        Intrinsics.checkNotNullParameter(type, "type");
        final List<? extends Object> list = null;
        switch (type.hashCode()) {
            case -2071103109:
                if (type.equals("filter_mango_group")) {
                    return C559880Lqp.LIZIZ;
                }
                return null;
            case -1988365473:
                if (type.equals("filter_one_group")) {
                    return new AbstractC559790Lqg() { // from class: X.0xun
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!(item instanceof IMConversation) || ((IMConversation) item).getConversationMemberCount() != 1) {
                                return true;
                            }
                            IMLog.i("Share panel RecentContactFilter filter  onlyone group ");
                            return false;
                        }
                    };
                }
                return null;
            case -1834714874:
                if (type.equals("filter_block")) {
                    return C1841670xus.LIZIZ;
                }
                return null;
            case -1829917960:
                if (type.equals("filter_group")) {
                    return C1841640xup.LIZIZ;
                }
                return null;
            case -1755833273:
                if (type.equals("filter_my_non_public_group")) {
                    if (c1841200xu7 != null) {
                        list = c1841200xu7.LJFF;
                    }
                    return new AbstractC559790Lqg(list) { // from class: X.0Lqj
                        public List<? extends Object> LIZIZ;
                        public final Set<String> LIZJ = new LinkedHashSet();

                        {
                            this.LIZIZ = list;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            ConversationCoreInfo coreInfo;
                            Map<String, String> ext;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!(item instanceof IMConversation)) {
                                return false;
                            }
                            String str = null;
                            if (C1748690vUu.LIZIZ(this.LIZIZ)) {
                                List<? extends Object> list2 = this.LIZIZ;
                                if (list2 != null) {
                                    for (Object obj : list2) {
                                        if (obj instanceof String) {
                                            this.LIZJ.add(obj);
                                        }
                                        if (obj instanceof Long) {
                                            this.LIZJ.add(String.valueOf(((Number) obj).longValue()));
                                        }
                                    }
                                }
                                this.LIZIZ = null;
                            }
                            IMConversation iMConversation = (IMConversation) item;
                            if (iMConversation != null && (coreInfo = iMConversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
                                str = ext.get("a:s_group_category");
                            }
                            if (!ProfileManager.VERSION.equals(str) || iMConversation == null || iMConversation.getCoreInfo() == null || iMConversation.getCoreInfo().getOwner() == -1 || iMConversation.getCoreInfo().getOwner() != C568800MCl.LIZLLL() || C1838840xqJ.LIZIZ.LIZJ().LIZ(iMConversation) || this.LIZJ.contains(iMConversation.getConversationId())) {
                                return false;
                            }
                            return true;
                        }
                    };
                }
                return null;
            case -1639263122:
                if (type.equals("filter_WhiteUid")) {
                    return new C0M3W();
                }
                return null;
            case -1070308819:
                if (type.equals("filter_all_ai")) {
                    return new AbstractC559790Lqg() { // from class: X.0Lqn
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            if ((item instanceof IMUser) && !new C560040Lr5().LIZ(item)) {
                                return false;
                            }
                            return true;
                        }
                    };
                }
                return null;
            case -1010236270:
                if (type.equals("filter_common")) {
                    return C580010MiC.LIZIZ;
                }
                return null;
            case -921705147:
                if (type.equals("filter_friend")) {
                    return new AbstractC559790Lqg() { // from class: X.0xuq
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!(item instanceof IMUser) || ((IMUser) item).getFollowStatus() != 2) {
                                return true;
                            }
                            return false;
                        }
                    };
                }
                return null;
            case -889968717:
                if (type.equals("filter_self")) {
                    return C1841560xuh.LIZIZ;
                }
                return null;
            case -746727594:
                if (type.equals("filter_no_show_delete")) {
                    return new AbstractC559790Lqg() { // from class: X.0xuR
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Conversation conversationLJII;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (item instanceof IMUser) {
                                conversationLJII = C1723450uqC.LIZ().LJII(C1754620veT.LIZJ(((IMUser) item).getUid()));
                            } else {
                                if (!(item instanceof IMConversation)) {
                                    return true;
                                }
                                conversationLJII = C1723450uqC.LIZ().LJII(((IMConversation) item).getConversationId());
                            }
                            if (conversationLJII != null) {
                                if (conversationLJII.isDisplayed() && !conversationLJII.isDeleted()) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                    };
                }
                return null;
            case -590295027:
                if (type.equals("filter_reduce")) {
                    return new AbstractC559790Lqg() { // from class: X.0Lqh
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!(item instanceof IMUser)) {
                                return true;
                            }
                            return !CollectionsKt___CollectionsKt.contains(C1849720y7r.LIZIZ(true), ((IMUser) item).getUid());
                        }
                    };
                }
                return null;
            case -573081384:
                if (type.equals("filter_BlackUid")) {
                    return new C559810Lqi();
                }
                return null;
            case -557687057:
                if (type.equals("filter_single")) {
                    return C1841630xuo.LIZIZ;
                }
                return null;
            case -515860224:
                if (type.equals("filter_doubao_flow")) {
                    return C1841690xuu.LIZIZ;
                }
                return null;
            case -335039215:
                if (type.equals("filter_group_member_count")) {
                    return new AbstractC559790Lqg() { // from class: X.0xuL
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Object obj;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!(item instanceof IMConversation) || (obj = this.LIZ) == null) {
                                return true;
                            }
                            if (!(obj instanceof Range)) {
                                obj = null;
                            }
                            Range range = (Range) obj;
                            if (range == null || range.contains((Range) Integer.valueOf(((IMConversation) item).getConversationMemberCount()))) {
                                return true;
                            }
                            return false;
                        }
                    };
                }
                return null;
            case -160255661:
                if (type.equals("filter_user_removed")) {
                    return C1841740xuz.LIZIZ;
                }
                return null;
            case -38815711:
                if (type.equals("filter_group_type")) {
                    return new AbstractC559790Lqg() { // from class: X.0Lqk
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            String strLJJJI;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if ((item instanceof IMConversation) && this.LIZ != null) {
                                IMConversation iMConversation = (IMConversation) item;
                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                                Object obj = this.LIZ;
                                if (obj instanceof EnterRelationParams.GroupTypeFilter) {
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter");
                                    if (((EnterRelationParams.GroupTypeFilter) obj).isCurrentTypeSupport(String.valueOf(iMConversation.getGroupType()))) {
                                        Object obj2 = this.LIZ;
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter");
                                        EnterRelationParams.GroupTypeFilter groupTypeFilter = (EnterRelationParams.GroupTypeFilter) obj2;
                                        if (conversationLJII != null) {
                                            strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
                                        } else {
                                            strLJJJI = null;
                                        }
                                        if (groupTypeFilter.isSupportGroupCategory(strLJJJI)) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return true;
                            }
                            return true;
                        }
                    };
                }
                return null;
            case 56026105:
                if (type.equals("filter_not_support_red_packet")) {
                    return C577190Mde.LIZIZ;
                }
                return null;
            case 182546205:
                if (type.equals("filter_share_panel_group")) {
                    return new AbstractC559790Lqg() { // from class: X.0xuN
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            long createdAt;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!(item instanceof IMConversation)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("filter: scene=recent_share_group, [conId=");
                                sb.append(C1841960xvL.LIZIZ(item));
                                sb.append("]: not IMConversation");
                                C1841550xug.LIZ(StringBuilderCache.release(sb));
                                return false;
                            }
                            Conversation conversationLIZ = C1841960xvL.LIZ(item);
                            if (conversationLIZ == null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("filter: scene=recent_share_group, [conId=");
                                sb2.append(((IMConversation) item).getConversationId());
                                sb2.append("]: conversation is null");
                                C1841550xug.LIZ(StringBuilderCache.release(sb2));
                                return false;
                            }
                            IMKevaConfig.Companion.getClass();
                            Set<String> sharePanelRemovedConvIdList = C1750190vXK.LIZ().getSharePanelRemovedConvIdList();
                            if (sharePanelRemovedConvIdList != null && sharePanelRemovedConvIdList.contains(((IMConversation) item).getConversationId())) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("filter: scene=recent_share_group, [conId=");
                                sb3.append(((IMConversation) item).getConversationId());
                                sb3.append("]: is removed");
                                C1841550xug.LIZ(StringBuilderCache.release(sb3));
                                return false;
                            }
                            if (!ConversationExtKt.LL(conversationLIZ) && !ConversationExtKt.LLJJ(conversationLIZ)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("filter: scene=recent_share_group, [conId=");
                                sb4.append(((IMConversation) item).getConversationId());
                                sb4.append("]: not a social group");
                                C1841550xug.LIZ(StringBuilderCache.release(sb4));
                                return false;
                            }
                            if (C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLIZ)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("filter: scene=recent_share_group, [conId=");
                                sb5.append(((IMConversation) item).getConversationId());
                                sb5.append("]: not valid");
                                C1841550xug.LIZ(StringBuilderCache.release(sb5));
                                return false;
                            }
                            if (C1711230uWU.LIZLLL(conversationLIZ.getMember())) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("filter: scene=recent_share_group, [conId=");
                                sb6.append(((IMConversation) item).getConversationId());
                                sb6.append("]: is silent");
                                C1841550xug.LIZ(StringBuilderCache.release(sb6));
                                return false;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Message lastMessage = conversationLIZ.getLastMessage();
                            if (lastMessage != null) {
                                createdAt = lastMessage.getCreatedAt();
                            } else {
                                createdAt = 0;
                            }
                            if (jCurrentTimeMillis - createdAt > 1209600000) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("filter: scene=recent_share_group, [conId=");
                                sb7.append(((IMConversation) item).getConversationId());
                                sb7.append("]: no message in 14 days");
                                C1841550xug.LIZ(StringBuilderCache.release(sb7));
                                return false;
                            }
                            return true;
                        }
                    };
                }
                return null;
            case 354620601:
                if (type.equals("filter_IntimateGroup")) {
                    return new AbstractC559790Lqg() { // from class: X.0xuM
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            Conversation conversationLIZ;
                            long createdAt;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if ((item instanceof IMConversation) && (conversationLIZ = C1841960xvL.LIZ(item)) != null && ConversationExtKt.LL(conversationLIZ) && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLIZ)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Message lastMessage = conversationLIZ.getLastMessage();
                                if (lastMessage != null) {
                                    createdAt = lastMessage.getCreatedAt();
                                } else {
                                    createdAt = 0;
                                }
                                if (jCurrentTimeMillis - createdAt <= 1209600000) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    };
                }
                return null;
            case 742129365:
                if (type.equals("filter_no_friend")) {
                    return C1841660xur.LIZIZ;
                }
                return null;
            case 1590141061:
                if (type.equals("filter_in_recommand")) {
                    return new AbstractC559790Lqg() { // from class: X.0xvN
                        @Override // X.AbstractC559790Lqg
                        public final boolean LJ(IMContact item) {
                            List<C1842020xvR> listLIZJ;
                            boolean zAreEqual;
                            Intrinsics.checkNotNullParameter(item, "item");
                            C1849480y7T c1849480y7TLJ = C1754270vdu.LJIIIIZZ().LJ();
                            Message lastMessage = null;
                            if (c1849480y7TLJ != null && (listLIZJ = c1849480y7TLJ.LIZJ()) != null) {
                                Iterator<T> it = listLIZJ.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    C1842020xvR c1842020xvR = (C1842020xvR) next;
                                    if (item instanceof IMUser) {
                                        zAreEqual = Intrinsics.areEqual(c1842020xvR.LIZIZ(), item.getSecUid());
                                    } else if (item instanceof IMConversation) {
                                        zAreEqual = Intrinsics.areEqual(c1842020xvR.LIZ(), ((IMConversation) item).getConversationId());
                                    } else {
                                        continue;
                                    }
                                    if (zAreEqual) {
                                        if (next != null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                            long jLJI = C1754270vdu.LJIIIIZZ().LJI();
                            if (jLJI <= 0) {
                                return false;
                            }
                            Conversation conversationLIZ = C1841960xvL.LIZ(item);
                            if (conversationLIZ != null) {
                                lastMessage = conversationLIZ.getLastMessage();
                            }
                            if (C1750780vYH.LIZ(lastMessage) <= jLJI) {
                                return false;
                            }
                            return true;
                        }
                    };
                }
                return null;
            default:
                return null;
        }
    }
}
