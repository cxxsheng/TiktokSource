package com.bytedance.android.ec.window.base.dynamicview.common;

import android.content.Context;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$2 extends FunctionReferenceImpl implements Function1<Context, FrameLayout> {
    public static final WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$2 INSTANCE = new WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$2();

    public WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$2() {
        super(1, FrameLayout.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final FrameLayout invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new FrameLayout(p0);
    }
}
