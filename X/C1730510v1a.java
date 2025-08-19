package X;

import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730510v1a {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        long jLongValue;
        Long longOrNull;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (!iIMXRtcProxyLJJJLZIJ.LJJIJIL(jLongValue, null) && !iIMXRtcProxyLJJJLZIJ.LJIJ(jLongValue, null, "PlayTogetherChoosePopupHelper")) {
            return false;
        }
        return true;
    }
}
