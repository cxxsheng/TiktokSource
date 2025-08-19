package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXR {
    public final String LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public final String LIZLLL;

    public C0DXR() {
        this((String) null, 0L, false, 15);
    }

    public C0DXR(long j, String str, String actionType, boolean z) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = actionType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0DXR(String str, long j, boolean z, int i) {
        long j2 = j;
        boolean z2 = z;
        this((i & 4) != 0 ? 0L : j2, (i & 1) != 0 ? "" : str, (i & 8) == 0 ? null : "", (i & 2) != 0 ? false : z2);
    }
}
