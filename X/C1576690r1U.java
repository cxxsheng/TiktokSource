package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.bytedance.android.livesdk.interactivity.textmessage.model.AudioChatTextMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0r1U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576690r1U {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(AudioChatUpdateMessage audioChatUpdateMessage, AbstractC1587520rIx abstractC1587520rIx) {
        if (audioChatUpdateMessage == null || abstractC1587520rIx == null || abstractC1587520rIx.LIZIZ == 0 || !(abstractC1587520rIx instanceof AudioChatTextMessage)) {
            return false;
        }
        if (!TextUtils.equals(audioChatUpdateMessage.updatePath, ((IAudioChatMessage) abstractC1587520rIx.LIZIZ).getAudioPath()) && !TextUtils.equals(audioChatUpdateMessage.updatePath, ((IAudioChatMessage) abstractC1587520rIx.LIZIZ).getAudioUrl())) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(AudioChatUpdateMessage audioChatUpdateMessage, AbstractC1587520rIx abstractC1587520rIx) {
        IAudioChatMessage iAudioChatMessage;
        long j;
        if (audioChatUpdateMessage == null || abstractC1587520rIx == null || !(abstractC1587520rIx instanceof AudioChatTextMessage)) {
            return;
        }
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 instanceof IAudioChatMessage) {
            iAudioChatMessage = (IAudioChatMessage) t2;
        } else {
            iAudioChatMessage = null;
        }
        if (iAudioChatMessage != null && C270180Abd.LIZ(audioChatUpdateMessage.updateField, 16)) {
            abstractC1587520rIx.LJJIIZI = null;
            iAudioChatMessage.setUserInfo(audioChatUpdateMessage.userInfo);
        }
        IAudioChatMessage iAudioChatMessage2 = (IAudioChatMessage) abstractC1587520rIx.LIZIZ;
        if (iAudioChatMessage2 != null) {
            if (C270180Abd.LIZ(audioChatUpdateMessage.updateField, 2)) {
                iAudioChatMessage2.setReadStatus(audioChatUpdateMessage.readStatus);
            }
            if (C270180Abd.LIZ(audioChatUpdateMessage.updateField, 1)) {
                iAudioChatMessage2.setSendStatus(audioChatUpdateMessage.sendStatus);
            }
            if (C270180Abd.LIZ(audioChatUpdateMessage.updateField, 4)) {
                iAudioChatMessage2.setMsgId(audioChatUpdateMessage.msgId);
                try {
                    ICommonMessageData baseMessage = iAudioChatMessage2.getBaseMessage();
                    if (baseMessage != null) {
                        String str = audioChatUpdateMessage.msgId;
                        if (str != null) {
                            j = Long.parseLong(str);
                        } else {
                            j = 0;
                        }
                        baseMessage.setMessageId(j);
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.ut.aud67", "uaume", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                    TextMessageTracer.LJJIFFI("updateAudioMessage number format error");
                }
            }
            if (C270180Abd.LIZ(audioChatUpdateMessage.updateField, 8)) {
                iAudioChatMessage2.setRtfContent(audioChatUpdateMessage.getRtfContent());
                iAudioChatMessage2.setContent(audioChatUpdateMessage.content);
            }
            if (C270180Abd.LIZ(audioChatUpdateMessage.updateField, 16)) {
                iAudioChatMessage2.setUserInfo(audioChatUpdateMessage.userInfo);
            }
            iAudioChatMessage2.setMessageIdentity(audioChatUpdateMessage.getMessageIdentity());
        }
    }
}
