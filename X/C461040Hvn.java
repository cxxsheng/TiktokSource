package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.digests.SM3Digest;

/* renamed from: X.0Hvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461040Hvn implements InterfaceC21751619xn {
    public static final C461040Hvn LIZ = new C461040Hvn();

    @Override // X.InterfaceC21751619xn
    public final String encode(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            byte[] bytes = data.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SM3Digest sM3Digest = new SM3Digest();
            sM3Digest.update(bytes, 0, bytes.length);
            byte[] bArr = new byte[sM3Digest.getDigestSize()];
            sM3Digest.doFinal(bArr, 0);
            return C21751419xl.LIZLLL(bArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.sm3", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
