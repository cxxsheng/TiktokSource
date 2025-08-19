package X;

import android.os.MessageQueue;

/* renamed from: X.02cD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C667002cD {
    public static volatile C667002cD LIZ;
    public static volatile boolean LIZIZ;
    public static final C667702cK LIZJ;
    public static volatile InterfaceC695502go LIZLLL;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.02cK, X.02go] */
    static {
        ?? r0 = new InterfaceC695502go() { // from class: X.02cK
            @Override // X.InterfaceC695502go
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC695502go
            public final void LIZIZ(MessageQueue.IdleHandler idleHandler) {
            }

            @Override // X.InterfaceC695502go
            public final void LIZJ(String str) {
            }

            @Override // X.InterfaceC695502go
            public final void LIZLLL(Object obj, boolean z) {
            }

            @Override // X.InterfaceC695502go
            public final void LJ(int i, int i2, long j) {
            }

            @Override // X.InterfaceC695502go
            public final void LJFF() {
            }

            @Override // X.InterfaceC695502go
            public final void LJI(int i, MessageQueue.IdleHandler idleHandler, long j, boolean z) {
            }
        };
        LIZJ = r0;
        LIZLLL = r0;
    }

    public static InterfaceC695502go LIZ() {
        if (LIZIZ) {
            return LIZLLL;
        }
        return LIZJ;
    }
}
