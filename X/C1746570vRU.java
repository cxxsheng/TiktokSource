package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioMessageUpdateOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioUnreadFixSetting;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0vRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746570vRU {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!message.isDeleted() && !message.isRecalled()) {
            return true;
        }
        return false;
    }

    public static String LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return message.getLocalExt().get("audio_text");
    }

    public static boolean LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return Intrinsics.areEqual(message.getLocalExt().get("isPlayed"), ProfileManager.VERSION);
    }

    public static void LJIIIIZZ(Message message) {
        if (message != null && !CommonExtKt.LJJIZ(message)) {
            if (ABIMAudioMessageUpdateOptSetting.LIZ()) {
                C1736770vBg.LJJII(message);
            } else {
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            }
        }
    }

    public static boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!message.isDeleted() && !message.isRecalled() && !TextUtils.equals(message.getLocalExt().get("isPlayed"), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ(Message message) {
        Message lastHintMessage;
        Intrinsics.checkNotNullParameter(message, "<this>");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII != null && (lastHintMessage = conversationLJII.getLastHintMessage()) != null && Long.valueOf(lastHintMessage.getMsgId()).equals(Long.valueOf(message.getMsgId()))) {
            Map<String, String> localExt = lastHintMessage.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("isPlayed", ProfileManager.VERSION);
            EventBus.getDefault().post(new C503770JiW(message.getConversationId()));
        }
    }

    public static File LJ(Message message) {
        boolean z;
        File file;
        Intrinsics.checkNotNullParameter(message, "<this>");
        String str = message.getLocalExt().get("localpath");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            IMLog.LIZJ("localExtAudioFile path null");
        } else {
            file = new File(str);
            if (file.exists() && file.isFile()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("localExtAudioFile file path =");
                sb.append(file.getAbsolutePath());
                sb.append('}');
                IMLog.i(StringBuilderCache.release(sb));
                return file;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("localExtAudioFile file exists=");
            sb2.append(file.exists());
            sb2.append(" isFile=");
            sb2.append(file.isFile());
            IMLog.LIZJ(StringBuilderCache.release(sb2));
        }
        file = null;
        AudioContent audioContentLIZJ = C577340Mdt.LIZJ(message);
        if (audioContentLIZJ != null) {
            File file2 = new File(C1745010vOy.LJ(message), C1745010vOy.LIZLLL(audioContentLIZJ, null));
            if (file2.exists() && file2.isFile()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("localAudioFile file path =");
                sb3.append(file2.getAbsolutePath());
                sb3.append('}');
                IMLog.i(StringBuilderCache.release(sb3));
                return file2;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("localAudioFile file exists=");
            sb4.append(file2.exists());
            sb4.append(" isFile=");
            sb4.append(file2.isFile());
            IMLog.LIZJ(StringBuilderCache.release(sb4));
            return null;
        }
        return file;
    }

    public static void LJFF(Message message, String str) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                Map<String, String> localExt = message.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("localpath", str);
            }
        }
    }

    public static void LJII(Message message, String str) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (CommonExtKt.LJJIZ(message)) {
            return;
        }
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("isPlayed", ProfileManager.VERSION);
        LJIIIZ(message);
        Map<String, String> localExt2 = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
        localExt2.put("audio_text", str);
        C1745320vPT.LIZ().LJIIL(message, !IMExperienceOpt.LIZ(3));
    }

    public static void LJI(Message message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (!Intrinsics.areEqual(ProfileManager.VERSION, message.getLocalExt().get("isPlayed")) && !CommonExtKt.LJJIZ(message)) {
            Map<String, String> localExt = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("isPlayed", ProfileManager.VERSION);
            LJIIIZ(message);
            if (z) {
                if (ABIMAudioMessageUpdateOptSetting.LIZ()) {
                    C1736770vBg.LJJII(message);
                    if (((Boolean) ABIMAudioUnreadFixSetting.LIZ.getValue()).booleanValue()) {
                        EventBus.getDefault().post(new C1746580vRV(message.getMsgId()));
                        return;
                    }
                    return;
                }
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            }
        }
    }
}
