package com.bytedance.android.ec.window.base.dynamicview.provider;

import X.C1057003y1;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class CommonViewFactory$typedViewMakers$6 extends FunctionReferenceImpl implements Function1<Context, C1057003y1> {
    public static final CommonViewFactory$typedViewMakers$6 INSTANCE = new CommonViewFactory$typedViewMakers$6();

    public CommonViewFactory$typedViewMakers$6() {
        super(1, C1057003y1.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C1057003y1 invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C1057003y1(p0);
    }
}
