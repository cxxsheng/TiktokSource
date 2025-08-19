package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0D00, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D00 extends AbstractC327660Cm9<C0D01> implements ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;
    public final LifecycleOwner b;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LIZLLL(Map<String, Object> resultKey) {
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        JSONObject jSONObjectLIZLLL = C600502Fs.LIZLLL(resultKey);
        InterfaceC336240Czz interfaceC336240Czz = this.a.T1;
        if (interfaceC336240Czz != null) {
            interfaceC336240Czz.LIZJ("edit_cart_combo_num", jSONObjectLIZLLL);
        }
        C0D03 c0d03 = this.a.b2;
        if (c0d03 != null) {
            c0d03.LIZJ("edit_cart_combo_num", jSONObjectLIZLLL);
        }
    }

    public C0D00(AnchorV4VM anchorV4VM, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.b = lifecycleOwner;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C0D01> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        Map map2 = null;
        if (map == null) {
            return CheckParamResult.Companion.errorResult("params is null");
        }
        Object obj = map.get("add_cart_params");
        if (obj instanceof Map) {
            map2 = (Map) obj;
        }
        return CheckParamResult.Companion.normalResult(new C0D01(map2));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, ExecuteContext executeContext) {
        Map<String, Object> map;
        String str;
        String str2;
        List<ISlice> slices;
        ISlice iSlice;
        Map<String, Object> data;
        Object obj2;
        String string;
        Double doubleOrNull;
        int iDoubleValue;
        C0D01 c0d01 = (C0D01) obj;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.a.C) {
            CJPayKotlinExtensionsKt.postDelaySafely(actionContext.getActivity(), new ALambdaS838S0100000_7(this, 1006), 1500L);
            return;
        }
        if (c0d01 == null || (map = c0d01.LIZ) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        Object obj3 = ((LinkedHashMap) this.a.B).get(linkedHashMap.get("product_id"));
        if (obj3 != null) {
            linkedHashMap.put("cart_id", obj3);
        }
        if (Intrinsics.areEqual(linkedHashMap.get("need_sku"), Boolean.FALSE)) {
            this.a.C = true;
        }
        String str3 = this.a.c;
        if (str3 != null) {
            linkedHashMap.put("target", str3);
        }
        Object obj4 = linkedHashMap.get("action_type");
        String productId = null;
        SliceGroup sliceGroup = null;
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, "sub")) {
            Map<String, Object> map2 = this.a.z;
            Object obj5 = linkedHashMap.get("product_id");
            if (obj5 instanceof String) {
                str2 = (String) obj5;
            } else {
                str2 = null;
            }
            if ((!map2.isEmpty()) && map2.containsKey(str2)) {
                Object obj6 = ((LinkedHashMap) map2).get(str2);
                if (obj6 instanceof SliceGroup) {
                    sliceGroup = (SliceGroup) obj6;
                }
                if (sliceGroup != null && (slices = sliceGroup.getSlices()) != null && (iSlice = (ISlice) CollectionsKt___CollectionsKt.getOrNull(slices, 0)) != null && (data = iSlice.getData()) != null && (obj2 = data.get("combo_num")) != null && (string = obj2.toString()) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string)) != null && (iDoubleValue = ((int) doubleOrNull.doubleValue()) - 1) >= 0) {
                    linkedHashMap.put("combo_num", Integer.valueOf(iDoubleValue));
                    LIZLLL(linkedHashMap);
                    return;
                } else {
                    this.a.C = false;
                    return;
                }
            }
            CommonMeta commonMetaBl1 = this.a.bl1();
            if (commonMetaBl1 != null) {
                productId = commonMetaBl1.getProductId();
            }
            if (!TextUtils.equals(str2, productId)) {
                return;
            }
            this.a.Xl1(new ALambdaS480S0200000_7(this, (C0D00) linkedHashMap, (Map<String, Object>) 167));
            return;
        }
        LIZLLL(linkedHashMap);
    }
}
