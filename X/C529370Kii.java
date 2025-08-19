package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.security.PetAIEncryptUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.security.PrivateKey;
import java.security.PublicKey;
import kotlin.Triple;

/* renamed from: X.0Kii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529370Kii {
    public static C529380Kij LIZ() {
        try {
            Triple tripleLIZLLL = PetAIEncryptUtil.LIZLLL();
            if (tripleLIZLLL != null) {
                return new C529380Kij((String) tripleLIZLLL.getThird(), (PrivateKey) tripleLIZLLL.getFirst(), (PublicKey) tripleLIZLLL.getSecond());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.mo.SecretKeyRequest$Companion", "c", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.PETAI, "generateECDHPair error", e);
            C525150Kbu.LIZIZ("secretKey", "generateECDHPair error", e);
        }
        IMLog2.LIZJ(IMModuleTag.PETAI, "generateECDHPair is null");
        return null;
    }
}
