package X;

import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.KeyPair;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import net.bytedance.zdplib.Delta;

/* renamed from: X.0Vp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813550Vp0 extends AbstractC813540Voz {
    public static final C813560Vp1 LJ = new Object() { // from class: X.0Vp1
    };
    public final KeyPair LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    @Override // X.AbstractC813540Voz
    public final boolean LIZ() {
        String str = this.LIZJ;
        if (str == null || str.length() == 0) {
            String str2 = this.LIZLLL;
            if (str2 == null || str2.length() == 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final String LIZIZ(int i) {
        PublicKey publicKey = this.LIZIZ.getPublic();
        if (!(publicKey instanceof ECPublicKey)) {
            publicKey = null;
        }
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        if (eCPublicKey != null) {
            LJ.getClass();
            ECPoint point = eCPublicKey.getW();
            Intrinsics.checkExpressionValueIsNotNull(point, "point");
            byte[] byteArray = point.getAffineX().toByteArray();
            byte[] byteArray2 = point.getAffineY().toByteArray();
            if (byteArray[0] == 0) {
                byteArray = Arrays.copyOfRange(byteArray, 1, byteArray.length);
            }
            if (byteArray2[0] == 0) {
                byteArray2 = Arrays.copyOfRange(byteArray2, 1, byteArray2.length);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("04");
            sb.append(Delta.LIZLLL(byteArray));
            sb.append(Delta.LIZLLL(byteArray2));
            String strEncodeToString = Base64.encodeToString(Delta.LJ(StringBuilderCache.release(sb)), i);
            Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "Base64.encodeToString(De…Array(pub04), encodeFlag)");
            return strEncodeToString;
        }
        return "";
    }

    public C813550Vp0(boolean z, KeyPair keyPair, String str, String str2) {
        super(z);
        this.LIZIZ = keyPair;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
