package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.zip.CRC32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0Hvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461030Hvm implements InterfaceC21751619xn {
    public static final C461030Hvm LIZ = new C461030Hvm();

    @Override // X.InterfaceC21751619xn
    public final String encode(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            CRC32 crc32 = new CRC32();
            byte[] bytes = data.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            crc32.update(bytes);
            String hexString = Long.toHexString(crc32.getValue());
            if (hexString.length() < 8) {
                StringBuilder sb = new StringBuilder();
                for (int length = hexString.length(); length < 8; length++) {
                    sb.append("0");
                }
                return ((Object) sb) + hexString;
            }
            return hexString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.cps.crc", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
