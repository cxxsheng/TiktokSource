package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.020O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020O {
    public static final boolean LIZ(String str) {
        if (str != null) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                if (listSplit$default == null || listSplit$default.isEmpty()) {
                    return false;
                }
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                int i = Integer.parseInt((String) listSplit$default2.get(0));
                int i2 = Integer.parseInt((String) listSplit$default2.get(1));
                List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                int i3 = Integer.parseInt((String) listSplit$default3.get(0));
                int i4 = Integer.parseInt((String) listSplit$default3.get(1));
                Calendar calendar = Calendar.getInstance();
                Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
                int i5 = calendar.get(11);
                int i6 = calendar.get(12);
                if (i5 < i || ((i5 == i && i6 < i2) || i5 > i3)) {
                    return false;
                }
                if (i5 == i3 && i6 > i4) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.ex.fee258", "hitfrecon10", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
