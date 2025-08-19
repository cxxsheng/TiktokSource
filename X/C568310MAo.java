package X;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568310MAo implements InterfaceC568320MAp {
    public final String LIZIZ;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public C568310MAo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ = key;
    }

    public final void LIZ(MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
        String str = this.LIZIZ;
        Charset CHARSET = InterfaceC568320MAp.LIZ;
        Intrinsics.checkNotNullExpressionValue(CHARSET, "CHARSET");
        byte[] bytes = str.getBytes(CHARSET);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
    }

    public final boolean equals(Object obj) {
        C568310MAo c568310MAo;
        String str = this.LIZIZ;
        String str2 = null;
        if ((obj instanceof C568310MAo) && (c568310MAo = (C568310MAo) obj) != null) {
            str2 = c568310MAo.LIZIZ;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
