package X;

import android.net.Uri;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.12bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19831612bn {
    public static C19832712by LIZ(C19831712bo bdLynxInfo, String str) {
        boolean z;
        String string;
        Intrinsics.checkNotNullParameter(bdLynxInfo, "bdLynxInfo");
        String str2 = bdLynxInfo.LIZ;
        String str3 = bdLynxInfo.LIZIZ;
        String strLIZIZ = C1292070jcQ.LIZIZ();
        if (str2.length() == 0 && str3.length() == 0) {
            string = "bdlynx://";
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("bdlynx");
            builder.authority(str2);
            if (str3.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                builder.appendPath(str3);
            }
            if (str != null && str.length() != 0) {
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                if (StringsKt__StringsJVMKt.startsWith$default(str, separator, false, 2, null)) {
                    str = str.substring(1);
                    Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).substring(startIndex)");
                }
                builder.appendPath(str);
            }
            string = builder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "Builder().apply {\n      …\n            }.toString()");
        }
        return new C19832712by(strLIZIZ, string, new C19831712bo(str2, str3));
    }
}
