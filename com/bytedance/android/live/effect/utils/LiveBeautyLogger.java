package com.bytedance.android.live.effect.utils;

import X.C1425000n4p;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveBeautyLogger {
    public static Disposable LIZ;
    public static boolean LIZIZ;

    public static void LIZJ() {
        Disposable disposable;
        if (LiveEffectSettings.LIVE_ENABLE_STICKER_BEAUTY_TEMPLATE.getValue().booleanValue() && (disposable = LIZ) != null && !disposable.isDisposed()) {
            disposable.dispose();
            LIZ = null;
        }
    }

    public static void LIZIZ(final String eventPage, final String modelName, final String modelId) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        LIZJ();
        LIZ = Observable.timer(30L, TimeUnit.SECONDS).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.effect.utils.LiveBeautyLogger$sendBeautyModelSelectValidUse$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                HashMap map = new HashMap();
                map.put("live_type", "video_live");
                map.put("model_name", modelName);
                map.put("model_id", modelId);
                C1425000n4p.LIZIZ("livesdk_beauty_model_effective_use", eventPage, map);
                return Unit.INSTANCE;
            }
        }, 369), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(81), 369));
    }

    public static void LIZ(String eventPage, String modelName, String modelId, String actionType) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("model_name", modelName);
        map.put("model_id", modelId);
        map.put("action_type", actionType);
        C1425000n4p.LIZIZ("livesdk_beauty_model_popup_window_click", eventPage, map);
    }
}
