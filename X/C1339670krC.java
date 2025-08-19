package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0krC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339670krC {
    public static final String LIZ(Boolean bool, Integer num, Integer num2) {
        if (num == null) {
            return "";
        }
        if (num.intValue() == 14) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return "pic_xiangsu_mv";
            }
            if (num2 != null && num2.intValue() == 1) {
                return "music_mv";
            }
            return "xiangsu_mv";
        }
        return "jianying_mv";
    }
}
