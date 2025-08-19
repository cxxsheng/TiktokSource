package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0MYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574620MYv {
    public static boolean LIZ(Message message) {
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(message, "message");
        if (CommonExtKt.LJJIJ(message) && (ext = message.getExt()) != null && ext.containsKey("a:1128_default_card")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(RefMsgHint refMsgHint) {
        String refItemId;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        if (C1707020uPh.LIZ()) {
            int refMsgType = refMsgHint.getRefMsgType();
            if ((refMsgType != 27 && refMsgType != 30) || (refItemId = refMsgHint.getRefItemId()) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(refItemId)) == null || longOrNull.longValue() <= 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static StoryVideoContent LJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C1731290v2q.LJIIJJI(message)) {
            return null;
        }
        try {
            Map<String, String> ext = message.getExt();
            if (ext == null || !ext.containsKey("a:oe_video")) {
                return null;
            }
            StoryVideoContent storyVideoContent = (StoryVideoContent) GsonUtil.LJ(StoryVideoContent.class, ext.get("a:oe_video"));
            if (storyVideoContent != null) {
                storyVideoContent.setXAppMsgVideo(true);
                return storyVideoContent;
            }
            C559630LqQ.LJI(new NullPointerException("storyVideoContent null"), false, false, 14);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.xpl1.xpl2", "pasto3con2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LIZLLL(String str, String action) {
        String str2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (C20861016dR.LIZ(C1740710vI2.LIZJ())) {
            str2 = "open";
        } else {
            str2 = "install";
        }
        if (!TextUtils.isEmpty(str)) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("action_type", str2);
            c1849320y7D.LJJIFFI("action", action);
            c1849320y7D.LJJIFFI("msg_type", str);
            C1866710yZG.LJFF("duoshan_msg_card", c1849320y7D.builder());
        }
    }

    public static boolean LIZJ(Message message, boolean z) {
        int msgType;
        String strLIZ;
        Long longOrNull;
        String strLIZ2;
        String strLIZ3;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (ImAbChatRoomScrollOptimizeV1.LIZJ()) {
            return true;
        }
        if (CommonExtKt.LJJIJ(message)) {
            int msgType2 = message.getMsgType();
            if (msgType2 != 30) {
                if (msgType2 == 32 || msgType2 == 53) {
                    if (z) {
                        return true;
                    }
                    return false;
                }
            } else {
                try {
                    C574630MYw c574630MYw = (C574630MYw) GsonUtil.LJ(C574630MYw.class, message.getContent());
                    if (c574630MYw == null || (strLIZ2 = c574630MYw.LIZ()) == null || strLIZ2.length() == 0 || c574630MYw == null || (strLIZ3 = c574630MYw.LIZ()) == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ3)) == null || longOrNull2.longValue() <= 0) {
                        return true;
                    }
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.xpl1.xpl2", "isvicanplfx", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (C1707020uPh.LIZ() && ((msgType = message.getMsgType()) == 27 || msgType == 30)) {
            try {
                C574630MYw c574630MYw2 = (C574630MYw) GsonUtil.LJ(C574630MYw.class, message.getContent());
                if (c574630MYw2 != null && (strLIZ = c574630MYw2.LIZ()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null && longOrNull.longValue() > 0) {
                    return false;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.xpl1.xpl2", "isvicanplfx", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        return true;
        return true;
    }
}
