package X;

import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DUZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUZ {
    public static final Integer LIZ(String str) {
        boolean z;
        Object objCreateFailure;
        int iIntValue;
        int iIntValue2;
        float fFloatValue;
        Object objCreateFailure2;
        Float floatOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        boolean z2 = true;
        Object obj = null;
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "rgba", false, 2, null)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int iIntValue3 = 0;
            List list = CollectionsKt___CollectionsKt.toList(StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "rgba(", "", false, 4, (Object) null), ")", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            if (str2 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue = intOrNull3.intValue();
            } else {
                iIntValue = 0;
            }
            String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 1);
            if (str3 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = 0;
            }
            String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 2);
            if (str4 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
                iIntValue3 = intOrNull.intValue();
            }
            String str5 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 3);
            if (str5 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str5)) != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            try {
                objCreateFailure2 = Integer.valueOf(Color.argb((int) (255 * fFloatValue), iIntValue, iIntValue2, iIntValue3));
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ext5.vie30", "safpacol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            return (Integer) obj;
        }
        if (str == null || !StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
            z2 = false;
        }
        if (!z2) {
            return null;
        }
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.ext5.vie30", "safpacol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }
}
