package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1812260x9R implements InterfaceC1818620xJh {
    @Override // X.InterfaceC1818620xJh
    public void onFail(String str) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryUser onFail: {");
        sb.append(str);
        sb.append('}');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrUserManager", StringBuilderCache.release(sb), 1);
    }

    @Override // X.InterfaceC1818620xJh
    public void LIZ(C1824700xTV user) {
        Intrinsics.checkNotNullParameter(user, "user");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryUser onSuccess: {");
        sb.append(user);
        sb.append('}');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrUserManager", StringBuilderCache.release(sb), 1);
    }
}
