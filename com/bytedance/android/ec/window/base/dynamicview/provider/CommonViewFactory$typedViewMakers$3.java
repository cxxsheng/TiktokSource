package com.bytedance.android.ec.window.base.dynamicview.provider;

import android.content.Context;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public /* synthetic */ class CommonViewFactory$typedViewMakers$3 extends FunctionReferenceImpl implements Function1<Context, SimpleDraweeView> {
    public static final CommonViewFactory$typedViewMakers$3 INSTANCE = new CommonViewFactory$typedViewMakers$3();

    public CommonViewFactory$typedViewMakers$3() {
        super(1, SimpleDraweeView.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SimpleDraweeView invoke(Context context) {
        return new SimpleDraweeView(context);
    }
}
