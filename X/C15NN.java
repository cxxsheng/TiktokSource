package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.streak.constant.StreakDataSource;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.chain.DataSourcePriority;
import com.ss.android.ugc.aweme.im.streak.experiment.IMStreakAchieveUpdateMapping;
import com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NN implements C15N7 {
    public static C15N7 LIZJ;
    public static final C15NN LIZ = new C15NN();
    public static final CopyOnWriteArrayList<InterfaceC20430614qD> LIZIZ = new CopyOnWriteArrayList<>();
    public static final C20430214q9 LIZLLL = new InterfaceC1710080uUd() { // from class: X.14q9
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
            if (StreakFpsOpt.LIZIZ) {
                C15NN c15nn = C15NN.LIZ;
                if (i != 20 && i != 21 && i != 5) {
                    return;
                }
            }
            if (conversation == null) {
                return;
            }
            Iterator<InterfaceC20430614qD> it = C15NN.LIZIZ.iterator();
            while (it.hasNext()) {
                InterfaceC20430614qD next = it.next();
                C1748600vUl.LJFF(C1748600vUl.LIZ, "onUpdateConversation", conversation.getConversationId(), 4);
                String conversationId = conversation.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                next.LIZ(conversationId);
            }
        }
    };

    @Override // X.C15N7
    public final int getPriority() {
        return DataSourcePriority.EXT_DATA_SOURCE.getPriority();
    }

    @Override // X.C15N7
    public final void LIZIZ(C15N7 c15n7) {
        LIZJ = c15n7;
    }

    public static C15NK LIZLLL(Conversation conversation) {
        String str;
        Map<String, String> mapLIZ = C1747500vSz.LIZ(conversation);
        if (mapLIZ != null) {
            str = mapLIZ.get("a:pre_flame_parenting");
        } else {
            str = null;
        }
        return new C15NK((C14R5) GsonUtil.LJII(C14R5.class, str));
    }

    public static Map LIZJ(Conversation conversation) {
        Map<String, String> ext;
        String str;
        AnonymousClass0393 anonymousClass0393 = (AnonymousClass0393) IMStreakAchieveUpdateMapping.LIZIZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<String> listLIZJ = anonymousClass0393.LIZJ();
        if (listLIZJ != null) {
            for (Object obj : listLIZJ) {
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get(obj)) != null) {
                    linkedHashMap.put(obj, str);
                }
            }
        }
        return linkedHashMap;
    }

    public static C1747820vTV LJFF(Conversation conversation) {
        String str;
        String str2;
        Map<String, String> mapLIZ = C1747500vSz.LIZ(conversation);
        String str3 = null;
        if (mapLIZ != null) {
            str = mapLIZ.get("a:pet_elf_parenting");
        } else {
            str = null;
        }
        C1747810vTU c1747810vTU = (C1747810vTU) GsonUtil.LJII(C1747810vTU.class, str);
        Map<String, String> mapLIZ2 = C1747500vSz.LIZ(conversation);
        if (mapLIZ2 != null) {
            str2 = mapLIZ2.get("a:pet_elf_ids");
        } else {
            str2 = null;
        }
        Map<String, String> mapLIZ3 = C1747500vSz.LIZ(conversation);
        if (mapLIZ3 != null) {
            str3 = mapLIZ3.get("a:pet_elf_removed_id");
        }
        int iLIZIZ = C1747500vSz.LIZIZ(conversation);
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStreakPetBizData: curPetElfInfo==");
        sb.append(c1747810vTU);
        sb.append(", petElfIds==");
        sb.append(str2);
        sb.append(", petRemoveId==");
        sb.append(str3);
        sb.append(", widgetData==");
        sb.append(iLIZIZ);
        sb.append(' ');
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), conversation.getConversationId(), 4);
        return new C1747820vTV(c1747810vTU, str2, str3, Integer.valueOf(iLIZIZ));
    }

    public static C15N6 LJ(Conversation conversation) {
        String str;
        List<C15NO> listLIZLLL;
        C15NO c15no;
        long jLongValue;
        String strLIZ;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String strLIZ2;
        Long lLJII;
        long jLongValue2;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        Object next;
        long jLongValue3;
        long jLongValue4;
        boolean z = StreakFpsOpt.LIZJ;
        if (!z) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "getStreakBizData start", conversation.getConversationId(), 4);
        }
        long jLIZJ = C1737530vCu.LIZJ();
        Map<String, String> mapLIZ = C1747500vSz.LIZ(conversation);
        if (mapLIZ != null) {
            str = mapLIZ.get("a:consecutive_chat_data");
        } else {
            str = null;
        }
        C15NP c15np = (C15NP) GsonUtil.LJII(C15NP.class, str);
        if (c15np != null) {
            listLIZLLL = c15np.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        if (!z) {
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStreakBizData: sparkExtDataModels==");
            sb.append(listLIZLLL);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), conversation.getConversationId(), 4);
        }
        if (listLIZLLL != null) {
            Iterator<T> it = listLIZLLL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C15NO c15no2 = (C15NO) next;
                    Long lLJII2 = c15no2.LJII();
                    if (lLJII2 != null) {
                        jLongValue3 = lLJII2.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    if (jLongValue3 <= jLIZJ) {
                        Long lLIZIZ = c15no2.LIZIZ();
                        if (lLIZIZ != null) {
                            jLongValue4 = lLIZIZ.longValue();
                        } else {
                            jLongValue4 = 0;
                        }
                        if (jLongValue4 >= jLIZJ) {
                            break;
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c15no = (C15NO) next;
        } else {
            c15no = null;
        }
        if (!StreakFpsOpt.LIZJ) {
            C1748600vUl c1748600vUl2 = C1748600vUl.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getStreakBizData: sparkExtDataModel==");
            sb2.append(c15no);
            C1748600vUl.LJFF(c1748600vUl2, StringBuilderCache.release(sb2), conversation.getConversationId(), 4);
        }
        if (c15no == null) {
            StreakDataSource streakDataSource = StreakDataSource.SERVER_EXT_SOURCE;
            String level = StreakLevel.LEVEL_NO_LEVEL.getLevel();
            StreakState streakState = StreakState.LIGHT_DOWN;
            C1747820vTV c1747820vTVLJFF = LJFF(conversation);
            C0CVJ c0cvj = new C0CVJ(C1747500vSz.LIZJ(conversation), Integer.valueOf(C1747500vSz.LIZIZ(conversation)));
            C15NK c15nkLIZLLL = LIZLLL(conversation);
            Map mapLIZJ = LIZJ(conversation);
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            Pair[] pairArr = new Pair[6];
            Map<String, String> mapLIZ2 = C1747500vSz.LIZ(conversation);
            if (mapLIZ2 == null || (str8 = mapLIZ2.get("a:consecutive_chat_data")) == null) {
                str8 = "";
            }
            pairArr[0] = TuplesKt.to("a:consecutive_chat_data", str8);
            Map<String, String> mapLIZ3 = C1747500vSz.LIZ(conversation);
            if (mapLIZ3 == null || (str9 = mapLIZ3.get("a:consecutive_chat")) == null) {
                str9 = "";
            }
            pairArr[1] = TuplesKt.to("a:consecutive_chat", str9);
            Map<String, String> mapLIZ4 = C1747500vSz.LIZ(conversation);
            if (mapLIZ4 == null || (str10 = mapLIZ4.get("a:consecutive_level")) == null) {
                str10 = "";
            }
            pairArr[2] = TuplesKt.to("a:consecutive_level", str10);
            Map<String, String> mapLIZ5 = C1747500vSz.LIZ(conversation);
            if (mapLIZ5 == null || (str11 = mapLIZ5.get("a:pet_elf_parenting")) == null) {
                str11 = "";
            }
            pairArr[3] = TuplesKt.to("a:pet_elf_parenting", str11);
            Map<String, String> mapLIZ6 = C1747500vSz.LIZ(conversation);
            if (mapLIZ6 == null || (str12 = mapLIZ6.get("a:achieve_version")) == null) {
                str12 = "";
            }
            pairArr[4] = TuplesKt.to("a:achieve_version", str12);
            Map<String, String> mapLIZ7 = C1747500vSz.LIZ(conversation);
            if (mapLIZ7 == null || (str13 = mapLIZ7.get("a:pet_elf_ids")) == null) {
                str13 = "";
            }
            pairArr[5] = TuplesKt.to("a:pet_elf_ids", str13);
            return new C15N6(new C15NB(streakState, 0, level, 0, 0, null, "", conversationId, c1747820vTVLJFF, c0cvj, c15nkLIZLLL, mapLIZJ, MapsKt__MapsKt.mapOf(pairArr), null, "", 229416), 0L, 0L, streakDataSource, 16);
        }
        Iterator<C15NO> it2 = listLIZLLL.iterator();
        long jMax = 0;
        while (it2.hasNext()) {
            Long lLIZIZ2 = it2.next().LIZIZ();
            if (lLIZIZ2 != null) {
                jLongValue2 = lLIZIZ2.longValue();
            } else {
                jLongValue2 = 0;
            }
            jMax = Math.max(jMax, jLongValue2);
        }
        C15NO c15no3 = (C15NO) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL);
        if (c15no3 != null && (lLJII = c15no3.LJII()) != null) {
            jLongValue = lLJII.longValue();
        } else {
            jLongValue = 0;
        }
        StreakDataSource streakDataSource2 = StreakDataSource.SERVER_EXT_SOURCE;
        int iLIZ = c15no.LIZ();
        String strLIZJ = c15no.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = StreakLevel.LEVEL_NO_LEVEL.getLevel();
        }
        StreakState streakStateLIZIZ = C1750640vY3.LIZIZ(c15no.LJIIIIZZ());
        int iLJ = c15no.LJ();
        int iLJFF = c15no.LJFF();
        Integer numLIZLLL = c15no.LIZLLL();
        String strLJIIIZ = c15no.LJIIIZ();
        C1747820vTV c1747820vTVLJFF2 = LJFF(conversation);
        C0CVJ c0cvj2 = new C0CVJ(C1747500vSz.LIZJ(conversation), Integer.valueOf(C1747500vSz.LIZIZ(conversation)));
        C15NK c15nkLIZLLL2 = LIZLLL(conversation);
        Map mapLIZJ2 = LIZJ(conversation);
        String conversationId2 = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        Pair[] pairArr2 = new Pair[1];
        C0A6Z c0a6zLIZIZ = c15np.LIZIZ();
        if (c0a6zLIZIZ == null || (strLIZ = c0a6zLIZIZ.LIZ()) == null) {
            strLIZ = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr2[0] = TuplesKt.to("streak_relation_type", strLIZ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
        Pair[] pairArr3 = new Pair[6];
        Map<String, String> mapLIZ8 = C1747500vSz.LIZ(conversation);
        if (mapLIZ8 == null || (str2 = mapLIZ8.get("a:consecutive_chat_data")) == null) {
            str2 = "";
        }
        pairArr3[0] = TuplesKt.to("a:consecutive_chat_data", str2);
        Map<String, String> mapLIZ9 = C1747500vSz.LIZ(conversation);
        if (mapLIZ9 == null || (str3 = mapLIZ9.get("a:consecutive_chat")) == null) {
            str3 = "";
        }
        pairArr3[1] = TuplesKt.to("a:consecutive_chat", str3);
        Map<String, String> mapLIZ10 = C1747500vSz.LIZ(conversation);
        if (mapLIZ10 == null || (str4 = mapLIZ10.get("a:consecutive_level")) == null) {
            str4 = "";
        }
        pairArr3[2] = TuplesKt.to("a:consecutive_level", str4);
        Map<String, String> mapLIZ11 = C1747500vSz.LIZ(conversation);
        if (mapLIZ11 == null || (str5 = mapLIZ11.get("a:pet_elf_parenting")) == null) {
            str5 = "";
        }
        pairArr3[3] = TuplesKt.to("a:pet_elf_parenting", str5);
        Map<String, String> mapLIZ12 = C1747500vSz.LIZ(conversation);
        if (mapLIZ12 == null || (str6 = mapLIZ12.get("a:achieve_version")) == null) {
            str6 = "";
        }
        pairArr3[4] = TuplesKt.to("a:achieve_version", str6);
        Map<String, String> mapLIZ13 = C1747500vSz.LIZ(conversation);
        if (mapLIZ13 == null || (str7 = mapLIZ13.get("a:pet_elf_ids")) == null) {
            str7 = "";
        }
        pairArr3[5] = TuplesKt.to("a:pet_elf_ids", str7);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr3);
        List<String> listLJIIJ = c15no.LJIIJ();
        String strLJI = c15no.LJI();
        C0A6Z c0a6zLIZIZ2 = c15np.LIZIZ();
        if (c0a6zLIZIZ2 != null) {
            strLIZ2 = c0a6zLIZIZ2.LIZ();
        } else {
            strLIZ2 = null;
        }
        return new C15N6(new C15NB(streakStateLIZIZ, iLIZ, strLIZJ, iLJ, iLJFF, numLIZLLL, strLJIIIZ, conversationId2, c1747820vTVLJFF2, c0cvj2, c15nkLIZLLL2, mapLIZJ2, mapMapOf, listLJIIJ, strLJI, mapMutableMapOf, strLIZ2, c15np.LJ()), jLongValue, jMax, streakDataSource2, 16);
    }

    @Override // X.C15N7
    public final Object LIZ(Conversation conversation, C15N6 c15n6, Continuation<? super C15N6> continuation) {
        C15N7 c15n7 = LIZJ;
        if (c15n7 != null) {
            return c15n7.LIZ(conversation, LJ(conversation), continuation);
        }
        return LJ(conversation);
    }
}
