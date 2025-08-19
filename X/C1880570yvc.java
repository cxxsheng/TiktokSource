package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880570yvc {
    public final Uri LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public long LIZLLL;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return C421990GZu.LIZ(this.LIZ);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1880570yvc.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.importpipeline.core.RawResource");
        if (Intrinsics.areEqual(this.LIZ, ((C1880570yvc) obj).LIZ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1880570yvc(int r4, android.net.Uri r5) {
        /*
            r3 = this;
            java.lang.String r0 = "sourceUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3.<init>()
            r3.LIZ = r5
            r3.LIZIZ = r4
            java.lang.String r2 = r5.getScheme()
            if (r2 == 0) goto L1a
            int r0 = r2.hashCode()
            r1 = 1
            switch(r0) {
                case 3143036: goto L1e;
                case 3213448: goto L2c;
                case 99617003: goto L35;
                case 951530617: goto L44;
                default: goto L1a;
            }
        L1a:
            r1 = -1
        L1b:
            r3.LIZJ = r1
            return
        L1e:
            java.lang.String r0 = "file"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1a
            if (r4 != r1) goto L2a
            r1 = 2
            goto L1b
        L2a:
            r1 = 4
            goto L1b
        L2c:
            java.lang.String r0 = "http"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L3e
            goto L1a
        L35:
            java.lang.String r0 = "https"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L3e
            goto L1a
        L3e:
            if (r4 != r1) goto L42
            r1 = 5
            goto L1b
        L42:
            r1 = 6
            goto L1b
        L44:
            java.lang.String r0 = "content"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1a
            if (r4 == r1) goto L1b
            r1 = 3
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880570yvc.<init>(int, android.net.Uri):void");
    }
}
