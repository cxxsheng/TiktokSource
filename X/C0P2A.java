package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.effect.EffectWrapper;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0P2A, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2A {
    public static final /* synthetic */ int LIZIZ = 0;
    public final ByteBuffer LIZ;

    public final String LIZ() {
        try {
            ByteBuffer byteBuffer = this.LIZ;
            if (byteBuffer == null) {
                return "";
            }
            byteBuffer.rewind();
            if (byteBuffer.remaining() <= 0) {
                return "";
            }
            String stringFromByteBuffer = EffectWrapper.AlgorithmResult.parseStringFromByteBuffer(0, byteBuffer);
            if (stringFromByteBuffer == null) {
                return "";
            }
            return stringFromByteBuffer;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.im.ba.dat.ByteBufferProxy", "bufferToStr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public C0P2A(Object obj) {
        ByteBuffer byteBuffer;
        if (obj instanceof ByteBuffer) {
            byteBuffer = (ByteBuffer) obj;
        } else {
            byteBuffer = null;
        }
        this.LIZ = byteBuffer;
    }
}
