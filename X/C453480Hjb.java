package X;

import android.os.SystemClock;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Hjb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453480Hjb {
    public static final String LIZ(String str) {
        boolean z;
        String strDecodeToString;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        try {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            byte[] bArrDecode = Base64.decode(str, 0);
            byte[] bArrClientUnpacked = Sword.clientUnpacked(bArrDecode, bArrDecode.length);
            if (bArrClientUnpacked == null || (strDecodeToString = StringsKt__StringsJVMKt.decodeToString(bArrClientUnpacked)) == null) {
                strDecodeToString = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decrypt cost: ");
            sb.append((SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000.0d);
            sb.append("ms");
            Log.d("sword_test", StringBuilderCache.release(sb));
            return strDecodeToString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fri.ut.fri9", "dec1bswo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            EnsureManager.ensureNotReachHere(th);
            return "";
        }
    }
}
