package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797760VBb {
    public static final String LIZ(String carrier) {
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        switch (carrier.hashCode()) {
            case -1856351708:
                if (!carrier.equals("telecom_v2")) {
                    return "";
                }
                return "天翼数字生活账号";
            case -1429363305:
                if (!carrier.equals("telecom")) {
                    return "";
                }
                return "天翼数字生活账号";
            case -1068855134:
                if (!carrier.equals("mobile")) {
                    return "";
                }
                return "中国移动";
            case -944421142:
                if (!carrier.equals("unicom_v2")) {
                    return "";
                }
                return "中国联通";
            case -840542575:
                if (!carrier.equals("unicom")) {
                    return "";
                }
                return "中国联通";
            default:
                return "";
        }
    }
}
