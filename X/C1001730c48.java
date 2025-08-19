package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001730c48 implements InterfaceC1001900c4P, InterfaceC1002000c4Z {
    public final InterfaceC983780bbB a;
    public final InterfaceC1001950c4U b;
    public final C1001780c4D c;
    public final int d;

    @Override // X.InterfaceC1001900c4P
    public final InterfaceC1001900c4P x0() {
        return null;
    }

    @Override // X.InterfaceC1001900c4P
    public final int getPriority() {
        return this.d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013d, code lost:
    
        if (r12 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0162, code lost:
    
        if (r5 == null) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.animation.Animator] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.animation.Animator] */
    @Override // X.InterfaceC1001900c4P
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F() {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1001730c48.F():void");
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1001900c4P interfaceC1001900c4P) {
        return C1001930c4S.LIZ(this, interfaceC1001900c4P);
    }

    public C1001730c48(InterfaceC983780bbB c2Context, InterfaceC1001950c4U animCallback, C1001780c4D animConfig) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(animCallback, "animCallback");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
        this.a = c2Context;
        this.b = animCallback;
        this.c = animConfig;
        this.d = 2;
    }
}
