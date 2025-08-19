package com.bytedance.android.ec.window.base.dynamicview.common;

import X.AbstractC616910O1m;
import X.AbstractC616920O1n;
import X.C0O1B;
import X.C0O1C;
import X.C0O1U;
import X.C0O1Z;
import X.C611810NsO;
import X.C616820O1d;
import X.InterfaceC616950O1q;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory;
import com.bytedance.android.ec.window.base.dynamicview.virtualview.UIViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowViewFactory extends DynamicViewFactory {
    public static final WindowViewFactory LIZIZ = new WindowViewFactory();
    public static final Map<String, C0O1U> LIZJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ratio_modifiable_frame_group", C616820O1d.LIZ));

    public static final class WindowViewHandler extends ViewHandler {
        public static final WindowViewHandler LIZ = new WindowViewHandler();
        public static final Set<String> LIZIZ;
        public static final Lazy LIZJ;
        public static final List<C0O1B<? extends View>> LIZLLL;

        @Override // com.bytedance.android.ec.window.base.dynamicview.common.ViewHandler
        public final List<C0O1B<? extends View>> LIZJ() {
            return LIZLLL;
        }

        static {
            C0O1C c0o1c = new C0O1C(AFLambdaS359S0000000_7.get$arr$(35));
            C0O1C c0o1c2 = new C0O1C(AFLambdaS359S0000000_7.get$arr$(34));
            C0O1C c0o1c3 = new C0O1C(AFLambdaS359S0000000_7.get$arr$(33));
            C0O1C c0o1c4 = new C0O1C(AFLambdaS368S0000000_14.get$arr$(22));
            InterfaceC616950O1q<TextView> interfaceC616950O1q = new InterfaceC616950O1q<TextView>() { // from class: X.0O1A
                @Override // X.InterfaceC616950O1q
                public final TextView LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 12.0f);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setMaxLines(1);
                    textView.setTextColor(C612510NtW.LIZJ(R.color.__res_0x7f06084d, context));
                    return textView;
                }
            };
            LIZIZ = SetsKt__SetsJVMKt.setOf("ratio_modifiable_frame_group");
            LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(125));
            LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new C0O1B[]{new C0O1B("window_product_title", c0o1c4), new C0O1B("window_product_store_entry_name", interfaceC616950O1q), new C0O1B("window_product_store_entry_img", c0o1c3), new C0O1B("window_product_price_view", c0o1c2), new C0O1B("window_product_recommend", c0o1c), new C0O1B("window_product_tags", new C0O1C(WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$1.INSTANCE)), new C0O1B("window_product_tag_wrapper", new C0O1C(WindowViewFactory$WindowViewHandler$supportedTypedViewMakers$2.INSTANCE))});
        }
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final Map<String, Function4<String, String, C0O1Z, AbstractC616910O1m, AbstractC616920O1n<?, ?>>> LIZ() {
        return WindowViewHandler.LIZ.LIZ();
    }

    static {
        Map<? extends String, ? extends Integer> idMapping = MapsKt__MapsKt.mapOf(TuplesKt.to("clickable_recommend_area", Integer.valueOf(R.id._4_d_res_0x7f0acae2)), TuplesKt.to("product_image", Integer.valueOf(R.id.y7e)), TuplesKt.to("product_image_wrapper", Integer.valueOf(R.id.y7g)), TuplesKt.to(MiPushMessage.KEY_TITLE, Integer.valueOf(R.id.y7z)), TuplesKt.to("recommend", Integer.valueOf(R.id.y7r)), TuplesKt.to("tags", Integer.valueOf(R.id.y7y)), TuplesKt.to("price_view", Integer.valueOf(R.id.y7n)), TuplesKt.to("sale_count", Integer.valueOf(R.id.y7t)), TuplesKt.to("store_entry_img", Integer.valueOf(R.id.y7w)), TuplesKt.to("store_entry_group", Integer.valueOf(R.id.store_product_card_source_wrapper)), TuplesKt.to("store_entry_name", Integer.valueOf(R.id.y7v)), TuplesKt.to("lynx_ext_module", Integer.valueOf(R.id.hb_)), TuplesKt.to("product_tag_wrapper", Integer.valueOf(R.id.g6r)));
        Intrinsics.checkNotNullParameter(idMapping, "idMapping");
        ConcurrentHashMap<String, ConcurrentHashMap<String, Integer>> concurrentHashMap = C611810NsO.LIZ;
        ConcurrentHashMap<String, Integer> concurrentHashMap2 = concurrentHashMap.get("window");
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put("window", concurrentHashMap2);
        }
        concurrentHashMap2.putAll(idMapping);
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final C0O1U LIZJ(String str) {
        return LIZJ.get(str);
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final boolean LIZLLL(String viewType) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        WindowViewHandler.LIZ.getClass();
        return ((Map) WindowViewHandler.LIZJ.getValue()).containsKey(viewType);
    }

    @Override // com.bytedance.android.ec.window.base.dynamicview.provider.DynamicViewFactory
    public final UIViewGroup<? extends ViewGroup, ?, ?, ?> LIZIZ(String viewType, String scene, String uniqueId, C0O1Z uiParam, JsonObject jsonObject, List<? extends AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams>> children, AbstractC616910O1m abstractC616910O1m) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uiParam, "uiParam");
        Intrinsics.checkNotNullParameter(children, "children");
        WindowViewHandler.LIZ.getClass();
        Function6 function6 = (Function6) ((Map) WindowViewHandler.LIZJ.getValue()).get(viewType);
        if (function6 != null) {
            return (UIViewGroup) function6.invoke(uniqueId, scene, uiParam, jsonObject, children, abstractC616910O1m);
        }
        return null;
    }
}
