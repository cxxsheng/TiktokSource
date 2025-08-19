package X;

import com.bytedance.crash.jni.NativeBridge;

/* renamed from: X.0iwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266220iwj implements InterfaceC1266420ix3 {
    public final long LIZ;

    @Override // X.InterfaceC1266420ix3
    public final void flush() {
        NativeBridge.LJJLI(this.LIZ);
    }

    @Override // X.InterfaceC1266420ix3
    public final void release() {
        NativeBridge.LJJLIIIIJ(this.LIZ);
    }

    public C1266220iwj(long j) {
        this.LIZ = j;
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZ(int i) {
        LIZLLL(Integer.toString(i));
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZIZ(long j) {
        LIZLLL(Long.toString(j));
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZLLL(String str) {
        NativeBridge.LJJL(str.length(), this.LIZ, str);
    }

    @Override // X.InterfaceC1266420ix3
    public final void LIZJ(char[] cArr, int i) {
        NativeBridge.LJJJZ(this.LIZ, cArr, i);
    }
}
