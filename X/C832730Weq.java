package X;

import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Weq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832730Weq {
    public static InterfaceC832740Wer LIZ = new InterfaceC832740Wer() { // from class: X.0Wet
        @Override // X.InterfaceC832740Wer
        public final void log(String str) {
        }

        @Override // X.InterfaceC832740Wer
        public final void reportException(Throwable th) {
        }
    };

    @JvmStatic
    public static final void LIZIZ(Throwable th) {
        InterfaceC832740Wer interfaceC832740Wer = LIZ;
        if (interfaceC832740Wer != null) {
            interfaceC832740Wer.reportException(th);
        }
    }

    @JvmStatic
    public static final void LIZ(String str) {
        InterfaceC832740Wer interfaceC832740Wer = LIZ;
        if (interfaceC832740Wer != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Process.myPid());
            sb.append(": ");
            sb.append(str);
            interfaceC832740Wer.log(StringBuilderCache.release(sb));
        }
    }
}
