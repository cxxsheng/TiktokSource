package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Bpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221271Bpy {
    public static final C2221271Bpy LIZIZ = new C2221271Bpy(StringsKt__StringsJVMKt.repeat("f", 40));
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkIdentifier(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C2221271Bpy) && !(!Intrinsics.areEqual(this.LIZ, ((C2221271Bpy) obj).LIZ))) {
            return true;
        }
        return false;
    }

    public C2221271Bpy(String str) {
        this.LIZ = str;
        if (str.length() == 40) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid identifier:");
        sb.append(str);
        sb.append(", except size is 40 but receive ");
        sb.append(str.length());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public C2221271Bpy(C2221321Bq3 c2221321Bq3, int i) throws NoSuchAlgorithmException {
        if (i != c2221321Bq3.d) {
            ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(c2221321Bq3, 50);
            C2221321Bq3 c2221321Bq32 = new C2221321Bq3(i);
            for (int i2 = 0; i2 < i; i2++) {
                c2221321Bq32.LJIIIIZZ(((Number) aLambdaS931S0100000_47.invoke(Integer.valueOf(i2))).byteValue(), i2);
            }
            c2221321Bq3 = c2221321Bq32;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        Iterator<byte[]> it = c2221321Bq3.iterator();
        while (it.hasNext()) {
            messageDigest.update(it.next());
        }
        byte[] bArrDigest = messageDigest.digest();
        if (bArrDigest != null && bArrDigest.length != 0) {
            StringBuffer stringBuffer = new StringBuffer(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i3 = (b & 240) >> 4;
                int i4 = b & 15;
                char[] cArr = C2221281Bpz.LIZ;
                stringBuffer.append(cArr[i3]);
                stringBuffer.append(cArr[i4]);
            }
            String string = stringBuffer.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            this(string);
            return;
        }
        throw new NullPointerException("bytes array MUST not be NULL!");
    }
}
