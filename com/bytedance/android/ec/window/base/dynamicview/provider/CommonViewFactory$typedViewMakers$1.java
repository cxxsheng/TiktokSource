package com.bytedance.android.ec.window.base.dynamicview.provider;

import android.content.Context;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public /* synthetic */ class CommonViewFactory$typedViewMakers$1 extends FunctionReferenceImpl implements Function1<Context, View> {
    public static final CommonViewFactory$typedViewMakers$1 INSTANCE = new CommonViewFactory$typedViewMakers$1();

    public CommonViewFactory$typedViewMakers$1() {
        super(1, View.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final View invoke(Context context) {
        return new View(context);
    }
}
