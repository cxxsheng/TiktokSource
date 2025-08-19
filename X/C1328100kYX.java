package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kYX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328100kYX {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        int i2 = i / 3600000;
        int i3 = (i / 60000) % 60;
        int i4 = ((i % 3600000) % 60000) / 1000;
        StringBuilder sb = new StringBuilder();
        if (i2 > 0) {
            sb.append(i2);
            sb.append("小时");
        }
        sb.append(i3);
        sb.append("分");
        sb.append(i4);
        sb.append("秒");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
