package X;

import bytekn.foundation.io.file.ContentEncoding;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315881FeB {
    public static final String LIZ(ByteReadStream byteReadStream) {
        Intrinsics.checkNotNullParameter(byteReadStream, "<this>");
        if (!byteReadStream.available()) {
            return "";
        }
        C2315891FeC c2315891FeC = new C2315891FeC(32);
        byte[] bArr = new byte[1024];
        int i = byteReadStream.read(bArr, 0, 1024);
        while (i >= 0) {
            c2315891FeC.LIZ(bArr, 0, i);
            i = byteReadStream.read(bArr, 0, 1024);
        }
        byteReadStream.close();
        byte[] bArrCopyOf = Arrays.copyOf(c2315891FeC.LIZ, c2315891FeC.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        return C2315421FdR.LIZ(bArrCopyOf, ContentEncoding.Utf8);
    }
}
