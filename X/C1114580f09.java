package X;

import com.bytedance.ies.nle.editor_jni.INLEMVInfo;
import com.bytedance.ies.nle.editor_jni.NLEMVAudioInfo;
import com.bytedance.ies.nle.editor_jni.NLEMVInfoBean;
import com.bytedance.ies.nle.editor_jni.NLEMVInfoController;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114580f09 extends C1097570eYi implements INLEMVInfo {
    @Override // com.bytedance.ies.nle.editor_jni.INLEMVInfo
    public final long LJJJLIIL() {
        NLEMVInfoController nLEMVInfoControllerLL = LL();
        if (nLEMVInfoControllerLL == null) {
            return 0L;
        }
        return nLEMVInfoControllerLL.LIZIZ();
    }

    public final NLEMVInfoBean LJZI() {
        NLEMVInfoBean nLEMVInfoBeanLIZJ;
        NLEMVInfoController nLEMVInfoControllerLL = LL();
        if (nLEMVInfoControllerLL == null || (nLEMVInfoBeanLIZJ = nLEMVInfoControllerLL.LIZJ()) == null) {
            return new NLEMVInfoBean();
        }
        return nLEMVInfoBeanLIZJ;
    }

    public final NLEMVAudioInfo LJZL() {
        NLEMVAudioInfo nLEMVAudioInfoLIZLLL;
        NLEMVInfoController nLEMVInfoControllerLL = LL();
        if (nLEMVInfoControllerLL == null || (nLEMVAudioInfoLIZLLL = nLEMVInfoControllerLL.LIZLLL()) == null) {
            return new NLEMVAudioInfo();
        }
        return nLEMVAudioInfoLIZLLL;
    }

    public final NLEMVInfoController LL() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEMVInfoController) nLEMediaSessionWrapper.LJII.getValue();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114580f09(NLEMediaSessionWrapper session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }
}
