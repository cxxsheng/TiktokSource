package X;

import X.C1FS1;
import android.content.Context;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomTrackEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FS0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FS0 {
    public final FpsTracer LIZ;
    public boolean LIZIZ;

    public C1FS0(final Context context, final ShoppingGuideViewModel shoppingGuideViewModel, final Map extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        FpsTracer fpsTracer = new FpsTracer("ec_perf_duration_shopping_guide_ai_bot_fps");
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.util.FpsMonitor$fpsTracer$1$1
            public final /* synthetic */ String LIZ = "ec_perf_duration_shopping_guide_ai_bot_fps";

            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(final double d) {
                final String str = this.LIZ;
                final Map<String, Object> map = extraParams;
                final ShoppingGuideViewModel shoppingGuideViewModel2 = shoppingGuideViewModel;
                final Context context2 = context;
                C1FS1.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.util.FpsMonitor$fpsTracer$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String str2 = str;
                        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
                        mutableMap.put("FPS", Double.valueOf(d));
                        new EcomTrackEvent(str2, mutableMap, null).LIZJ(shoppingGuideViewModel2, null, null);
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        this.LIZ = fpsTracer;
    }
}
