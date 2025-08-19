package X;

import com.facebook.common.internal.Preconditions;
import java.io.IOException;

/* renamed from: X.0z7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887990z7a {
    public static void LIZ(C1888000z7b c1888000z7b, long j) throws IOException {
        boolean z;
        Preconditions.checkNotNull(c1888000z7b);
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        while (j > 0) {
            long jSkip = c1888000z7b.skip(j);
            if (jSkip <= 0) {
                if (c1888000z7b.read() != -1) {
                    jSkip = 1;
                } else {
                    return;
                }
            }
            j -= jSkip;
        }
    }
}
