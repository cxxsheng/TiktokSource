package X;

import android.content.Context;
import com.relax.RelaxNativeEngine;
import com.relax.RelaxView;
import com.relax.relaxframework.RelaxInstance;
import com.relax.runtime.gen.GlobalEventCallback;
import com.relax.runtime.gen.GlobalEventEmitter;
import com.relax.runtime.gen.MediaQuery;
import com.relax.runtime.gen.RendererFunction;
import com.relax.uirender.UIRenderRegistry;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS151S1200000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949970aie {
    public final RelaxView LIZ;
    public final RelaxInstance LIZIZ;

    public final void LIZ(Object params, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.getGlobalEventEmitter().LIZJ(eventName, params);
    }

    public final Function0 LIZIZ(String eventName, GlobalEventCallback listener) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.getGlobalEventEmitter().LIZ(eventName, listener, null);
        return new ALambdaS151S1200000_22(this, eventName, listener, 8);
    }

    public C949970aie(Context context, C947650aeu c947650aeu) {
        RelaxNativeEngine relaxNativeEngine = new RelaxNativeEngine(context);
        Intrinsics.checkNotNull(context);
        RelaxView relaxView = new RelaxView(context, UIRenderRegistry.RenderType.LYNX_UI, c947650aeu, false, false);
        this.LIZ = relaxView;
        relaxView.bindRelaxEngine(relaxNativeEngine);
        RendererFunction rendererFunction = relaxNativeEngine.createRendererFunction();
        MediaQuery mediaQuery = relaxNativeEngine.createMediaQuery();
        GlobalEventEmitter globalEventEmitter = relaxNativeEngine.createGlobalEventEmitter();
        Intrinsics.checkNotNullExpressionValue(rendererFunction, "rendererFunction");
        Intrinsics.checkNotNullExpressionValue(mediaQuery, "mediaQuery");
        Intrinsics.checkNotNullExpressionValue(globalEventEmitter, "globalEventEmitter");
        this.LIZIZ = new RelaxInstance(rendererFunction, mediaQuery, globalEventEmitter);
        relaxView.setRelaxViewClient(new AbstractC950900ak9() { // from class: X.0aif
            @Override // X.AbstractC950900ak9
            public final void LIZ(RelaxView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.AbstractC950900ak9
            public final void LIZIZ(RelaxView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.AbstractC950900ak9
            public final void LIZJ(RelaxView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.AbstractC950900ak9
            public final void LIZLLL(RelaxView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.AbstractC950900ak9
            public final void LJFF(RelaxView view, HashMap<String, Object> timingInfo, HashMap<String, Object> updateTiming, String flag) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(timingInfo, "timingInfo");
                Intrinsics.checkNotNullParameter(updateTiming, "updateTiming");
                Intrinsics.checkNotNullParameter(flag, "flag");
            }

            @Override // X.AbstractC950900ak9
            public final void LJ(RelaxView view, HashMap<String, Object> timingInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(timingInfo, "timingInfo");
                timingInfo.containsKey("setup_timing");
            }
        });
    }
}
