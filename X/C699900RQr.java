package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699900RQr {
    public static final C699900RQr LIZ = new C699900RQr();
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public final void LIZ() {
        int i;
        int i2;
        synchronized (this) {
            if (LIZJ && LIZIZ) {
                int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
                if (iArrLJIIJJI != null && iArrLJIIJJI.length >= 2 && iArrLJIIJJI[0] == 720) {
                    i = 1;
                } else {
                    i = 0;
                }
                LIZIZ(i, "resolution", MapsKt__MapsKt.mapOf(TuplesKt.to("resolution_default", C699880RQp.LIZ()), TuplesKt.to("resolution_category", C017L.LIZ()), TuplesKt.to("resolution_real", C704590Rde.LJIIJ())).toString());
                int[] iArrLJII = C704590Rde.LJII();
                if (iArrLJII != null && iArrLJII.length >= 2 && iArrLJII[0] == 720) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                LIZIZ(i2, "resolution", MapsKt__MapsKt.mapOf(TuplesKt.to("resolution_default", C699880RQp.LIZ()), TuplesKt.to("resolution_category_upload", C017K.LIZ()), TuplesKt.to("resolution_real_upload", C704590Rde.LJI())).toString());
            }
        }
    }

    public static void LIZIZ(int i, String key, String extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("white_list_type", key);
            jSONObject.put("white_list_value", String.valueOf(i));
            jSONObject.put(MiPushMessage.KEY_EXTRA, extra);
            TerminalMonitor.monitorDuration("aweme_android_white_list", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.avs7", "mosetit", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
