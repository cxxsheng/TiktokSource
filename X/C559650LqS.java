package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.search.base.SearchEventAction;
import com.ss.android.ugc.aweme.im.search.repository.SearchRepository;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559650LqS implements InterfaceC546610LPc<C559670LqU> {
    public final SearchRepository LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public C559670LqU LIZLLL;
    public C546620LPd<C559670LqU> LJ;

    public C559650LqS(SearchRepository searchRepository) {
        Intrinsics.checkNotNullParameter(searchRepository, "searchRepository");
        this.LIZ = searchRepository;
        this.LIZJ = "MessageSearchProvider";
        C546620LPd<C559670LqU> c546620LPd = new C546620LPd<>(5);
        c546620LPd.LJIIIZ = true;
        this.LJ = c546620LPd;
    }

    public final C546620LPd<C559670LqU> LIZIZ(String str, boolean z) {
        long j;
        List<Message> listLJFF;
        boolean z2;
        boolean z3;
        long j2;
        long j3;
        C559670LqU c559670LqU;
        String str2;
        C559670LqU c559670LqU2;
        String secUid;
        String strWrapMsgSearchContent;
        C559670LqU c559670LqU3;
        String str3;
        C559670LqU c559670LqU4;
        Integer numValueOf;
        int i;
        String strLJJZZI;
        UrlModel urlModelLJJLL;
        ConversationCoreInfo coreInfo;
        C546620LPd<C559670LqU> c546620LPd;
        int i2 = C1857460yKL.LJFF;
        if (z && (c546620LPd = this.LJ) != null && str != null && Intrinsics.areEqual(str, c546620LPd.LIZJ)) {
            j = c546620LPd.LJ;
        } else {
            j = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SearchRepository searchRepository = this.LIZ;
        String str4 = this.LIZIZ;
        searchRepository.getClass();
        if (str4 == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        } else {
            C0MPD c0mpdLIZ = C0MPB.LIZ();
            List<Integer> listLIZLLL = SearchUtils.LIZ.LIZLLL();
            c0mpdLIZ.getClass();
            listLJFF = C20433614qh.LJIIIIZZ().LJFF(i2, j, str4, str, listLIZLLL);
        }
        C546620LPd<C559670LqU> c546620LPd2 = new C546620LPd<>(5);
        c546620LPd2.LJIIJ = jCurrentTimeMillis;
        if (listLJFF.size() >= i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        c546620LPd2.LJIIIZ = z2;
        if (this.LIZLLL == null) {
            this.LIZLLL = new C559670LqU();
            z3 = true;
            if (1 != 0) {
                C559670LqU c559670LqU5 = this.LIZLLL;
                if (c559670LqU5 != null) {
                    c559670LqU5.LJ = this.LIZIZ;
                }
                long jLJ = C1754620veT.LJ(this.LIZIZ);
                if (jLJ > 0) {
                    C559670LqU c559670LqU6 = this.LIZLLL;
                    if (c559670LqU6 != null) {
                        c559670LqU6.LJIIJ = String.valueOf(jLJ);
                    }
                    C559670LqU c559670LqU7 = this.LIZLLL;
                    if (c559670LqU7 != null) {
                        c559670LqU7.LJIIIZ = IMEnum.ConversationType.SINGLE_CHAT;
                    }
                } else {
                    C559670LqU c559670LqU8 = this.LIZLLL;
                    if (c559670LqU8 != null) {
                        c559670LqU8.LJIIIZ = IMEnum.ConversationType.GROUP_CHAT;
                        Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(this.LIZIZ, false);
                        if (conversationLJIILL != null) {
                            coreInfo = conversationLJIILL.getCoreInfo();
                        } else {
                            coreInfo = null;
                        }
                        c559670LqU8.LJIILJJIL = coreInfo;
                    }
                }
            }
        } else {
            z3 = false;
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : listLJFF) {
            C559670LqU c559670LqU9 = new C559670LqU();
            String conversationId = message.getConversationId();
            if (C1709040uSx.LJIILL(message)) {
                c559670LqU9.LJII = true;
                Conversation conversationLJIILL2 = C1723450uqC.LIZ().LJIILL(conversationId, false);
                if (conversationLJIILL2 != null) {
                    strLJJZZI = ConversationExtKt.LJJZZI(conversationLJIILL2);
                } else {
                    strLJJZZI = null;
                }
                c559670LqU9.LJFF = strLJJZZI;
                if (conversationLJIILL2 != null) {
                    urlModelLJJLL = ConversationExtKt.LJJLL(conversationLJIILL2);
                } else {
                    urlModelLJJLL = null;
                }
                c559670LqU9.LJI = urlModelLJJLL;
            } else {
                c559670LqU9.LJII = false;
            }
            c559670LqU9.LJ = message.getConversationId();
            int conversationType = message.getConversationType();
            c559670LqU9.LJIIIZ = conversationType;
            if (conversationType == 0) {
                C559670LqU c559670LqU10 = this.LIZLLL;
                if (c559670LqU10 != null) {
                    i = c559670LqU10.LJIIIZ;
                } else {
                    i = 0;
                }
                c559670LqU9.LJIIIZ = i;
            }
            c559670LqU9.LJIILL = 1;
            c559670LqU9.LJIIJ = String.valueOf(message.getSender());
            c559670LqU9.LJIIJJI = message.getSecSender();
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
            if (C559710LqY.LIZ(message, baseContentLJLIL)) {
                String str5 = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IM FTS search conversationMsg content is invalid! content is ");
                sb.append(baseContentLJLIL);
                IMLog.e(str5, StringBuilderCache.release(sb));
            } else {
                if (baseContentLJLIL != null) {
                    strWrapMsgSearchContent = baseContentLJLIL.wrapMsgSearchContent(message, !message.isSelf(), false, null, message.getConversationType());
                } else {
                    strWrapMsgSearchContent = null;
                }
                c559670LqU9.LJIILLIIL = strWrapMsgSearchContent;
                c559670LqU9.LIZJ = message.getCreatedAt();
                c559670LqU9.LIZLLL = message.getOrderIndex();
                if (C1857460yKL.LIZIZ) {
                    int msgType = message.getMsgType();
                    if (baseContentLJLIL != null) {
                        numValueOf = Integer.valueOf(baseContentLJLIL.getType());
                    } else {
                        numValueOf = null;
                    }
                    c559670LqU9.LJIIZILJ = C560120LrD.LIZ(msgType, numValueOf);
                }
                if (z3 && (c559670LqU3 = this.LIZLLL) != null && c559670LqU3.LJIIIZ == IMEnum.ConversationType.SINGLE_CHAT && (((str3 = c559670LqU3.LJIIJJI) == null || str3.length() == 0) && !message.isSelf() && (c559670LqU4 = this.LIZLLL) != null)) {
                    c559670LqU4.LJIIJJI = message.getSecSender();
                }
                arrayList.add(c559670LqU9);
            }
        }
        List<? extends T> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        c546620LPd2.LJIIJJI = mutableList;
        C546620LPd<C559670LqU> c546620LPd3 = this.LJ;
        if (c546620LPd3 != null) {
            j2 = c546620LPd3.LJ;
        } else {
            j2 = -1;
        }
        c546620LPd2.LIZLLL = j2;
        C559670LqU c559670LqU11 = (C559670LqU) CollectionsKt___CollectionsKt.lastOrNull((List) mutableList);
        if (c559670LqU11 != null) {
            j3 = c559670LqU11.LIZJ;
        } else {
            j3 = 0;
        }
        c546620LPd2.LJ = j3;
        c546620LPd2.LIZJ = str;
        c546620LPd2.LIZIZ = this.LIZIZ;
        c546620LPd2.LJII = 0;
        c546620LPd2.LJIIIIZZ = mutableList.size();
        c546620LPd2.LJFF = z;
        SearchEventAction searchEventAction = SearchEventAction.CHANGE;
        Intrinsics.checkNotNullParameter(searchEventAction, "<set-?>");
        c546620LPd2.LJI = searchEventAction;
        if (z3 && (c559670LqU = this.LIZLLL) != null && c559670LqU.LJIIIZ == IMEnum.ConversationType.SINGLE_CHAT && (((str2 = c559670LqU.LJIIJJI) == null || str2.length() == 0) && (c559670LqU2 = this.LIZLLL) != null)) {
            String str6 = c559670LqU2.LJ;
            String str7 = c559670LqU2.LJIIJ;
            if (str6 != null && str7 != null && c559670LqU2 != null) {
                Member memberLJIJJLI = C1754620veT.LIZ(str6).LJIJJLI(str7);
                if (memberLJIJJLI != null) {
                    secUid = memberLJIJJLI.getSecUid();
                } else {
                    secUid = null;
                }
                c559670LqU2.LJIIJJI = secUid;
            }
        }
        C559670LqU c559670LqU12 = this.LIZLLL;
        if (c559670LqU12 != null) {
            c559670LqU12.LJIILL = mutableList.size();
        }
        return c546620LPd2;
    }

    @Override // X.InterfaceC546610LPc
    public final Object LIZ(String str, boolean z, Continuation<? super C546620LPd<C559670LqU>> continuation) {
        C546620LPd<C559670LqU> c546620LPdLIZIZ = LIZIZ(str, false);
        this.LJ = c546620LPdLIZIZ;
        return c546620LPdLIZIZ;
    }
}
