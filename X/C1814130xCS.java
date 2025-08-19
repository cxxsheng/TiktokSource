package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814130xCS {
    public static final <T extends Number> T LIZ(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        return Float.valueOf(UIUtils.dip2Px(XQContext.INSTANCE.getContextSecurity(), t2.floatValue()));
    }
}
