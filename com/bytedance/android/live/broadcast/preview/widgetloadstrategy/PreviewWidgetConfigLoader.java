package com.bytedance.android.live.broadcast.preview.widgetloadstrategy;

import X.C1441700nVl;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewWidgetConfigLoader {
    public final Lazy LIZ;
    public final Map<String, Widget> LIZIZ;

    public final Widget LIZ(String str) {
        return (Widget) ((LinkedHashMap) this.LIZIZ).get(str);
    }

    public PreviewWidgetConfigLoader(C1441700nVl previewWidgetLoadList, PreviewToolbarDataContext previewDataContext) {
        Intrinsics.checkNotNullParameter(previewWidgetLoadList, "previewWidgetLoadList");
        Intrinsics.checkNotNullParameter(previewDataContext, "previewDataContext");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(158));
        this.LIZIZ = new LinkedHashMap();
    }
}
