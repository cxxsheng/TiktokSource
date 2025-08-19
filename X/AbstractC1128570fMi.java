package X;

import android.app.Activity;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant.core.FloatLayerService;
import com.ss.android.ugc.pendant.core.FloatLayerServiceImpl;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1128570fMi implements InterfaceC1129150fNe {
    public C1129130fNc a;
    public final C1128630fMo b = new InterfaceC1129220fNl() { // from class: X.0fMo
        @Override // X.InterfaceC1129220fNl
        public final void LIZ() {
        }

        @Override // X.InterfaceC1129220fNl
        public final void LIZIZ(C1128120fLz viewHolder, Pair finalPos, Function1 function) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(finalPos, "finalPos");
            Intrinsics.checkNotNullParameter(function, "function");
        }

        @Override // X.InterfaceC1129220fNl
        public final boolean LIZJ(C1128120fLz viewHolder, boolean z) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            return this.LIZ.LLLLLLIL(viewHolder, z);
        }
    };

    @Override // X.InterfaceC1129150fNe
    public void LJJLIIJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // X.InterfaceC1129150fNe
    public void LLLFF(C1128120fLz viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // X.InterfaceC1129150fNe
    public void LLLLL(C1128120fLz viewHolder, MotionEvent event) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public boolean LLLLLLIL(C1128120fLz viewHolder, boolean z) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return false;
    }

    @Override // X.InterfaceC1129150fNe
    public void onDestroy() {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
        C1129130fNc c1129130fNc2 = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c1129130fNc2 != null) {
            try {
                linkedHashMap.put("pendant_name", c1129130fNc2.LIZIZ.getName());
                c1129130fNc2.LIZIZ.getType();
                linkedHashMap.put("pendant_type", "pendant");
                c1129130fNc2.LIZIZ.getExtra();
                linkedHashMap.put("pendant_extra", "null");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ba.ev.pen12", "gflj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        C1121410fBA.LIZ("ug_pendant_destroy", linkedHashMap);
    }

    @Override // X.InterfaceC1129150fNe
    public void LLLIIL(C1129130fNc info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = info;
    }

    @Override // X.InterfaceC1129150fNe
    public void LLIFFJFJJ(C1128120fLz viewHolder) {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        FloatLayerService floatLayerServiceLJI;
        InterfaceC1129060fNV interfaceC1129060fNV2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecycle ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV2 = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
        C1129130fNc c1129130fNc2 = this.a;
        if (c1129130fNc2 != null && (interfaceC1129060fNV = c1129130fNc2.LIZIZ) != null && (floatLayerServiceLJI = FloatLayerServiceImpl.LJI()) != null) {
            interfaceC1129060fNV.getType();
            floatLayerServiceLJI.LIZJ("pendant", interfaceC1129060fNV.getName());
        }
    }

    @Override // X.InterfaceC1129150fNe
    public void LJJIJL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder) {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
        C1128630fMo consumer = this.b;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        viewHolder.LIZLLL = consumer;
    }

    @Override // X.InterfaceC1129150fNe
    public void LJJJZ(Activity activity, C1128120fLz viewHolder) {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDestroy ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1129150fNe
    public void LJJLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReShow ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1129150fNe
    public void LLLLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> hideCallback) {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(hideCallback, "hideCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHide ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1129150fNe
    public void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        String name;
        InterfaceC1129060fNV interfaceC1129060fNV;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShow ");
        C1129130fNc c1129130fNc = this.a;
        if (c1129130fNc != null && (interfaceC1129060fNV = c1129130fNc.LIZIZ) != null) {
            name = interfaceC1129060fNV.getName();
        } else {
            name = null;
        }
        sb.append(name);
        C1102220egD.LIZJ("BaseFloatLayer", StringBuilderCache.release(sb));
    }
}
