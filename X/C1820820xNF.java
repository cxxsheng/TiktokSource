package X;

import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820820xNF extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final String b;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            LIZ();
        } finally {
            StackCarrier.restore(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0178 A[PHI: r1
      0x0178: PHI (r1v5 boolean) = (r1v4 boolean), (r1v7 boolean), (r1v7 boolean) binds: [B:81:0x012a, B:88:0x0140, B:90:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x017c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f4 A[PHI: r16
      0x00f4: PHI (r16v1 java.lang.Integer) = (r16v0 java.lang.Integer), (r16v3 java.lang.Integer) binds: [B:65:0x00f0, B:38:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1820820xNF.LIZ():void");
    }

    public C1820820xNF(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.b = callId;
    }
}
