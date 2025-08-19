package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0D0Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0Z extends AbstractC327660Cm9<C336260D0b> implements ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;
    public final LifecycleOwner b;
    public List<String> c;
    public String d;
    public ExecuteContext e;
    public final C0D0Y f;
    public final C336250D0a g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        List<String> list = this.c;
        if (list != null) {
            for (String str : list) {
                if (Intrinsics.areEqual(str, "update_shop_cart_list")) {
                    ECLiveHybridUtil.unregisterJsEventSubscriber(str, this.f);
                } else if (Intrinsics.areEqual(str, "add_cart_fail")) {
                    ECLiveHybridUtil.unregisterJsEventSubscriber(str, this.g);
                }
            }
        }
        this.e = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0D0Y] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0D0a] */
    public C0D0Z(AnchorV4VM anchorV4VM, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.b = lifecycleOwner;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.f = new IECJsEventSubscriber() { // from class: X.0D0Y
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                ExecuteContext executeContext;
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("identifier");
                String str = this.LIZ.a.c;
                if (str != null && str.equals(strOptString)) {
                    C0D0Z c0d0z = this.LIZ;
                    c0d0z.a.C = false;
                    String str2 = c0d0z.d;
                    if (str2 != null && (executeContext = c0d0z.e) != null) {
                        AbstractC327660Cm9.LIZIZ(executeContext, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str2, params)));
                    }
                }
            }
        };
        this.g = new IECJsEventSubscriber() { // from class: X.0D0a
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String strOptString = params.optString("identifier");
                String str = this.LIZ.a.c;
                if (str != null && str.equals(strOptString)) {
                    this.LIZ.a.C = false;
                }
            }
        };
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336260D0b> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        List list = null;
        if (map == null) {
            return CheckParamResult.Companion.errorResult("params is null");
        }
        Object obj = map.get("context_result_key");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = map.get("event_name_list");
        if (TypeIntrinsics.isMutableList(obj2)) {
            list = (List) obj2;
        }
        return CheckParamResult.Companion.normalResult(new C336260D0b(str, list));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, ExecuteContext executeContext) {
        List<String> list;
        List<String> list2;
        C336260D0b c336260D0b = (C336260D0b) obj;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        String str = null;
        if (c336260D0b != null) {
            list = c336260D0b.LIZIZ;
        } else {
            list = null;
        }
        this.c = list;
        if (c336260D0b != null) {
            str = c336260D0b.LIZ;
        }
        this.d = str;
        this.e = executeContext;
        if (c336260D0b != null && (list2 = c336260D0b.LIZIZ) != null) {
            for (String str2 : list2) {
                if (Intrinsics.areEqual(str2, "update_shop_cart_list")) {
                    ECLiveHybridUtil.registerJsEventSubscriber(str2, this.f);
                } else if (Intrinsics.areEqual(str2, "add_cart_fail")) {
                    ECLiveHybridUtil.registerJsEventSubscriber(str2, this.g);
                }
            }
        }
    }
}
