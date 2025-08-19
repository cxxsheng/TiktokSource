package X;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty;
import com.ss.android.ugc.aweme.im.sdk.module.session.like.DmFlavorHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743770vMy {
    public static final Gson LIZ = GsonHolder.LIZIZ().getGson();
    public static final DmFlavorHelper LIZIZ = new DmFlavorHelper();

    public static boolean LIZIZ() {
        DmFlavorHelper dmFlavorHelper = LIZIZ;
        dmFlavorHelper.getClass();
        if (System.currentTimeMillis() - dmFlavorHelper.LIZ.getLong("last_save_time", 0L) > 86400000) {
            dmFlavorHelper.LIZ.storeInt("show_guide_time", 0);
            dmFlavorHelper.LIZ.storeLong("last_save_time", System.currentTimeMillis());
        }
        int i = dmFlavorHelper.LIZ.getInt("show_guide_time", 0);
        if (i >= ((Number) dmFlavorHelper.LIZIZ.getValue()).intValue()) {
            return false;
        }
        dmFlavorHelper.LIZ.storeInt("show_guide_time", i + 1);
        return true;
    }

    public static long LJFF(Conversation conversation) {
        Long create_at;
        long jLongValue = 0;
        if (conversation == null) {
            return 0L;
        }
        LastMessageProperty lastMessagePropertyLJIIIIZZ = LJIIIIZZ(conversation);
        if (lastMessagePropertyLJIIIIZZ != null && (create_at = lastMessagePropertyLJIIIIZZ.getCreate_at()) != null) {
            jLongValue = create_at.longValue();
        }
        return jLongValue * 1000;
    }

    public static void LIZJ(C1743780vMz param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (TextUtils.isEmpty(param.LIZ)) {
            return;
        }
        SecUidOfIMUserManager.LJFF(param.LIZ);
        C1748700vUv.LIZ.LJII(param.LIZ, param.LIZJ, param.LIZIZ, param.LIZLLL, param.LJ, param.LJFF, param.LJI);
    }

    public static boolean LJII(Conversation conversation) {
        long unreadCount;
        boolean z;
        if (conversation != null) {
            unreadCount = conversation.getUnreadCount();
        } else {
            unreadCount = 0;
        }
        if (unreadCount > 0) {
            z = true;
        } else {
            z = false;
        }
        LastMessageProperty lastMessagePropertyLJIIIIZZ = LJIIIIZZ(conversation);
        if (lastMessagePropertyLJIIIIZZ != null && !z && !lastMessagePropertyLJIIIIZZ.getHasMarkRead()) {
            LIZIZ.getClass();
            if (C1712640uYl.LIZIZ(lastMessagePropertyLJIIIIZZ.getKey())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static LastMessageProperty LJIIIIZZ(Conversation conversation) {
        String key;
        if (conversation == null) {
            return null;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        String str = localExt.get("a:s_latest_message_property");
        if (str == null) {
            return null;
        }
        try {
            LastMessageProperty lastMessageProperty = (LastMessageProperty) LIZ.fromJson(str, LastMessageProperty.class);
            if (lastMessageProperty != null) {
                key = lastMessageProperty.getKey();
            } else {
                key = null;
            }
            if (!C1712640uYl.LIZIZ(key)) {
                return null;
            }
            return lastMessageProperty;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.dmh", "lasmepro1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return null;
        }
    }

    public static CharSequence LJI(AbstractC1859050yMu abstractC1859050yMu, Conversation conversation) {
        Pair<CharSequence, Integer> pairLIZ;
        if (abstractC1859050yMu != null) {
            if ((abstractC1859050yMu.LJJ() != 20 && abstractC1859050yMu.LJJ() != 0) || (pairLIZ = LIZIZ.LIZ(conversation)) == null) {
                return null;
            }
            return pairLIZ.getFirst();
        }
        return null;
    }

    public static void LJIIJ(Conversation conversation, LastMessageProperty lastMessageProperty) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(lastMessageProperty, "lastMessageProperty");
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt != null) {
            localExt.put("a:s_latest_message_property", GsonProtectorUtils.toJson(LIZ, lastMessageProperty));
            conversation.setLocalExt(localExt);
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            Map<String, String> localExt2 = conversation.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            conversationModelImplLIZ.LJJ(localExt2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0191 A[PHI: r5
      0x0191: PHI (r5v5 long) = (r5v4 long), (r5v7 long) binds: [B:78:0x018d, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(com.bytedance.im.core.model.Message r13, X.C1743790vN0 r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1743770vMy.LIZ(com.bytedance.im.core.model.Message, X.0vN0, boolean):kotlin.Pair");
    }

    public static void LJ(String str, String str2, Bundle bundle, int i) {
        if ((i & 8) != 0) {
            bundle = null;
        }
        LIZLLL(str, str2, false, null, bundle);
    }

    public static Pair LJIIIZ(Message message, String str, String str2, String str3) {
        int length;
        SpannableString spannableString;
        String str4;
        if (C1714990ucY.LIZ.LJ()) {
            if (message.getMsgType() == 7) {
                length = str2.length() + 1;
                str4 = "| ";
            } else {
                if (C1712640uYl.LIZJ(str)) {
                    str4 = "赞了";
                } else {
                    str4 = "回应了";
                }
                length = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(' ');
            sb.append(str4);
            sb.append(str3);
            spannableString = new SpannableString(StringBuilderCache.release(sb));
        } else {
            length = str2.length();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append((char) 65372);
            sb2.append(str3);
            spannableString = new SpannableString(StringBuilderCache.release(sb2));
        }
        return new Pair(spannableString, Integer.valueOf(length));
    }

    public static void LIZLLL(String str, String str2, boolean z, String str3, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SecUidOfIMUserManager.LJFF(str);
        C1748700vUv.LIZ.LJII(str, str2, "", z, str3, bundle, "chat");
    }
}
