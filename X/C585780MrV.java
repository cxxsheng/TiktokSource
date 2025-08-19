package X;

import android.view.View;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585780MrV extends C0N07 {
    public static WeakReference<Function1<String, Unit>> e;
    public final String d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C585780MrV(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = "ec.mall.anchor_pendant_dismiss";
    }

    public static void LJI(AnchorPendantManager anchorPendantManager, IBDXBridgeContext iBDXBridgeContext, String str) {
        Function1<String, Unit> function1;
        String str2;
        Function1<String, Unit> function12;
        if (Intrinsics.areEqual(str, "self")) {
            View engineView = iBDXBridgeContext.getEngineView();
            if (engineView != null) {
                AnchorPendant anchorPendantLJII = anchorPendantManager.LJII(engineView);
                if (anchorPendantLJII == null || (str2 = anchorPendantLJII.q) == null) {
                    str2 = "";
                }
                anchorPendantManager.LIZLLL(engineView);
                WeakReference<Function1<String, Unit>> weakReference = e;
                if (weakReference != null && (function12 = weakReference.get()) != null) {
                    function12.invoke(str2);
                    return;
                }
                return;
            }
            return;
        }
        WeakReference<Function1<String, Unit>> weakReference2 = e;
        if (weakReference2 != null && (function1 = weakReference2.get()) != null) {
            function1.invoke(str);
        }
        anchorPendantManager.LIZJ(str, true);
    }

    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        String str;
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = params.get("container_id");
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            AnchorPendantManager anchorPendantManagerSz = mallJsbContext.LIZIZ.LIZIZ.Sz(false);
            if (anchorPendantManagerSz != null) {
                LJI(anchorPendantManagerSz, bridgeContext, str);
            }
            AnchorPendantManager anchorPendantManagerSz2 = mallJsbContext.LIZIZ.LIZIZ.Sz(true);
            if (anchorPendantManagerSz2 != null) {
                LJI(anchorPendantManagerSz2, bridgeContext, str);
            }
            return C0N07.LJFF(this);
        }
        return C0N07.LIZLLL("container_id is null or empty");
    }
}
