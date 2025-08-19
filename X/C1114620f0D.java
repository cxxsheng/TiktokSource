package X;

import com.bytedance.ies.nle.editor_jni.INLEEffectRuntime;
import com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg;
import com.bytedance.ies.nle.editor_jni.INLEListenerEffectMsg2;
import com.bytedance.ies.nle.editor_jni.NLEEffectMsgListenerWrapper;
import com.bytedance.ies.nle.editor_jni.NLEEffectMsgListenerWrapper2;
import com.bytedance.ies.nle.editor_jni.NLEEffectRuntimeController;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.bytedance.ies.nlemedia.NLEMessageType;
import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114620f0D extends C1097570eYi implements INLEEffectRuntime {
    public C1114730f0O LJ;
    public C1114840f0Z LJFF;

    @Override // com.bytedance.ies.nle.editor_jni.INLEEffectRuntime
    public final int LJJJJZ() {
        int iLIZJ;
        synchronized (this.LIZ) {
            NLEEffectRuntimeController nLEEffectRuntimeControllerLJZI = LJZI();
            if (nLEEffectRuntimeControllerLJZI != null) {
                iLIZJ = nLEEffectRuntimeControllerLJZI.LIZJ();
            } else {
                iLIZJ = -1;
            }
        }
        return iLIZJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEEffectRuntime
    public final int LJLJL() {
        int iLIZIZ;
        synchronized (this.LIZ) {
            NLEEffectRuntimeController nLEEffectRuntimeControllerLJZI = LJZI();
            if (nLEEffectRuntimeControllerLJZI != null) {
                iLIZIZ = nLEEffectRuntimeControllerLJZI.LIZIZ();
            } else {
                iLIZIZ = -1;
            }
        }
        return iLIZIZ;
    }

    public final NLEEffectRuntimeController LJZI() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEEffectRuntimeController) nLEMediaSessionWrapper.LJIILIIL.getValue();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114620f0D(NLEMediaSessionWrapper session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0f0O] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEEffectRuntime
    public final int LJJJIL(final INLEListenerEffectMsg iNLEListenerEffectMsg) {
        if (LJZI() == null) {
            return -1;
        }
        this.LJ = new NLEEffectMsgListenerWrapper() { // from class: X.0f0O
            @Override // com.bytedance.ies.nle.editor_jni.NLEEffectMsgListenerWrapper
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                iNLEListenerEffectMsg.onMessageReceived(i, i2, i3, str);
            }
        };
        NLEEffectRuntimeController nLEEffectRuntimeControllerLJZI = LJZI();
        if (nLEEffectRuntimeControllerLJZI == null) {
            return -1;
        }
        return nLEEffectRuntimeControllerLJZI.LIZLLL(this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0f0Z] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEEffectRuntime
    public final int LJLJJLL(final INLEListenerEffectMsg2 callback, NLEMessageType flag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (LJZI() == null) {
            return -1;
        }
        this.LJFF = new NLEEffectMsgListenerWrapper2() { // from class: X.0f0Z
            @Override // com.bytedance.ies.nle.editor_jni.NLEEffectMsgListenerWrapper2
            public final void onMessageReceived(long j, BigInteger arg1, BigInteger arg2, String arg3, boolean z) {
                Intrinsics.checkNotNullParameter(arg1, "arg1");
                Intrinsics.checkNotNullParameter(arg2, "arg2");
                Intrinsics.checkNotNullParameter(arg3, "arg3");
                callback.LIZ((int) j, arg1.intValue(), arg2.intValue(), arg3, z);
            }
        };
        NLEEffectRuntimeController nLEEffectRuntimeControllerLJZI = LJZI();
        if (nLEEffectRuntimeControllerLJZI == null) {
            return -1;
        }
        return nLEEffectRuntimeControllerLJZI.LJ(this.LJFF, (short) flag.getValue());
    }
}
