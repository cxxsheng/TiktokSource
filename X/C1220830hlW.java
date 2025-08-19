package X;

import com.ss.ttm.player.MediaPlayer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0hlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1220830hlW {
    public final String LIZ = "";

    public String LIZ() {
        return this.LIZ;
    }

    public static Map LIZIZ(String accessKey, String secretKey) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String str = String.format("auth-v1/%s/%d/%d", Arrays.copyOf(new Object[]{accessKey, Long.valueOf(System.currentTimeMillis() / 1000), 1800}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        byte[] bytes2 = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{str, LIZLLL(LIZLLL(secretKey, bytes2), bytes)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        linkedHashMap.put("Agw-Auth", str2);
        return linkedHashMap;
    }

    public static String LIZLLL(String str, byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArr);
        byte[] bArr2 = new byte[bArrDoFinal.length * 2];
        int length = bArrDoFinal.length;
        for (int i = 0; i < length; i++) {
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(bArrDoFinal[i])}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            byte[] bytes2 = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            int i2 = i * 2;
            bArr2[i2] = bytes2[0];
            bArr2[i2 + 1] = bytes2[1];
        }
        return new String(bArr2, Charsets.UTF_8);
    }

    public Object LIZJ(HashMap<String, String> map, int i, Continuation<? super C2264911DeA> continuation) {
        return new C2264911DeA(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }
}
