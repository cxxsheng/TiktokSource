package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.location.LocationException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014320cOR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, LocationException locationException) {
        boolean z;
        String str3;
        String string;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (locationException == null) {
            z = true;
            str3 = ProfileManager.VERSION;
        } else {
            z = false;
            str3 = "0";
        }
        eventMapBuilder.appendParam("success", str3);
        if (!z) {
            if (locationException != null && (string = locationException.toString()) != null) {
                if (string.length() > 100) {
                    string = string.substring(0, 100);
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                }
            } else {
                string = "undefined";
            }
            eventMapBuilder.appendParam("fail_reason", string);
        }
        eventMapBuilder.appendParam("uri", str);
        eventMapBuilder.appendParam("rule", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_scan_locate_result", eventMapBuilder.builder(), "com.bytedance.locallife.aweme.groupon.basicmodule.location.scan.ScanLocateHelper", "com.bytedance.locallife.aweme.groupon.basicmodule.location.scan.ScanLocateHelper", "mobLocateResult", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/location/LocationException;)V", "0");
    }
}
