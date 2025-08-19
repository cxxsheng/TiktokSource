package com.bytedance.android.ec.window.shop.prefetch;

import X.C597630NPi;
import android.content.Context;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.cache.view.CreateKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.cache.view.IKitViewCreator;
import com.bytedance.android.ec.hybrid.card.service.KitViewCacheService;
import com.bytedance.android.window.shop.home.ECWindowActivity;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowPreCreate4LynxCard implements Runnable {
    public static final Lazy<String> e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(136));
    public CallbackRunnable _d_p;
    public final Context a;
    public final ECWindowViewModel b;
    public final Lazy c;
    public final Lazy d;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Lazy<String> lazy = e;
        String value = lazy.getValue();
        int i = 0;
        int i2 = 1;
        if (value != null && value.length() != 0 && C597630NPi.LJIIIIZZ() != 1) {
            String value2 = lazy.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONArray jSONArrayOrNull = StringExtensionsKt.toJSONArrayOrNull(value2);
            if (jSONArrayOrNull != null) {
                int length = jSONArrayOrNull.length();
                int i3 = 0;
                while (i3 < length) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOrNull, i3);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    int iOptInt = jSONObject.optInt("item_type");
                    if (iOptInt != 0) {
                        String element = jSONObject.optString("schema");
                        if (!Intrinsics.areEqual(element, "")) {
                            if (C597630NPi.LJI() == i2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(element);
                                sb.append("&loader_name=forest");
                                element = StringBuilderCache.release(sb);
                            }
                            int iOptInt2 = jSONObject.optInt("count");
                            int i4 = 0;
                            while (i4 < iOptInt2) {
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                List list = (List) linkedHashMap.get(Integer.valueOf(iOptInt));
                                if (list != null) {
                                    str = (String) list.remove(i);
                                } else {
                                    str = null;
                                }
                                String str2 = element;
                                ECKitViewCacheParams eCKitViewCacheParamsCreateView = ((IKitViewCreator) this.c.getValue()).createView(new CreateKitViewCacheParams(this.a, element, str, CollectionsKt__CollectionsKt.emptyList(), false, null, iOptInt, false, "ec_window_lynx_card", null, 688, null));
                                if (eCKitViewCacheParamsCreateView != null) {
                                    ((KitViewCacheService) this.d.getValue()).saveKitView(this.a, "ec_window_lynx_card", eCKitViewCacheParamsCreateView.getLoadSchema(), eCKitViewCacheParamsCreateView);
                                }
                                i4++;
                                element = str2;
                                i = 0;
                            }
                            this.b.doEventAction("ec_window_use_preload", TuplesKt.to("count", String.valueOf(jSONObject.optInt("count"))), TuplesKt.to("item_type", String.valueOf(iOptInt)), TuplesKt.to("schema", element));
                        }
                    }
                    i3++;
                    i2 = 1;
                    i = 0;
                }
            }
        }
    }

    public ECWindowPreCreate4LynxCard(ECWindowActivity context, ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = context;
        this.b = viewModel;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(138));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(137));
    }
}
