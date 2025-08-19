package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.motion.IMotionDetector;
import com.bytedance.ies.motion.MotionConfig;
import com.bytedance.ies.motion.MotionSensitivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.face2face.SocialPromotionMotionKitF2fConfig;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250481Cvz extends AbstractC532601vd implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        C531701vU.LIZ("SubscribeRelationShakeMethod", BuildConfig.BUILD_TYPE);
        C2250491Cw0.LIZIZ(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        LifecycleOwner lifecycleOwner;
        InterfaceC532801vf params = (InterfaceC532801vf) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C531701vU.LIZ("SubscribeRelationShakeMethod", "handle");
        C531701vU.LIZ("F2FShakeDetectorHolder", "observeAccountChange");
        AccountProxyService.userService().addUserChangeListener(C2250491Cw0.LIZ);
        String businessId = params.getBusinessId();
        ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31(bridgeContext, 377);
        if (businessId != null) {
            HashMap<String, IMotionDetector> map = C2250491Cw0.LIZIZ;
            if (map.containsKey(businessId)) {
                C2250491Cw0.LIZIZ(businessId);
            }
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof Context) && currentActivity != 0 && (currentActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) currentActivity) != null) {
                final ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(aLambdaS862S0100000_31, (Function0<Unit>) 171);
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                MotionConfig.Builder builder = new MotionConfig.Builder();
                builder.LIZ = "social_f2f_campaign";
                builder.LIZIZ = 600;
                builder.LJIIJJI = lifecycleOwner;
                MotionSensitivity motionSensitivity = MotionSensitivity.EASY_10;
                Intrinsics.checkNotNullParameter(motionSensitivity, "<set-?>");
                builder.LJI = motionSensitivity;
                builder.LJIIJ = "bpea-social_f2f_campaigin_shake";
                String str = (String) SocialPromotionMotionKitF2fConfig.LIZ.getValue();
                if (str == null) {
                    str = "";
                }
                builder.LJIIIIZZ = str;
                MotionConfig motionConfigLIZ = builder.LIZ(applicationContext);
                C2361711HQg.LIZ.getClass();
                IMotionDetector iMotionDetectorLIZ = C2361711HQg.LIZ(motionConfigLIZ);
                iMotionDetectorLIZ.LIZLLL(new C2361691HQe(motionSensitivity));
                iMotionDetectorLIZ.LIZJ(new C1HR4() { // from class: X.1Cw2
                    @Override // X.C1HR4
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.C1HR4
                    public final void LIZ() {
                        C531701vU.LIZ("motion_kit", "trigger f2f_social_promotion");
                        aLambdaS879S0100000_48.invoke();
                    }
                });
                iMotionDetectorLIZ.LIZ(currentActivity);
                map.put(businessId, iMotionDetectorLIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("subscribeF2FShake bizID=");
                sb.append(businessId);
                C531701vU.LIZ("F2FShakeDetectorHolder", StringBuilderCache.release(sb));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC532701ve.class);
                ((InterfaceC532701ve) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                return;
            }
        }
        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC532701ve.class);
        ((InterfaceC532701ve) xBaseModelCreateXModel2).setCode(0);
        callback.onFailure(-1, "subscribe failed", (XBaseResultModel) xBaseModelCreateXModel2);
    }
}
