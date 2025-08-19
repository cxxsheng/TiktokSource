package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1711820uXR implements InterfaceC1727300uwP {
    public final String LIZ;
    public final SessionInfo LIZIZ;
    public final List<String> LIZJ;

    @Override // X.InterfaceC1727300uwP
    public List<String> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1727300uwP
    public List<InterfaceC1727360uwV> LIZ() {
        final String str = this.LIZ;
        final SessionInfo sessionInfo = this.LIZIZ;
        final String str2 = this.LIZ;
        final SessionInfo sessionInfo2 = this.LIZIZ;
        final String str3 = this.LIZ;
        final String str4 = this.LIZ;
        final String str5 = this.LIZ;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1727340uwT[]{new AbstractC1727340uwT(str, sessionInfo) { // from class: X.0uXS
            public final String LIZ;
            public final SessionInfo LIZIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(str, "cid");
                this.LIZ = str;
                this.LIZIZ = sessionInfo;
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
            @Override // X.AbstractC1727340uwT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LIZJ(X.C1727330uwS r10, java.util.Map<java.lang.String, java.lang.String> r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "engine"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    r0 = 1
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    java.lang.String r1 = "conversation_id"
                    java.lang.String r0 = r9.LIZ
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 0
                    r2[r0] = r1
                    java.util.Map r4 = kotlin.collections.MapsKt.mutableMapOf(r2)
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r9.LIZIZ
                    java.lang.String r3 = "private"
                    java.lang.String r8 = "group"
                    java.lang.String r5 = "consult"
                    java.lang.String r6 = "ai_private"
                    java.lang.String r7 = "thread"
                    java.lang.String r2 = "chat_type"
                    if (r0 == 0) goto L4e
                    java.util.Map r1 = r0.getLogExtras()
                    if (r1 == 0) goto L4c
                    java.lang.String r0 = "is_fake_session"
                    java.lang.Object r1 = r1.get(r0)
                L38:
                    java.lang.String r0 = "1"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L4e
                    com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r9.LIZIZ
                    boolean r0 = r1.isThreadChat()
                    if (r0 == 0) goto L64
                    r4.put(r2, r7)
                L4b:
                    return r4
                L4c:
                    r1 = 0
                    goto L38
                L4e:
                    java.lang.String r1 = r9.LIZ
                    X.14qf r0 = X.C1723450uqC.LIZ()
                    com.bytedance.im.core.model.Conversation r1 = r0.LJII(r1)
                    if (r1 == 0) goto L4b
                    boolean r0 = r1.isThreadChat()
                    if (r0 == 0) goto L83
                    r4.put(r2, r7)
                    return r4
                L64:
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJJ(r1)
                    if (r0 == 0) goto L6e
                    r4.put(r2, r6)
                    return r4
                L6e:
                    boolean r0 = r1.isConsultChat()
                    if (r0 == 0) goto L78
                    r4.put(r2, r5)
                    return r4
                L78:
                    boolean r0 = r1.isSingleChat()
                    if (r0 != 0) goto L7f
                    r3 = r8
                L7f:
                    r4.put(r2, r3)
                    return r4
                L83:
                    boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJIL(r1)
                    if (r0 == 0) goto L8d
                    r4.put(r2, r6)
                    return r4
                L8d:
                    boolean r0 = r1.isConsultChat()
                    if (r0 == 0) goto L97
                    r4.put(r2, r5)
                    return r4
                L97:
                    boolean r0 = r1.isSingleChat()
                    if (r0 != 0) goto L9e
                    r3 = r8
                L9e:
                    r4.put(r2, r3)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1711830uXS.LIZJ(X.0uwS, java.util.Map):java.util.Map");
            }
        }, new AbstractC1727340uwT(str2, sessionInfo2) { // from class: X.0uXK
            public final String LIZ;
            public final SessionInfo LIZIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(str2, "cid");
                this.LIZ = str2;
                this.LIZIZ = sessionInfo2;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                SessionInfo sessionInfo3 = this.LIZIZ;
                if (sessionInfo3 != null) {
                    if (!sessionInfo3.isSingleChat()) {
                        return MapsKt__MapsKt.emptyMap();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String singleChatFromUserId = sessionInfo3.getSingleChatFromUserId();
                    if (singleChatFromUserId == null) {
                        linkedHashMap.put("to_user_id", "0");
                        return linkedHashMap;
                    }
                    linkedHashMap.put("to_user_id", singleChatFromUserId);
                    return linkedHashMap;
                }
                String str6 = this.LIZ;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str6);
                if (conversationLJII != null && !conversationLJII.isSingleChat()) {
                    return MapsKt__MapsKt.emptyMap();
                }
                long jLJ = C1754620veT.LJ(str6);
                if (jLJ == -1) {
                    linkedHashMap2.put("to_user_id", "0");
                    return linkedHashMap2;
                }
                linkedHashMap2.put("to_user_id", String.valueOf(jLJ));
                return linkedHashMap2;
            }
        }, new AbstractC1727340uwT(str3) { // from class: X.0uXT
            public final String LIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(str3, "cid");
                this.LIZ = str3;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
                if (conversationLJII == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (!conversationLJII.isGroupChat()) {
                    return MapsKt__MapsKt.emptyMap();
                }
                int memberCount = conversationLJII.getMemberCount();
                HashMap mapLIZ = C1711950uXe.LIZ(this.LIZ, null);
                mapLIZ.put("group_user_cnt", String.valueOf(memberCount));
                C20224513y4.LIZJ(mapLIZ, "group_category", "0");
                return mapLIZ;
            }
        }, new AbstractC1727340uwT(str4) { // from class: X.0uXO
            public final String LIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(str4, "cid");
                this.LIZ = str4;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
                if (conversationLJII == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (!conversationLJII.isThreadChat()) {
                    return MapsKt__MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("client_thread_id", conversationLJII.getConversationId());
                if (!conversationLJII.isTemp()) {
                    linkedHashMap.put("server_thread_id", String.valueOf(conversationLJII.getConversationShortId()));
                }
                linkedHashMap.put("parent_conversation_id", String.valueOf(conversationLJII.getRootConversationShortId()));
                linkedHashMap.put("group_user_cnt", String.valueOf(conversationLJII.getMemberCount()));
                String strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
                if (strLJJJI == null) {
                    strLJJJI = "0";
                }
                linkedHashMap.put("group_category", strLJJJI);
                return linkedHashMap;
            }
        }, new AbstractC1727340uwT(str5) { // from class: X.0uXP
            public final String LIZ;

            @Override // X.AbstractC1727340uwT
            public final boolean LIZIZ() {
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(str5, "cid");
                this.LIZ = str5;
            }

            @Override // X.AbstractC1727340uwT
            public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(engine, "engine");
                Intrinsics.checkNotNullParameter(params, "params");
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
                if (conversationLJII == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                if (!conversationLJII.isConsultChat()) {
                    return MapsKt__MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("group_user_cnt", String.valueOf(conversationLJII.getMemberCount()));
                return linkedHashMap;
            }
        }});
    }

    public final void LIZJ() {
        SessionInfo sessionInfo = this.LIZIZ;
        if (sessionInfo != null) {
            if (sessionInfo.isGroupChat()) {
                this.LIZJ.add("conversation_id");
                this.LIZJ.add("group_create_type_new");
                this.LIZJ.add("group_category");
                this.LIZJ.add("group_user_cnt");
                return;
            }
            if (!this.LIZIZ.isSingleChat() && !ConversationExtKt.LLJJJ(this.LIZIZ)) {
                return;
            }
            this.LIZJ.add("to_user_id");
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
        if (conversationLJII == null) {
            return;
        }
        if (conversationLJII.isGroupChat()) {
            this.LIZJ.add("conversation_id");
            this.LIZJ.add("group_create_type_new");
            this.LIZJ.add("group_category");
            this.LIZJ.add("group_user_cnt");
            return;
        }
        if (!conversationLJII.isSingleChat() && !ConversationExtKt.LLJJIJIL(conversationLJII)) {
            return;
        }
        this.LIZJ.add("to_user_id");
    }

    public C1711820uXR(String cid) {
        String conversationId;
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZJ = CollectionsKt__CollectionsKt.mutableListOf("conversation_id", "chat_type");
        SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(cid);
        this.LIZIZ = sessionInfoLJJIJ;
        if (sessionInfoLJJIJ == null) {
            this.LIZ = cid;
            LIZJ();
            return;
        }
        if (sessionInfoLJJIJ instanceof ShareMergeSession) {
            conversationId = ((ShareMergeSession) sessionInfoLJJIJ).getOriginConversationId();
        } else {
            conversationId = sessionInfoLJJIJ.getConversationId();
        }
        this.LIZ = conversationId;
        LIZJ();
    }

    public C1711820uXR(SessionInfo sessionInfo) {
        String conversationId;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZJ = CollectionsKt__CollectionsKt.mutableListOf("conversation_id", "chat_type");
        this.LIZIZ = sessionInfo;
        if (sessionInfo instanceof ShareMergeSession) {
            conversationId = ((ShareMergeSession) sessionInfo).getOriginConversationId();
        } else {
            conversationId = sessionInfo.getConversationId();
        }
        this.LIZ = conversationId;
        LIZJ();
    }
}
