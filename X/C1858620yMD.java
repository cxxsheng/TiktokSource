package X;

import com.bytedance.im.core.live.LiveConsultBox;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.consult.rips.IMConsultCustomBoxInteract;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0yMD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858620yMD {
    public static IMConsultCustomBoxInteract LIZ(LiveConsultBox liveConsultBox) {
        String str;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        String str2 = null;
        if (!C1858640yMF.LJIIJJI || liveConsultBox == null) {
            return null;
        }
        if (C1747030vSE.LIZJ(liveConsultBox.LIZIZ, "IMConsultCustomBox", true, true) == null) {
            IMLog.e("IMCustomBoxSession", "onConversationBoxUpdate session null");
            return null;
        }
        Conversation conversation = liveConsultBox.LIZIZ;
        if (conversation == null) {
            return null;
        }
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null) {
            String str3 = coreInfo.getExt().get("a:s_service_provider_uid");
            str = coreInfo.getExt().get("a:s_service_provider_sec_uid");
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str3;
            userRequestParam.LIZIZ = str;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "consult-box-SPUser";
            IMUserRepository.LJIILJJIL(userRequestParam2, null);
            str2 = str3;
        } else {
            str = null;
        }
        return new IMConsultCustomBoxInteract((int) liveConsultBox.LIZ, str2, str, conversation, liveConsultBox);
    }
}
