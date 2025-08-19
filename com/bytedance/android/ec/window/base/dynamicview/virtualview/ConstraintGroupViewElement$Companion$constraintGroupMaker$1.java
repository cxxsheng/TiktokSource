package com.bytedance.android.ec.window.base.dynamicview.virtualview;

import X.C617010O1w;
import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ConstraintGroupViewElement$Companion$constraintGroupMaker$1 extends FunctionReferenceImpl implements Function1<Context, C617010O1w> {
    public static final ConstraintGroupViewElement$Companion$constraintGroupMaker$1 INSTANCE = new ConstraintGroupViewElement$Companion$constraintGroupMaker$1();

    public ConstraintGroupViewElement$Companion$constraintGroupMaker$1() {
        super(1, C617010O1w.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C617010O1w invoke(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C617010O1w(p0);
    }
}
