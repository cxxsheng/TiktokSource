package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420400GTr {
    public static final String LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "enum");
        try {
            if (obj instanceof InterfaceC419230GPe) {
                return String.valueOf(((InterfaceC419230GPe) obj).getValue());
            }
            return obj.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mul11.rpc.extern.serialize.JsonSerializeKt", "getEnumValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return obj.toString();
        }
    }
}
