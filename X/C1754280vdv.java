package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMGreetSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0vdv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754280vdv {
    public static final int LIZ;
    public static final long LIZIZ;
    public static final Map<String, C1754290vdw> LIZJ;
    public static final ConcurrentHashSet LIZLLL;

    static {
        Lazy lazy = ABIMGreetSetting.LIZIZ;
        LIZ = ((C0USL) lazy.getValue()).LIZ();
        LIZIZ = ((C0USL) lazy.getValue()).LIZJ();
        LIZJ = new ConcurrentHashMap();
        LIZLLL = new ConcurrentHashSet();
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        C1754290vdw c1754290vdw;
        if (str != null && (c1754290vdw = (C1754290vdw) ((ConcurrentHashMap) LIZJ).get(str)) != null) {
            c1754290vdw.LIZIZ = false;
        }
    }

    @JvmStatic
    public static final void LIZ(String str) {
        if (str == null) {
            return;
        }
        LIZIZ(str);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_follow_say_hello_has_click");
            sb.append(str);
            keva.storeBoolean(StringBuilderCache.release(sb), true);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleExit: ");
        sb2.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb2));
    }

    public static boolean LIZJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage == null) {
            return false;
        }
        if (lastMessage.getMsgType() == 15) {
            IMLog iMLog = IMLog.LIZ;
            return true;
        }
        if (Intrinsics.areEqual(lastMessage.getExt().get("a:follow_hello_msg"), ProfileManager.VERSION)) {
            IMLog iMLog2 = IMLog.LIZ;
            return true;
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(lastMessage, true);
        if (baseContentLJLIL == null || baseContentLJLIL.getType() != 701) {
            return false;
        }
        return true;
    }

    public static void LJ(Conversation conversation) {
        int iIntValue;
        Integer intOrNull;
        String conversationId = conversation.getConversationId();
        ConcurrentHashSet concurrentHashSet = LIZLLL;
        Intrinsics.checkNotNull(conversationId);
        concurrentHashSet.add(conversationId);
        long jLJIILLIIL = C1754050vdY.LJ().LJIILLIIL(conversationId);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        if (!TextUtils.isEmpty(conversationId)) {
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_follow_say_hello_show_time");
            sb.append(conversationId);
            keva.storeLong(StringBuilderCache.release(sb), jCurrentTimeMillis);
        }
        if (jCurrentTimeMillis - jLJIILLIIL <= LIZIZ) {
            IMLog iMLog = IMLog.LIZ;
            return;
        }
        Map<String, String> localExt = conversation.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        String str = localExt.get("say_hello_show_count");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue + 1;
        localExt.put("say_hello_show_count", String.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update show count: ");
        sb2.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        C1754620veT.LIZ(conversationId).LJJ(localExt, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(com.bytedance.im.core.model.Conversation r8, com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1754280vdv.LIZLLL(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf, java.lang.String):boolean");
    }
}
