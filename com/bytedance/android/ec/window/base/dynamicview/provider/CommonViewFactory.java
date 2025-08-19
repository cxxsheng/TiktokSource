package com.bytedance.android.ec.window.base.dynamicview.provider;

import X.AbstractC616910O1m;
import X.AbstractC616920O1n;
import X.C0O1B;
import X.C0O1C;
import X.C0O1K;
import X.C0O1U;
import X.C0O1Z;
import X.C616790O1a;
import X.C616810O1c;
import X.C616820O1d;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.window.base.dynamicview.common.ViewHandler;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonViewFactory extends DynamicViewFactory {
    public static final CommonViewFactory LIZIZ = new CommonViewFactory();
    public static final Map<String, C0O1U> LIZJ;
    public static final List<C0O1B<? extends View>> LIZLLL;
    public static final Set<String> LJ;

    public static final class CommonViewHandler extends ViewHandler {
        public static final CommonViewHandler LIZ = new CommonViewHandler();
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(126));

        @Override // com.bytedance.android.ec.window.base.dynamicview.common.ViewHandler
        public final List<C0O1B<? extends View>> LIZJ() {
            return CommonViewFactory.LIZLLL;
        }
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final Map<String, Function4<String, String, C0O1Z, AbstractC616910O1m, AbstractC616920O1n<?, ?>>> LIZ() {
        return CommonViewHandler.LIZ.LIZ();
    }

    static {
        C0O1K c0o1k = C616790O1a.LIZ;
        LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("constraint_group", C616810O1c.LIZ), TuplesKt.to("linear_group", C616790O1a.LIZ), TuplesKt.to("frame_group", C616820O1d.LIZ));
        LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new C0O1B[]{new C0O1B("", new C0O1C(CommonViewFactory$typedViewMakers$1.INSTANCE)), new C0O1B("text", new C0O1C(CommonViewFactory$typedViewMakers$2.INSTANCE)), new C0O1B("image", new C0O1C(CommonViewFactory$typedViewMakers$3.INSTANCE)), new C0O1B("expander", new C0O1C(CommonViewFactory$typedViewMakers$4.INSTANCE)), new C0O1B("gradient", new C0O1C(CommonViewFactory$typedViewMakers$5.INSTANCE)), new C0O1B("dynamic_view", new C0O1C(CommonViewFactory$typedViewMakers$6.INSTANCE))});
        LJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"constraint_group", "linear_group", "frame_group"});
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final C0O1U LIZJ(String str) {
        return LIZJ.get(str);
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final boolean LIZLLL(String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        CommonViewHandler.LIZ.getClass();
        return ((Map) CommonViewHandler.LIZIZ.getValue()).containsKey(viewType);
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final UIViewGroup<? extends ViewGroup, ?, ?, ?> LIZIZ(String viewType, String scene, String uniqueId, C0O1Z uiParam, JsonObject jsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> children, AbstractC616910O1m abstractC616910O1m) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(children, "children");
        CommonViewHandler.LIZ.getClass();
        Function6 function6 = (Function6) ((Map) CommonViewHandler.LIZIZ.getValue()).get(viewType);
        if (function6 != null) {
            return (UIViewGroup) function6.invoke(uniqueId, scene, uiParam, jsonObject, children, abstractC616910O1m);
        }
        return null;
    }
}
