package X;

import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ysk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892310Ysk {
    public static final InterfaceC861170Xjc LIZ(DynamicContext dynamicContext) {
        Intrinsics.checkNotNullParameter(dynamicContext, "<this>");
        return (InterfaceC861170Xjc) dynamicContext.LIZ("layout_info_director");
    }

    public static final Boolean LIZIZ(DynamicContext dynamicContext) {
        Intrinsics.checkNotNullParameter(dynamicContext, "<this>");
        return (Boolean) dynamicContext.LIZ("extra_value_need_match_width");
    }

    public static final void LIZJ(DynamicCardContext dynamicCardContext, Boolean bool) {
        Intrinsics.checkNotNullParameter(dynamicCardContext, "<this>");
        dynamicCardContext.LIZIZ(bool, "extra_value_need_match_width");
    }
}
