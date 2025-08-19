package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262100iq5 implements InterfaceC1262200iqF {
    public final StringBuilder LIZ = new StringBuilder();
    public final char[] LIZIZ = new char[4096];
    public int LIZJ;

    @Override // X.InterfaceC1262200iqF
    public final void LIZ(int i, byte[] methodName, int i2, byte[] sourceFileName, int i3) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(sourceFileName, "sourceFileName");
        int i4 = this.LIZJ;
        if (i4 < 40) {
            this.LIZJ = i4 + 1;
            StringBuilder sb = this.LIZ;
            sb.append("\tat ");
            char[] cArr = this.LIZIZ;
            C1262110iq6.LIZ(cArr, i, methodName);
            sb.append(cArr, 0, i);
            sb.append("(");
            char[] cArr2 = this.LIZIZ;
            C1262110iq6.LIZ(cArr2, i2, sourceFileName);
            sb.append(cArr2, 0, i2);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i3);
            sb.append(")\n");
        }
    }
}
