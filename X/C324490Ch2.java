package X;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ch2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324490Ch2 extends CommonActionHandler<C0CXH> {
    public final AnchorV4VM a;
    public final boolean b;

    public C324490Ch2(AnchorV4VM viewModel, boolean z) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = z;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C0CXH> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        String str;
        Object obj;
        Map map2;
        Map map3;
        Intrinsics.checkNotNullParameter(action, "action");
        if (map == null) {
            return CheckParamResult.Companion.errorResult("params is null");
        }
        Object obj2 = map.get("slice_id");
        List list = null;
        if ((obj2 instanceof String) && (str = (String) obj2) != null && !StringsKt__StringsKt.isBlank(str)) {
            Object obj3 = action.getData().get("fields");
            if ((obj3 instanceof Map) && (map3 = (Map) obj3) != null) {
                obj = map3.get("incoming_data");
            } else {
                obj = null;
            }
            if ((obj instanceof Map) && (map2 = (Map) obj) != null && !map2.isEmpty()) {
                Object obj4 = map.get("pdp_all_slice");
                if (obj4 instanceof List) {
                    list = (List) obj4;
                }
                return CheckParamResult.Companion.normalResult(new C0CXH(str, map2, list));
            }
            return CheckParamResult.Companion.errorResult("incoming_data is nil");
        }
        return CheckParamResult.Companion.errorResult("slice_id is nil");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C0CXH c0cxh, ActionUIContext actionUIContext) {
        Map<String, ? extends Object> map;
        ?? flattenSlices;
        ISlice iSliceLIZ;
        InterfaceC330420Cqb interfaceC330420CqbMl1;
        C0CXH c0cxh2 = c0cxh;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (c0cxh2 != null && (map = c0cxh2.LIZIZ) != null) {
            List<ISlcAdapterItem> list = c0cxh2.LIZJ;
            String str = null;
            if (list != null) {
                flattenSlices = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof ISlice) {
                        flattenSlices.add(obj);
                    }
                }
            } else if (actionUIContext == null || (flattenSlices = ActionExtensionKt.getFlattenSlices(actionUIContext)) == 0) {
                return;
            }
            String str2 = c0cxh2.LIZ;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2)) && (iSliceLIZ = C320810Cb6.LIZ(str2, flattenSlices)) != null) {
                Object config = iSliceLIZ.getConfig("show_water_fall");
                if (config instanceof String) {
                    str = (String) config;
                }
                iSliceLIZ.updateData(map, 0, !C337620D5h.LIZJ(str));
                if (this.b && (interfaceC330420CqbMl1 = this.a.ml1()) != null) {
                    interfaceC330420CqbMl1.rebindGallerySlice(str2);
                }
            }
        }
    }
}
