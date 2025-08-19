package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467510IEw extends C11KS {
    public final NfcRouteData LIZ;

    @Override // X.InterfaceC546690LPk
    public final Map<String, String> LIZ() {
        String RELEASE;
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("device_id", DeviceRegisterManager.getDeviceId());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        pairArr[1] = TuplesKt.to("channel", appContextManager.getChannel());
        pairArr[2] = TuplesKt.to("aid", String.valueOf(appContextManager.getAppId()));
        pairArr[3] = TuplesKt.to("app_name", appContextManager.getAppName());
        pairArr[4] = TuplesKt.to("version_code", String.valueOf(appContextManager.getVersionCode()));
        pairArr[5] = TuplesKt.to("version_name", appContextManager.getVersionName());
        pairArr[6] = TuplesKt.to("device_platform", "android");
        pairArr[7] = TuplesKt.to("device_type", Build.MODEL);
        pairArr[8] = TuplesKt.to("device_brand", Build.BRAND);
        pairArr[9] = TuplesKt.to("os_api", String.valueOf(Build.VERSION.SDK_INT));
        String strSubstring = "";
        try {
            RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            try {
                if (RELEASE.length() > 10) {
                    strSubstring = RELEASE.substring(0, 10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = RELEASE;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.pre1.nfc.pay1.NfcPayPreloadReqBean", "gosve", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                strSubstring = RELEASE;
                pairArr[10] = TuplesKt.to("os_version", strSubstring);
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        } catch (Throwable th2) {
            th = th2;
            RELEASE = strSubstring;
        }
        pairArr[10] = TuplesKt.to("os_version", strSubstring);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public C467510IEw(NfcRouteData nfcRouteData) {
        Intrinsics.checkNotNullParameter(nfcRouteData, "nfcRouteData");
        this.LIZ = nfcRouteData;
    }
}
