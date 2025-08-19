package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.experiment.ABImAnimationSmallEmojiExp;
import com.ss.android.ugc.aweme.emoji.experiment.ABImAnimationSmallEmojiSettings;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantMsgCard;
import com.ss.android.ugc.aweme.im.sdk.abtest.SendEmailShowOptimizeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717240ugB {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ai_fake_say_hello_");
        sb.append(UUID.randomUUID());
        LIZ = StringBuilderCache.release(sb);
    }

    public static boolean LIZ(Message message) {
        String str;
        Map<String, String> ext;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:is_ai_fake_msg");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static boolean LIZIZ(Message msg) {
        TextContent textContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() != 7 || (textContent = (TextContent) CommonExtKt.LJJJZ(msg, TextContent.class, true)) == null) {
            return false;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        String text = textContent.getText();
        if (msg.getReferenceInfo() != null || textContent.getExternalRefInfo() != null || !C194978119x.LJIIIIZZ(contextLIZJ, text)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Message message) {
        BaseContent baseContent;
        if (((Number) IMGroupEnableAssistantMsgCard.LIZ.getValue()).intValue() != 1 || message == null || message.getMsgType() != 7 || (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, TextContent.class, true)) == null || baseContent.getType() != 720) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Message msg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (MsgExtKt.LIZIZ(msg) || (baseContent = (BaseContent) CommonExtKt.LJJJZ(msg, TextContent.class, true)) == null || baseContent.getType() != 773) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Message message) {
        String text;
        TextContent textContent;
        String text2;
        if (C1744300vNp.LJFF) {
            if (message.getMsgType() != 7 || (textContent = (TextContent) CommonExtKt.LJJJZ(message, TextContent.class, false)) == null || (text2 = textContent.getText()) == null || text2.length() > Constants.LIZJ) {
                return false;
            }
            return C20848916bU.LJ(text2);
        }
        if (!SendEmailShowOptimizeSetting.LIZ() || message.getMsgType() != 7) {
            return false;
        }
        TextContent textContent2 = (TextContent) CommonExtKt.LJJJZ(message, TextContent.class, false);
        if (textContent2 != null) {
            text = textContent2.getText();
        } else {
            text = null;
        }
        if (!C20848916bU.LJ(text)) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(Message msg) {
        int i;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!ABImAnimationSmallEmojiExp.LIZ() || CommonExtKt.LJIILJJIL(msg) || msg.getMsgType() != 7) {
            return false;
        }
        TextContent textContent = (TextContent) CommonExtKt.LJJJZ(msg, TextContent.class, true);
        if (((Boolean) ABImAnimationSmallEmojiSettings.LIZJ.getValue()).booleanValue()) {
            i = 3;
        } else {
            i = 1;
        }
        if (textContent == null) {
            return false;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        String text = textContent.getText();
        if (msg.getReferenceInfo() != null || textContent.getExternalRefInfo() != null || C194978119x.LIZ(i, contextLIZJ, text) == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJI(Message message) {
        boolean zLIZJ;
        BaseContent baseContent;
        if (message == null || MsgExtKt.LIZIZ(message) || message.getReferenceInfo() != null) {
            return false;
        }
        if (message.getMsgType() == 7 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(message, TextContent.class, true)) != null && baseContent.hasExternalRef()) {
            return false;
        }
        try {
            zLIZJ = LIZJ(message);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.tex7.tex57", "iswelincar3", "java/lang/ClassCastException", ProfileManager.VERSION);
            zLIZJ = false;
        }
        if (message.getLocalExt().get("is_web_link_card") != null && !zLIZJ) {
            return true;
        }
        if (message.getExt().get("a:url_card_brief") == null || zLIZJ) {
            return false;
        }
        return true;
    }
}
