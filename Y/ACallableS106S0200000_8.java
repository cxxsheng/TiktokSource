package Y;

import X.AbstractC381960ErX;
import X.C0FF8;
import X.C1723450uqC;
import X.C1724860usT;
import X.C1754270vdu;
import X.C1754620veT;
import X.C20433614qh;
import X.C375820Ehd;
import X.C375830Ehe;
import X.C376060Ei1;
import X.C376090Ei4;
import X.C568800MCl;
import X.InterfaceC379550Ene;
import X.InterfaceC379560Enf;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.preload.Preloader;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.GroupAtMemberListViewModel;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.model.LiveRoomAdminResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.test.TestMainActivity;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalQueryImpl;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes54.dex */
public class ACallableS106S0200000_8 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$7(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        return ((LocalQueryImpl) aCallableS106S0200000_8.l0).LJFF("getByStorage", (AbstractC381960ErX) aCallableS106S0200000_8.l1);
    }

    public static final Object call$1(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        return C1754270vdu.LIZLLL().LJJIIZ(((GroupAtMemberListViewModel) aCallableS106S0200000_8.l1).nl1(), (List) aCallableS106S0200000_8.l0);
    }

    public static final Object call$8(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        ((InterfaceC379550Ene) aCallableS106S0200000_8.l0).LIZ("ensure_load");
        return Boolean.valueOf(((InterfaceC379560Enf) aCallableS106S0200000_8.l1).isLoaded());
    }

    public static final Object call$0(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountPreloader ");
        sb.append(((Preloader) aCallableS106S0200000_8.l0).LIZIZ());
        sb.append(" is running");
        AccountLog.LIZJ("AccountPreloader", StringBuilderCache.release(sb));
        Preloader preloader = (Preloader) aCallableS106S0200000_8.l0;
        preloader.LJ(new ALambdaS481S0200000_8((CancellableContinuation) aCallableS106S0200000_8.l1, (CancellableContinuation<Object>) preloader, (Preloader<Object>) 48));
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        List list = (List) aCallableS106S0200000_8.l0;
        List list2 = (List) aCallableS106S0200000_8.l1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL((String) it.next(), false);
            if (conversationLJIILL != null) {
                list2.add(conversationLJIILL);
            }
        }
        return (List) aCallableS106S0200000_8.l1;
    }

    public static final Object call$2(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        C0FF8 c0ff8 = new C0FF8();
        List<ChatBot> chatBots = ((Conversation) aCallableS106S0200000_8.l0).getChatBots();
        Intrinsics.checkNotNullExpressionValue(chatBots, "getChatBots(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatBots, 10));
        Iterator<T> it = chatBots.iterator();
        while (it.hasNext()) {
            String secUid = ((ChatBot) it.next()).getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            arrayList.add(secUid);
        }
        c0ff8.LIZ.LIZLLL = arrayList;
        c0ff8.LIZ.LJ = "ConversationExt-getAllAIImUser";
        if (Intrinsics.areEqual((Boolean) aCallableS106S0200000_8.l1, Boolean.TRUE)) {
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        }
        return IMUserRepository.LJIJJ(c0ff8.LIZ);
    }

    public static final Object call$4(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        ArrayList arrayList = new ArrayList();
        List<C375830Ehe> data = ((LiveRoomAdminResponse) aCallableS106S0200000_8.l0).getData();
        if (data != null) {
            for (C375830Ehe c375830Ehe : data) {
                C375820Ehd c375820EhdLIZ = c375830Ehe.LIZ();
                Long lLIZ = null;
                if (c375820EhdLIZ != null && c375820EhdLIZ.LIZ() != null) {
                    C375820Ehd c375820EhdLIZ2 = c375830Ehe.LIZ();
                    if (c375820EhdLIZ2 != null) {
                        lLIZ = c375820EhdLIZ2.LIZ();
                    }
                    arrayList.add(String.valueOf(lLIZ));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (IMMember iMMember : (List) aCallableS106S0200000_8.l1) {
            if (arrayList.contains(String.valueOf(iMMember.getUid()))) {
                IMUser imUser = iMMember.getImUser();
                if (imUser != null) {
                    imUser.setType(18);
                }
                arrayList2.add(iMMember);
            }
        }
        return arrayList2;
    }

    public static final Object call$5(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        String secUid;
        ((SessionListUserActiveViewModel) aCallableS106S0200000_8.l0).h.clear();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Conversation conversation : (List) aCallableS106S0200000_8.l1) {
            if (conversation != null) {
                if (!conversation.isGroupChat()) {
                    long jLJ = C1754620veT.LJ(conversation.getConversationId());
                    if (jLJ > 0) {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                        c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(conversation.getConversationId());
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LJ = "SessionListUserActiveViewModel-updateSessionListInner";
                        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                        if (iMUserLJJIFFI == null) {
                            ((SessionListUserActiveViewModel) aCallableS106S0200000_8.l0).h.add(String.valueOf(jLJ));
                        } else if (iMUserLJJIFFI.getFollowStatus() == 2 && (secUid = iMUserLJJIFFI.getSecUid()) != null && secUid.length() != 0 && !C568800MCl.LJII(iMUserLJJIFFI.getUid())) {
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((SessionListUserActiveViewModel) aCallableS106S0200000_8.l0).k.getValue();
                            String conversationId = conversation.getConversationId();
                            String secUid2 = iMUserLJJIFFI.getSecUid();
                            if (secUid2 == null) {
                                secUid2 = "";
                            }
                            concurrentHashMap.put(conversationId, secUid2);
                            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                            UserActiveStatusManager.LIZ(linkedHashSet, iMUserLJJIFFI);
                        }
                    }
                } else {
                    String conversationId2 = conversation.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                    linkedHashSet.add(C1724860usT.LIZ(conversationId2));
                }
            }
        }
        return linkedHashSet;
    }

    public static final Object call$6(ACallableS106S0200000_8 aCallableS106S0200000_8) {
        String conversationId;
        String conversationId2;
        Conversation conversation = (Conversation) aCallableS106S0200000_8.l0;
        String str = "";
        if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        C376060Ei1 c376060Ei1LIZ = C376090Ei4.LIZ();
        Conversation conversation2 = (Conversation) aCallableS106S0200000_8.l0;
        if (conversation2 != null && (conversationId2 = conversation2.getConversationId()) != null) {
            str = conversationId2;
        }
        List<Message> list = c376060Ei1LIZ.LIZ(str).LIZ;
        CollectionsKt___CollectionsJvmKt.reverse(list);
        List<Message> listSubList = list.subList(0, new SecureRandom().nextInt(list.size()));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Message) it.next()).getUuid());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            C376090Ei4.LIZ().getClass();
            C20433614qh.LJIJJLI().LJJIJL(conversationId, str2);
        }
        ThreadExtensionKt.postOnUiThread(new ALambdaS533S0200000_8((TestMainActivity) aCallableS106S0200000_8.l1, (TestMainActivity) arrayList, (List<String>) 48));
        return Unit.INSTANCE;
    }

    public ACallableS106S0200000_8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
