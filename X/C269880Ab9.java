package X;

import com.bytedance.android.live.ktv.common.model.KtvMode;
import kotlin.Deprecated;

@Deprecated(message = "后续不要使用这个单例回调到业务侧")
/* renamed from: X.0Ab9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269880Ab9 {
    public static InterfaceC269870Ab8 LIZ;

    public static KtvMode LIZ() {
        KtvMode ktvModeLIZLLL;
        InterfaceC269870Ab8 interfaceC269870Ab8 = LIZ;
        if (interfaceC269870Ab8 == null || (ktvModeLIZLLL = interfaceC269870Ab8.LIZLLL()) == null) {
            return KtvMode.LIVE_KTV;
        }
        return ktvModeLIZLLL;
    }

    public static String LIZIZ() {
        String strLJIIJ;
        InterfaceC269870Ab8 interfaceC269870Ab8 = LIZ;
        if (interfaceC269870Ab8 == null || (strLJIIJ = interfaceC269870Ab8.LJIIJ()) == null) {
            return "ttlive_ktv";
        }
        return strLJIIJ;
    }
}
