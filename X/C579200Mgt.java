package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ImUserNameUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579200Mgt {
    public static final boolean LJ(int i) {
        return i == 3;
    }

    public static final boolean LIZ(long j) {
        if (j <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(long j, String str) {
        if (j > 0) {
            return true;
        }
        if (str != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    public static final String LJII(String scene, IMUser iMUser, String str) {
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LIZJ(scene, iMUser.getUid(), iMUser.getSecUid(), iMUser.getNickName(), str, null, 32);
    }

    public static final String LJFF(Conversation conversation, String str, String str2) {
        long owner;
        String secOwner;
        String conversationId = str2;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null) {
            owner = coreInfo.getOwner();
        } else {
            owner = -1;
        }
        ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
        String strValueOf = null;
        if (coreInfo2 != null) {
            secOwner = coreInfo2.getSecOwner();
        } else {
            secOwner = null;
        }
        if (!LIZIZ(owner, secOwner)) {
            return null;
        }
        conversation.getConversationId();
        if (owner > 0) {
            strValueOf = String.valueOf(owner);
        }
        if (conversationId == null) {
            conversationId = conversation.getConversationId();
        }
        return LIZJ(str, strValueOf, secOwner, "", conversationId, null, 32);
    }

    public static final String LJI(IMMember iMMember, String scene, String str) {
        String conversationId = str;
        Intrinsics.checkNotNullParameter(iMMember, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        long uid = iMMember.getUid();
        String secUid = iMMember.getSecUid();
        if (!LIZIZ(uid, secUid)) {
            return iMMember.getNickName();
        }
        Member member = iMMember.getMember();
        if (member != null) {
            member.getConversationId();
        } else {
            member = null;
        }
        String strValueOf = String.valueOf(uid);
        String nickName = iMMember.getNickName();
        if (conversationId == null) {
            if (member != null) {
                conversationId = member.getConversationId();
            } else {
                conversationId = null;
            }
        }
        return LIZJ(scene, strValueOf, secUid, nickName, conversationId, null, 32);
    }

    public static final String LJIIIIZZ(long j, String scene, String conversationId, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        String strValueOf = null;
        if (!LIZIZ(j, str)) {
            return null;
        }
        if (j > 0) {
            strValueOf = String.valueOf(j);
        }
        return LIZJ(scene, strValueOf, str, "", conversationId, null, 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[PHI: r0
      0x0051: PHI (r0v6 kotlin.Pair) = (r0v5 kotlin.Pair), (r0v11 kotlin.Pair) binds: [B:21:0x004c, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZLLL(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            r6 = 0
            r3 = 0
            if (r10 == 0) goto L4f
            int r0 = r10.length()
            if (r0 == 0) goto L4f
            r0 = 0
        Lb:
            r2 = 0
            if (r0 != 0) goto L32
            if (r10 == 0) goto L32
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r6)
            if (r11 != 0) goto L18
            java.lang.String r11 = ""
        L18:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r10, r11)
            java.util.Map r4 = kotlin.collections.MapsKt.mapOf(r0)
            r7 = 0
            r5 = r12
            r3 = r9
            java.util.Map r0 = com.ss.android.ugc.aweme.im.sdk.chat.utils.ImUserNameUtils.LIZIZ(r3, r4, r5, r6, r7, r8)
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r10)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 != 0) goto L51
        L31:
            return r2
        L32:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "uid or secUid is required"
            r1.<init>(r0)
            com.bytedance.common.utility.Logger.throwException(r1)
            if (r11 == 0) goto L31
            int r0 = r11.length()
            if (r0 <= 0) goto L31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r11, r0)
            if (r0 != 0) goto L51
            return r2
        L4f:
            r0 = 1
            goto Lb
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C579200Mgt.LIZLLL(java.lang.String, java.lang.String, java.lang.String, java.lang.String):kotlin.Pair");
    }

    public static String LIZJ(String scene, String str, String str2, String str3, String str4, InterfaceC1712690uYq interfaceC1712690uYq, int i) {
        String str5;
        boolean z;
        InterfaceC1712690uYq interfaceC1712690uYq2 = interfaceC1712690uYq;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            interfaceC1712690uYq2 = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        if ((str == null || str.length() == 0 || (str5 = str) == null) && (str2 == null || str2.length() == 0 || (str5 = str2) == null)) {
            C559630LqQ.LJFF("uid or secUid is required", false, false, true, 4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene ");
            sb.append(scene);
            sb.append(", uid ");
            sb.append(str);
            sb.append(", secUid ");
            sb.append(str2);
            sb.append(", fallback ");
            sb.append(str3);
            sb.append(", conversationId ");
            sb.append(str4);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return str3;
        }
        if (interfaceC1712690uYq2 instanceof C1787740wVt) {
            ((C1787740wVt) interfaceC1712690uYq2).LJI(CollectionsKt__CollectionsJVMKt.listOf(str5));
        }
        boolean zAreEqual = Intrinsics.areEqual(str5, str2);
        if (str3 == null) {
            str3 = "";
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str5, str3));
        if (interfaceC1712690uYq2 != null) {
            z = true;
        } else {
            z = false;
        }
        Pair pair = (Pair) ((LinkedHashMap) ImUserNameUtils.LIZIZ(scene, mapMapOf, str4, interfaceC1712690uYq2, z, zAreEqual)).get(str5);
        if (pair == null) {
            return null;
        }
        return (String) pair.getFirst();
    }
}
