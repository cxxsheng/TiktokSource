package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560950LsY {
    public static final C560910LsU LIZ;
    public static final C560980Lsb LIZIZ;
    public static final HashSet<AbstractC560930LsW> LIZJ;
    public static final C560940LsX LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LsX] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Lsb, java.lang.Object] */
    static {
        C560910LsU c560910LsU = new C560910LsU();
        LIZ = c560910LsU;
        AbstractC560930LsW abstractC560930LsW = new AbstractC560930LsW() { // from class: X.0Lsa
            @Override // X.AbstractC560930LsW
            public final HashSet<String> LIZIZ() {
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add("3-其他群聊");
                hashSet.add("3-我的粉丝群");
                hashSet.add("3-普通群聊");
                hashSet.add("3-我加入的粉丝群");
                hashSet.add("3-口令建群");
                hashSet.add("3-面对面建群");
                hashSet.add("3-无需处理");
                return hashSet;
            }

            @Override // X.AbstractC560930LsW
            public final HashSet<Conversation> LIZJ(List<? extends Conversation> conversations) {
                Intrinsics.checkNotNullParameter(conversations, "conversations");
                HashSet<Conversation> hashSet = new HashSet<>();
                for (Conversation conversation : conversations) {
                    if (!ConversationExtKt.LJIIIZ(conversation, LIZLLL(conversation))) {
                        LIZ(conversation, LIZLLL(conversation));
                        hashSet.add(conversation);
                    }
                }
                return hashSet;
            }

            public static String LIZLLL(Conversation conversation) {
                String str;
                Map<String, String> ext;
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
                    str = ext.get("a:s_group_create_type");
                } else {
                    str = null;
                }
                if (conversation.isSingleChat()) {
                    return "3-无需处理";
                }
                if (ConversationExtKt.LLD(conversation)) {
                    if (ConversationExtKt.LLILL(conversation)) {
                        return "3-我的粉丝群";
                    }
                    return "3-我加入的粉丝群";
                }
                if (ConversationExtKt.LLJILLL(conversation)) {
                    return "3-普通群聊";
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                    return "3-口令建群";
                }
                if (Intrinsics.areEqual(str, GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                    return "3-面对面建群";
                }
                return "3-其他群聊";
            }
        };
        ?? r2 = new AbstractC560930LsW() { // from class: X.0Lsb
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.AbstractC560930LsW
            public final HashSet<String> LIZIZ() {
                HashSet<String> hashSet = new HashSet<>();
                hashSet.add("6-高意向");
                hashSet.add("6-已留资");
                hashSet.add("6-无效消息");
                hashSet.add("6-其他");
                return hashSet;
            }

            @Override // X.AbstractC560930LsW
            public final HashSet<Conversation> LIZJ(List<? extends Conversation> conversations) {
                Intrinsics.checkNotNullParameter(conversations, "conversations");
                HashSet<Conversation> hashSet = new HashSet<>();
                for (Conversation conversation : conversations) {
                    String strLIZ = C563670Lww.LIZ(conversation);
                    if (!ConversationExtKt.LJIIIZ(conversation, strLIZ)) {
                        LIZ(conversation, strLIZ);
                        hashSet.add(conversation);
                    }
                }
                return hashSet;
            }
        };
        LIZIZ = r2;
        HashSet<AbstractC560930LsW> hashSet = new HashSet<>();
        if (C1754270vdu.LJI().isSupportImEnterpriseMode()) {
            hashSet.add(r2);
        }
        if (ABImGlobalPlaneExp.LIZ()) {
            hashSet.add(abstractC560930LsW);
            hashSet.add(c560910LsU);
        }
        LIZJ = hashSet;
        LIZLLL = new ConversationLabelCalculator2() { // from class: X.0LsX
            @Override // com.bytedance.im.core.label.ConversationLabelCalculator2
            public final boolean supportB2cEnterpriseMode() {
                return C1754270vdu.LJI().isSupportImEnterpriseMode();
            }

            @Override // com.bytedance.im.core.label.ConversationLabelCalculator2
            public final ArrayList<HashSet<String>> LIZIZ() {
                ArrayList<HashSet<String>> arrayList = new ArrayList<>();
                C560910LsU c560910LsU2 = C560950LsY.LIZ;
                Iterator<AbstractC560930LsW> it = C560950LsY.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    AbstractC560930LsW next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    arrayList.add(next.LIZIZ());
                }
                return arrayList;
            }

            @Override // com.bytedance.im.core.label.ConversationLabelCalculator2
            public final ArrayList LIZ(List list) {
                if (list.isEmpty()) {
                    return new ArrayList();
                }
                HashSet hashSet2 = new HashSet();
                Iterator<AbstractC560930LsW> it = C560950LsY.LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    AbstractC560930LsW next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    hashSet2.addAll(next.LIZJ(list));
                }
                return new ArrayList(hashSet2);
            }
        };
    }

    public static void LIZ(Conversation conversation) {
        if (conversation != null) {
            HashSet<AbstractC560930LsW> hashSet = LIZJ;
            C560980Lsb c560980Lsb = LIZIZ;
            if (hashSet.contains(c560980Lsb)) {
                IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkAndUpdateB2CLabel(cid=");
                sb.append(conversation.getConversationId());
                sb.append(", oldLabelSet=");
                sb.append(conversation.getLabelSet());
                sb.append(", oldLabelStr=");
                sb.append(conversation.getLabelListStr());
                sb.append(')');
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                HashSet<Conversation> hashSetLIZJ = c560980Lsb.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(conversation));
                ArrayList<Conversation> arrayList = new ArrayList<>();
                Iterator<Conversation> it = hashSetLIZJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                C1723450uqC.LIZ().LIZIZ("labelHistoryConv", arrayList);
            }
        }
    }

    public static void LIZIZ(Conversation conversation, IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        if (conversation == null) {
            return;
        }
        HashSet<AbstractC560930LsW> hashSet = LIZJ;
        C560910LsU c560910LsU = LIZ;
        if (!hashSet.contains(c560910LsU)) {
            return;
        }
        c560910LsU.getClass();
        String strLIZLLL = C560910LsU.LIZLLL(imUser);
        if (!conversation.getLabelSet().contains(strLIZLLL)) {
            c560910LsU.LIZ(conversation, strLIZLLL);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            ArrayList<Conversation> arrayList = new ArrayList<>();
            arrayList.add(conversation);
            c20433414qfLIZ.LIZIZ("updateRelationLabel", arrayList);
        }
    }
}
