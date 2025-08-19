package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ITk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471290ITk {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static String LIZJ = "分";
    public static String LIZLLL = "秒";

    public static String LIZ(int i, String format) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(format, "format");
        if (!Intrinsics.areEqual(format, LIZ)) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) format, new String[]{"mm"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() <= 1) {
                    str = "";
                } else {
                    str = (String) listSplit$default.get(0);
                }
                if (listSplit$default.size() > 1) {
                    str2 = (String) listSplit$default.get(1);
                } else {
                    str2 = (String) listSplit$default.get(0);
                }
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"ss"}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() <= 1) {
                    str3 = "";
                } else {
                    str3 = (String) listSplit$default2.get(0);
                }
                if (listSplit$default2.size() > 1) {
                    str4 = (String) listSplit$default2.get(1);
                } else {
                    str4 = (String) listSplit$default2.get(0);
                }
                LIZ = format;
                LIZIZ = str;
                LIZJ = str3;
                LIZLLL = str4;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.uti.cou15", "refstr2", "java/lang/Throwable", ProfileManager.VERSION);
                LIZ = "";
                LIZIZ = "";
                LIZJ = "分";
                LIZLLL = "秒";
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i == 60) {
            sb.append(i);
            sb.append(LIZLLL);
        } else {
            int i2 = i / 60;
            if (i2 >= 0) {
                sb.append(LIZIZ);
                sb.append(i2);
                sb.append(LIZJ);
            }
            sb.append(i % 60);
            sb.append(LIZLLL);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
