package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;

/* renamed from: X.0NkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606900NkT {
    public static WindowLayoutType LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return WindowLayoutType.SINGLECOLUMN;
            }
            if (num.intValue() == 2) {
                return WindowLayoutType.DOUBLECOLUMN;
            }
            return null;
        }
        return null;
    }
}
