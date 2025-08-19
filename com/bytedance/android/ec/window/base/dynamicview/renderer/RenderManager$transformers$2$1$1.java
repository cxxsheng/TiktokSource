package com.bytedance.android.ec.window.base.dynamicview.renderer;

import X.C0O0G;
import X.C0O0J;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class RenderManager$transformers$2$1$1 extends FunctionReferenceImpl implements Function1<String, C0O0J> {
    public RenderManager$transformers$2$1$1(Object obj) {
        super(1, obj, C0O0G.class, "transformRawData", "transformRawData(Ljava/lang/String;)Lcom/bytedance/android/ec/window/base/dynamicview/renderer/vo/BasicRenderCtrlData;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C0O0J invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C0O0G) this.receiver).LIZLLL(p0);
    }
}
