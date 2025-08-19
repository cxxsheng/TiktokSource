package X;

import X.C0CYC;
import X.C0FF8;
import X.C1859610yNo;
import X.C1860610yPQ;
import X.C1866710yZG;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.MessageCellInteractionTrack;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.IMModifyConLifeExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860620yPR {
    public static final Set<Long> LIZ = new LinkedHashSet();
    public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(FastMediaState.Type.ContinueChatLight.ordinal()), Integer.valueOf(FastMediaState.Type.FOLLOW_SAY_HELLO_INTERACTION.ordinal()), Integer.valueOf(FastMediaState.Type.SCENE_SAY_HELLO_INTERACTION.ordinal()), Integer.valueOf(FastMediaState.Type.OnlineSayHelloLight.ordinal()));

    public static long LIZ(String str, FastMediaState.Type type) {
        List<Integer> list = LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue = ((Number) obj).intValue();
            if (type == null || iIntValue != type.ordinal()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            long j = 0;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue2 = ((Number) it.next()).intValue();
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.getClass();
            if (!TextUtils.isEmpty(str)) {
                Keva keva = c1754050vdYLJ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key_normal_light_exit_time");
                sb.append(str);
                sb.append(iIntValue2);
                j = keva.getLong(StringBuilderCache.release(sb), 0L);
            }
            arrayList2.add(Long.valueOf(j));
        }
        Long l = (Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList2);
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public static void LIZIZ(final int i, final Conversation conversation, final String str) {
        final long conversationShortId;
        final String str2;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (conversation.isSingleChat()) {
            conversationShortId = ConversationExtKt.LJJ(conversation);
        } else {
            conversationShortId = conversation.getConversationShortId();
        }
        final String conversationId = conversation.getConversationId();
        Set<Long> set = LIZ;
        if (set.contains(Long.valueOf(conversationShortId))) {
            return;
        }
        if (conversation.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        set.add(Long.valueOf(conversationShortId));
        NoticeSessionUtilsKt.LIZJ("chatCellInteractionShow", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.action.LightInteractionCellManager$logCellShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String strValueOf;
                String str3;
                if (!conversation.isSingleChat()) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(conversationShortId);
                }
                int i2 = i;
                String str4 = conversationId;
                String str5 = str2;
                String str6 = str;
                new C0CYC(strValueOf, i2, str4, str5, str6);
                HashMap map = new HashMap();
                if (strValueOf != null && strValueOf.length() > 0) {
                    map.put("to_user_id", strValueOf);
                    if (MessageCellInteractionTrack.LIZ()) {
                        C0FF8 c0ff8 = new C0FF8();
                        c0ff8.LIZ.LJ = "CellInteractionShow";
                        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LIZ = strValueOf;
                        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                        if (iMUserLJJ != null) {
                            map.put("social_relation_sub_type", String.valueOf(iMUserLJJ.getSocialRelationSubType()));
                        }
                    }
                }
                map.put("cell_order", String.valueOf(i2));
                if (str4 == null) {
                    str3 = "";
                } else {
                    str3 = str4;
                }
                map.put("conversation_id", str3);
                String strLIZIZ = ImSceneSayHelloHelper.LIZIZ(str4);
                if (str6 != null) {
                    map.put("show_lite_interaction", str6);
                } else {
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        map.put("show_lite_interaction", strLIZIZ);
                    }
                    if (C1860610yPQ.LJ(str4)) {
                        String strLIZJ = C1860610yPQ.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        map.put("show_lite_interaction", strLIZJ);
                    }
                }
                C1859610yNo.LJFF(str4, map);
                if (str5 != null && str5.length() > 0) {
                    map.put("chat_type", str5);
                }
                C1866710yZG.LJFF("chatcell_lite_interaction_show", map);
                return Unit.INSTANCE;
            }
        }, IMModifyConLifeExperiment.LIZ());
    }
}
