package X;

import Y.AConsumerS95S0100000_7;
import Y.AOSubscribeS760S0100000_7;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS230S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327790CmM extends AbstractC327660Cm9<C327800CmN> {
    public final AnchorV4VM a;

    public C327790CmM(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C327800CmN> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Map map2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (map != null) {
            String strLJIILL = C0DZ4.LJIILL(map.get("url_path"));
            Boolean boolValueOf = Boolean.valueOf(ExtensionsKt.asBoolean(map.get("use_post")));
            Object obj = map.get("params");
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                map2 = null;
            }
            C327800CmN c327800CmN = new C327800CmN(strLJIILL, boolValueOf, map2);
            String strLIZIZ = c327800CmN.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                return CheckParamResult.Companion.normalResult(c327800CmN);
            }
        }
        return CheckParamResult.Companion.errorResult("url_path is nil");
    }

    @Override // X.AbstractC327660Cm9, com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, Object obj, ActionUIContext actionUIContext, ExecuteContext executeContext) {
        C327800CmN c327800CmN = (C327800CmN) obj;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (c327800CmN != null) {
            Observable.create(new AOSubscribeS760S0100000_7(c327800CmN, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS230S0300000_7(executeContext, this, actionUIContext, 37), 98), new AConsumerS95S0100000_7(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.slice.action.PDPFetchActionHandler$onHandle$1$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FetchDataActionHandler ");
                    sb.append(th);
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 98));
        }
    }
}
