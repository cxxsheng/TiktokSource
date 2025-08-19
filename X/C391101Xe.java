package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C391101Xe {
    public static final Number LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof String) {
            try {
                if (StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) ".", false, 2, (Object) null)) {
                    return Double.valueOf(Double.parseDouble((String) obj));
                }
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.plu.dit46", "tnum", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        if (!(obj instanceof Number)) {
            return null;
        }
        return (Number) obj;
    }
}
