package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.167k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207653167k {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        String distance;
        if (aweme != null && (distance = aweme.getDistance()) != null && !TextUtils.isEmpty(distance)) {
            if (!StringsKt__StringsJVMKt.equals("<1km", distance, true)) {
                if (!StringsKt__StringsJVMKt.equals(">100km", distance, true)) {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) distance, "km", 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        String strSubstring = distance.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        try {
                            float f = Float.parseFloat(strSubstring);
                            if (f > 1.0f) {
                                if (f > 1.0f && f <= 3.0f) {
                                    return "type_1_3";
                                }
                                if (f > 3.0f && f <= 5.0f) {
                                    return "type_3_5";
                                }
                                if (f > 5.0f && f <= 10.0f) {
                                    return "type_5_10";
                                }
                                if (f > 10.0f && f <= 20.0f) {
                                    return "type_10_20";
                                }
                                if (f > 20.0f) {
                                    return "type_20+";
                                }
                                return "";
                            }
                            return "type_0_1";
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.hos.aw.saa6", "gpoidis5ty", "java/lang/Exception", ProfileManager.VERSION);
                            return "type_0_1";
                        }
                    }
                    return "";
                }
                return "type_20+";
            }
            return "type_0_1";
        }
        return "";
    }
}
