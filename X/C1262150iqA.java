package X;

import com.bytedance.apm6.java_alloc.JavaAllocReporter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0iqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1262150iqA implements InterfaceC1262200iqF {
    public final List<StackTraceElement> LIZ = new ArrayList();
    public final StringBuilder LIZIZ = new StringBuilder();
    public final char[] LIZJ = new char[4096];

    @Override // X.InterfaceC1262200iqF
    public final void LIZ(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = this.LIZIZ;
            sb.append("  at ");
            char[] cArr = this.LIZJ;
            JavaAllocReporter.LIZ(cArr, i, bArr);
            sb.append(cArr, 0, i);
            sb.append('(');
            char[] cArr2 = this.LIZJ;
            JavaAllocReporter.LIZ(cArr2, i2, bArr2);
            sb.append(cArr2, 0, i2);
            sb.append(':');
            sb.append(i3);
            sb.append(")\n");
        }
        char[] cArr3 = this.LIZJ;
        JavaAllocReporter.LIZ(cArr3, i, bArr);
        String strValueOf = String.valueOf(cArr3, 0, i);
        char[] cArr4 = this.LIZJ;
        JavaAllocReporter.LIZ(cArr4, i2, bArr2);
        String strValueOf2 = String.valueOf(cArr4, 0, i2);
        int iLastIndexOf = strValueOf.lastIndexOf(46);
        ((ArrayList) this.LIZ).add(new StackTraceElement(strValueOf.substring(0, iLastIndexOf), strValueOf.substring(iLastIndexOf + 1, i), strValueOf2, i3));
    }
}
