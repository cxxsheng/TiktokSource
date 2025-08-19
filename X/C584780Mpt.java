package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Mpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584780Mpt extends C0N07 {
    public static WeakReference<Function3<JSONObject, String, Boolean, Unit>> e;
    public static WeakReference<Function1<String, Unit>> f;
    public final String d;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C584780Mpt(C584940Mq9 mallJsbContext) {
        super(mallJsbContext);
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        this.d = "ecomSwtichTaskBannerVisible";
    }

    @Override // X.C0N07
    public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        Function1<String, Unit> function1;
        Function3<JSONObject, String, Boolean, Unit> function3;
        IHybridECSdkService hybridECSdkService;
        Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        JSONObject jSONObject = new JSONObject(params);
        String strOptString = jSONObject.optString("containerID");
        boolean z = false;
        if (jSONObject.optInt("visible", 0) == 0) {
            z = true;
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
            hybridECSdkService.switchBannerVisible(strOptString, z);
        }
        if (z) {
            WeakReference<Function3<JSONObject, String, Boolean, Unit>> weakReference = e;
            if (weakReference != null && (function3 = weakReference.get()) != null) {
                Intrinsics.checkNotNull(strOptString);
                function3.invoke(null, strOptString, Boolean.TRUE);
            }
        } else {
            WeakReference<Function1<String, Unit>> weakReference2 = f;
            if (weakReference2 != null && (function1 = weakReference2.get()) != null) {
                Intrinsics.checkNotNull(strOptString);
                function1.invoke(strOptString);
            }
        }
        return C0N07.LJFF(this);
    }
}
