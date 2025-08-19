package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713370uZw {
    public static final C1713370uZw LIZ = new C1713370uZw();

    public static Triple LIZIZ(SuggestMsg suggestMsg, Long l, RecommendQuickReply recommendQuickReply) {
        String string;
        String str;
        String string2 = null;
        if (suggestMsg != null) {
            if (l != null) {
                string2 = l.toString();
            }
            return new Triple(string2, "smart_assistant", suggestMsg.type);
        }
        if (recommendQuickReply != null) {
            Long l2 = recommendQuickReply.id;
            if (l2 != null) {
                string = l2.toString();
            } else {
                string = null;
            }
            Long l3 = recommendQuickReply.source;
            if (l3 != null) {
                string2 = l3.toString();
            }
            if (Intrinsics.areEqual(string2, "2")) {
                str = "keyword_reply";
            } else {
                str = "quick_reply";
            }
            return new Triple(string, str, "");
        }
        IMLog.LIZJ("Both suggestMsg and quickReply are null");
        return null;
    }

    @JvmStatic
    public static final void LJFF(Context context, final String conversationId, ComponentInfo componentInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(componentInfo, "componentInfo");
        final Integer num = componentInfo.component_msg_type;
        final String str = componentInfo.content;
        if (num != null && str != null && str.length() != 0) {
            new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0Mhl
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                    builderLIZ.LIZ.conversationId = conversationId;
                    builderLIZ.msgType(num.intValue());
                    builderLIZ.content(str);
                    C1736770vBg.LJIL(builderLIZ.build());
                }
            }).sendMsg();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgType=");
        sb.append(num);
        sb.append(", content=");
        sb.append(str);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(String str, Long l, SuggestMsg suggestMsg, RecommendQuickReply recommendQuickReply, String str2) {
        String string;
        String str3;
        Long l2;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
        pairArr[1] = TuplesKt.to("to_user_id", str);
        String string2 = null;
        if (suggestMsg != null) {
            str3 = "smart_assistant";
        } else {
            if (recommendQuickReply != null && (l2 = recommendQuickReply.source) != null) {
                string = l2.toString();
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "2")) {
                str3 = "keyword_reply";
            } else {
                str3 = "quick_reply";
            }
        }
        pairArr[2] = TuplesKt.to("suggest_source", str3);
        if (l != null) {
            string2 = l.toString();
        }
        pairArr[3] = TuplesKt.to("conv_short_id", string2);
        pairArr[4] = TuplesKt.to("show_type", str2);
        C1866710yZG.LJFF("chat_smart_assistant_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.util.Map<java.lang.String, java.lang.String> r17, com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg r18, java.lang.Long r19, com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            r12 = r22
            java.lang.String r0 = "ext"
            r2 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "method"
            r10 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r9 = "a:smart_assistant_type"
            java.lang.String r5 = "a:leads_scs_assistant_usage"
            java.lang.String r11 = ""
            r3 = 0
            r7 = r18
            if (r7 == 0) goto L85
            X.0MkZ r6 = new X.0MkZ
            if (r19 == 0) goto L82
            long r0 = r19.longValue()
        L24:
            X.0Mkf r13 = new X.0Mkf
            java.lang.String r14 = r7.type
            java.lang.Long r8 = r7.question_id
            if (r8 == 0) goto L7f
            long r15 = r8.longValue()
        L30:
            java.lang.Long r8 = r7.id
            if (r8 == 0) goto L7c
            long r17 = r8.longValue()
        L38:
            java.lang.Long r8 = r7.knowledge_base_id
            if (r8 == 0) goto L40
            long r3 = r8.longValue()
        L40:
            java.lang.String r8 = r7.version
            java.lang.String r7 = r7.content
            r22 = r7
            r19 = r3
            r21 = r8
            r13.<init>(r14, r15, r17, r19, r21, r22)
            r6.<init>(r10, r0, r13)
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIL(r6)
            r2.put(r5, r0)
            java.lang.String r0 = "3"
            r2.put(r9, r0)
        L5c:
            java.lang.String r1 = "a:leads_scs_scene"
            java.lang.String r0 = "scs_assistant"
            r2.put(r1, r0)
            java.lang.String r1 = "a:leads_scs_assistant_visitor"
            java.lang.String r0 = "1"
            r2.put(r1, r0)
            if (r12 != 0) goto L6d
            r12 = r11
        L6d:
            java.lang.String r0 = "a:leads_scs_assistant_commerce_uid"
            r2.put(r0, r12)
            if (r23 == 0) goto L76
            r11 = r23
        L76:
            java.lang.String r0 = "a:leads_scs_assistant_guest_uid"
            r2.put(r0, r11)
            return
        L7c:
            r17 = 0
            goto L38
        L7f:
            r15 = 0
            goto L30
        L82:
            r0 = 0
            goto L24
        L85:
            r1 = r20
            if (r1 == 0) goto L5c
            X.0MkZ r0 = new X.0MkZ
            X.0Mkf r13 = new X.0Mkf
            java.lang.String r14 = "answer"
            java.lang.Long r6 = r1.id
            if (r6 == 0) goto Lcd
            long r15 = r6.longValue()
        L97:
            java.lang.Long r6 = r1.id
            if (r6 == 0) goto Lca
            long r17 = r6.longValue()
        L9f:
            r19 = 10001(0x2711, double:4.941E-320)
            java.lang.String r21 = ""
            java.lang.String r6 = r1.content
            r22 = r6
            r13.<init>(r14, r15, r17, r19, r21, r22)
            r0.<init>(r10, r3, r13)
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIL(r0)
            r2.put(r5, r0)
            java.lang.Long r0 = r1.source
            if (r0 == 0) goto Lc8
            long r5 = r0.longValue()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lc8
            java.lang.String r0 = java.lang.String.valueOf(r5)
        Lc4:
            r2.put(r9, r0)
            goto L5c
        Lc8:
            r0 = r11
            goto Lc4
        Lca:
            r17 = 0
            goto L9f
        Lcd:
            r15 = 0
            goto L97
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1713370uZw.LIZ(java.util.Map, com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg, java.lang.Long, com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JvmStatic
    public static final void LIZJ(String panelType, String str, Long l, boolean z, SuggestMsg suggestMsg, Long l2, RecommendQuickReply recommendQuickReply, String str2) {
        String str3;
        String string;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        LIZ.getClass();
        Triple tripleLIZIZ = LIZIZ(suggestMsg, l2, recommendQuickReply);
        if (tripleLIZIZ == null) {
            return;
        }
        Object first = tripleLIZIZ.getFirst();
        Object second = tripleLIZIZ.getSecond();
        Object third = tripleLIZIZ.getThird();
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("from_user_id", C0FQE.LIZ());
        pairArr[1] = TuplesKt.to("to_user_id", str);
        pairArr[2] = TuplesKt.to("content_id", first);
        pairArr[3] = TuplesKt.to("suggest_source", second);
        pairArr[4] = TuplesKt.to("suggest_type", third);
        pairArr[5] = TuplesKt.to("panel_type", panelType);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[6] = TuplesKt.to("is_real_time", str3);
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        pairArr[7] = TuplesKt.to("conv_short_id", string);
        pairArr[8] = TuplesKt.to("show_type", str2);
        C1866710yZG.LJFF("chat_smart_assistant_click", MapsKt__MapsKt.mapOf(pairArr));
    }
}
