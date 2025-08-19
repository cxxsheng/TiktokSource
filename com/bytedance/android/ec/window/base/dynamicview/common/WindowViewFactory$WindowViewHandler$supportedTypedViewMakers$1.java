package com.bytedance.android.ec.window.base.dynamicview.common;

import android.content.Context;
import com.bytedance.android.ec.window.base.product.widget.ECWindowTagFlowLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$1 extends FunctionReferenceImpl implements Function1<Context, ECWindowTagFlowLayout> {
    public static final WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$1 INSTANCE = new WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$1();

    public WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$1() {
        super(1, ECWindowTagFlowLayout.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ECWindowTagFlowLayout invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new ECWindowTagFlowLayout(p0);
    }
}
