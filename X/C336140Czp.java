package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Czp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336140Czp extends AbstractC327660Cm9<C336230Czy> implements ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public C336140Czp(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336230Czy> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        Number number;
        Number number2;
        Intrinsics.checkNotNullParameter(action, "action");
        String str2 = null;
        if (map == null) {
            return CheckParamResult.Companion.errorResult("params is null");
        }
        Object obj = map.get("end_x");
        if ((obj instanceof Number) && (number2 = (Number) obj) != null) {
            numValueOf = Integer.valueOf(number2.intValue());
        } else {
            numValueOf = null;
        }
        Object obj2 = map.get("end_y");
        if ((obj2 instanceof Number) && (number = (Number) obj2) != null) {
            numValueOf2 = Integer.valueOf(number.intValue());
        } else {
            numValueOf2 = null;
        }
        boolean z = map.get("slice_id") instanceof String;
        Object obj3 = map.get("slice_key");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        Object obj4 = map.get("add_cart_cover");
        if (obj4 instanceof String) {
            str2 = (String) obj4;
        }
        return CheckParamResult.Companion.normalResult(new C336230Czy(str, numValueOf, numValueOf2, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[PHI: r5
      0x004b: PHI (r5v6 android.view.View) = (r5v3 android.view.View), (r5v7 android.view.View) binds: [B:22:0x0049, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r16, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r17, java.lang.Object r18, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r19, com.bytedance.android.ecom.arch.slice.action.ExecuteContext r20) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C336140Czp.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, com.bytedance.android.ecom.arch.slice.action.ExecuteContext):void");
    }
}
