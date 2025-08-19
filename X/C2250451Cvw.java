package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.shake.ICJShakeMotionService;
import com.bytedance.caijing.sdk.infra.base.api.shake.IShakeMotionKit;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.MotionSensitivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Cvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250451Cvw implements ICJShakeMotionService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.shake.ICJShakeMotionService
    public final IShakeMotionKit createShakeMotionKit(Context context, String identity, int i, String bpeaCert) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
        MotionConfig.Builder builder = new MotionConfig.Builder();
        builder.LIZ = identity;
        builder.LIZIZ = i;
        MotionSensitivity motionSensitivity = MotionSensitivity.EASY_10;
        Intrinsics.checkNotNullParameter(motionSensitivity, "<set-?>");
        builder.LJI = motionSensitivity;
        builder.LJIIJ = bpeaCert;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("disable", false);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builder.LJIIIIZZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        MotionConfig motionConfigLIZ = builder.LIZ(context);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C2361711HQg.LIZ.getClass();
        final IMotionDetector iMotionDetectorLIZ = C2361711HQg.LIZ(motionConfigLIZ);
        iMotionDetectorLIZ.LIZLLL(new C2361691HQe(motionSensitivity));
        iMotionDetectorLIZ.LIZJ(new C1HR4() { // from class: X.14Ry
            @Override // X.C1HR4
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C1HR4
            public final void LIZ() {
                Function0<Unit> function0 = objectRef.element;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        return new IShakeMotionKit() { // from class: X.1Cvx
            @Override // com.bytedance.caijing.sdk.infra.base.api.shake.IShakeMotionKit
            public final void stop() {
                iMotionDetectorLIZ.stop();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.caijing.sdk.infra.base.api.shake.IShakeMotionKit
            public final void start(Context context2, Function0<Unit> onTrigger) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(onTrigger, "onTrigger");
                iMotionDetectorLIZ.LIZ(context2);
                objectRef.element = onTrigger;
            }
        };
    }
}
