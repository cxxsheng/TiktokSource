package com.bytedance.android.live.broadcast.preview;

import X.C062K;
import X.C068X;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import android.view.ScaleGestureDetector;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PreviewFocusScaleGestureListener implements ScaleGestureDetector.OnScaleGestureListener {
    public final Lazy a = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(15));

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        if (!C068X.LIZ()) {
            ALogger.i("PreviewFocusScaleGestureListener", "not allow zoom");
            return false;
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector detector) {
        InterfaceC1162204Zt<C062K> interfaceC1162204ZtJl1;
        float f;
        Intrinsics.checkNotNullParameter(detector, "detector");
        float scaleFactor = detector.getScaleFactor();
        double d = scaleFactor;
        if (Math.abs(d - 1.0d) < 0.03d) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ratio:");
        sb.append(scaleFactor);
        ALogger.i("PreviewFocusScaleGestureListener", StringBuilderCache.release(sb));
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) this.a.getValue();
        if (startLiveViewModel != null && (interfaceC1162204ZtJl1 = startLiveViewModel.jl1()) != null) {
            C062K value = interfaceC1162204ZtJl1.getValue();
            if (d > 1.0d) {
                f = 0.1f;
            } else {
                f = -0.1f;
            }
            C068X.LIZJ(value, f);
            interfaceC1162204ZtJl1.setValue(interfaceC1162204ZtJl1.getValue());
            return true;
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector detector) {
        String str;
        Intrinsics.checkNotNullParameter(detector, "detector");
        float scaleFactor = detector.getScaleFactor();
        HashMap map = new HashMap();
        map.put("event_page", "live_take_page");
        if (scaleFactor >= 1.0d) {
            str = "zoom_in";
        } else {
            str = "zoom_out";
        }
        map.put("zoom_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_pinch_zoom", map, new Object[0]);
        ALogger.i("PreviewFocusScaleGestureListener", "onScaleEnd");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("zoom_type", str);
        linkedHashMap.put("ratio", String.valueOf(scaleFactor));
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_CAMERA_START_ZOOM, linkedHashMap);
    }
}
