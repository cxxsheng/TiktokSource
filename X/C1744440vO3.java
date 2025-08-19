package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ABEncryptAudioUploadOpt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.abtest.NewEncryptAudioSendExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* renamed from: X.0vO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744440vO3 extends C1744380vNx {
    public static final C1744420vO1 LJFF = new AbstractC1744410vO0<C1744440vO3>() { // from class: X.0vO1
        @Override // X.AbstractC1744410vO0
        public final C1744440vO3 LIZ() {
            return new C1744440vO3();
        }
    };

    public static int LJ() {
        if (((Boolean) NewEncryptAudioSendExperiment.LIZ.getValue()).booleanValue()) {
            return 109;
        }
        return 17;
    }

    @Override // X.C1744380vNx
    public final C1744820vOf LIZJ(Message message, BaseContent baseContent) {
        if (baseContent instanceof EncryptAudioNewContent) {
            if (((Boolean) ABEncryptAudioUploadOpt.LIZ.getValue()).booleanValue()) {
                return new C1744950vOs(this.LIZ, (EncryptAudioNewContent) baseContent, message);
            }
            return new C1744960vOt(this.LIZ, (EncryptAudioNewContent) baseContent, message);
        }
        if (baseContent instanceof EncryptAudioContent) {
            return new C1744970vOu(this.LIZ, (EncryptAudioContent) baseContent, message);
        }
        if (baseContent instanceof AudioContent) {
            return new C1745000vOx(this.LIZ, (AudioContent) baseContent, message);
        }
        return null;
    }
}
