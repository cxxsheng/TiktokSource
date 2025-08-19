package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363081HVn {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public byte[] LIZLLL;

    public final byte[] LIZ() {
        byte[] bArr = this.LIZLLL;
        if (bArr != null) {
            return bArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("data");
        return null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Section(\" \n            marker=");
        String hexString = Integer.toHexString(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(this)");
        String upperCase = hexString.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        sb.append(upperCase);
        sb.append(", \n            length=");
        sb.append(this.LIZIZ);
        sb.append(", \n            offset=");
        sb.append(this.LIZJ);
        sb.append(",\n            )");
        return StringBuilderCache.release(sb);
    }
}
