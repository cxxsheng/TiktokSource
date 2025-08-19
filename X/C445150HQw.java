package X;

import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445150HQw {
    @JvmStatic
    public static final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "";
        }
        sb.append(strTryGetDeviceId);
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }
}
