package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0IE9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IE9 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String encodedText) {
        Intrinsics.checkNotNullParameter(encodedText, "encodedText");
        try {
            byte[] bArrDecode = Base64.decode(encodedText, 0);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            Intrinsics.checkNotNull(bArrDecode);
            byte[] byteArray = CollectionsKt___CollectionsKt.toByteArray(ArraysKt___ArraysKt.slice(bArrDecode, RangesKt___RangesKt.until(0, 16)));
            byte[] byteArray2 = CollectionsKt___CollectionsKt.toByteArray(ArraysKt___ArraysKt.slice(bArrDecode, RangesKt___RangesKt.until(16, bArrDecode.length)));
            byte[] bArr = new byte[32];
            for (int i = 0; i < 32; i++) {
                bArr[i] = (byte) "xp+AWAoxb0d1nkF+Xp3fr/QtbotKFC93".charAt(i);
            }
            cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(byteArray));
            byte[] bArrDoFinal = cipher.doFinal(byteArray2);
            Intrinsics.checkNotNull(bArrDoFinal);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            return new String(bArrDoFinal, charsetForName);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.dec17", "decodeString", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
