package X;

import com.benchmark.strategy.nativePort.ByteBenchFeatureCenterPort;
import com.bytedance.creativex.camerakit.camera.bytebench.PreviewRatioFactor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705720RfT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTCFeatureRegisterArbiter, register, poolName: ");
        sb.append("shoot_page");
        sb.append(", data: ");
        sb.append(data);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (C2268001Dj9.LJIJI.LIZIZ()) {
            ByteBenchFeatureCenterPort.LIZ("shoot_page", data);
        }
    }

    public static void LIZ(int i, String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(featureName, i);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTCFeatureRegisterArbiter, poolName: ");
        sb.append("shoot_page");
        sb.append(", featureName: ");
        sb.append(featureName);
        sb.append(", value: ");
        sb.append(i);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        LIZLLL(jSONObject);
    }

    public static void LIZIZ(String featureName, String content) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(content, "content");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(featureName, content);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTCFeatureRegisterArbiter, poolName: ");
        sb.append("shoot_page");
        sb.append(", featureName: ");
        sb.append(featureName);
        sb.append(", value: ");
        sb.append(content);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        LIZLLL(jSONObject);
    }

    public static void LIZJ(String featureName, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(featureName, z);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BTCFeatureRegisterArbiter, poolName: ");
        sb.append("shoot_page");
        sb.append(", featureName: ");
        sb.append(featureName);
        sb.append(", value: ");
        sb.append(z);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        LIZLLL(jSONObject);
    }

    public static void LJ(int i, int i2) {
        PreviewRatioFactor previewRatioFactor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('x');
        sb.append(i2);
        LIZIZ("render_size", StringBuilderCache.release(sb));
        if (i == i2) {
            previewRatioFactor = PreviewRatioFactor.RATIO_1_1;
        } else if (i * 4 == i2 * 3) {
            previewRatioFactor = PreviewRatioFactor.RATIO_3_4;
        } else {
            previewRatioFactor = PreviewRatioFactor.RATIO_9_16;
        }
        Object btcValue = previewRatioFactor.getBtcValue();
        Intrinsics.checkNotNull(btcValue, "null cannot be cast to non-null type kotlin.Int");
        LIZ(((Integer) btcValue).intValue(), "preview_ratio");
    }
}
