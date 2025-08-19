package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.062u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15861062u extends ScaleGestureDetector {
    @Override // android.view.ScaleGestureDetector
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.onTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15861062u(Context context, final InterfaceC639450Ovs interfaceC639450Ovs, final DataCenter dataCenter) {
        super(context, new ScaleGestureDetector.OnScaleGestureListener(interfaceC639450Ovs, dataCenter) { // from class: X.063X
            public final InterfaceC639450Ovs a;
            public final DataCenter b;

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                float f;
                Intrinsics.checkNotNullParameter(detector, "detector");
                double scaleFactor = detector.getScaleFactor();
                if (Math.abs(scaleFactor - 1.0d) < 0.03d) {
                    return false;
                }
                if (scaleFactor > 1.0d) {
                    f = 0.1f;
                } else {
                    f = -0.1f;
                }
                C062K c062k = (C062K) this.b.get("cmd_anchor_broadcast_start_zoom", (String) new C062K());
                Intrinsics.checkNotNull(c062k);
                C068X.LIZJ(c062k, f);
                this.b.lambda$put$1("cmd_anchor_broadcast_start_zoom", c062k);
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                C15873063g status;
                int iIntValue;
                Intrinsics.checkNotNullParameter(detector, "detector");
                InterfaceC639450Ovs interfaceC639450Ovs2 = this.a;
                if (interfaceC639450Ovs2 == null || (status = interfaceC639450Ovs2.getStatus()) == null || !status.LIZ()) {
                    return false;
                }
                Integer num = (Integer) this.b.get("data_link_state", (String) 0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue > 0) {
                    ALogger.i("LiveFocusScaleGestureListener", "link state not allow scale");
                    return false;
                }
                if (C068X.LIZ()) {
                    return true;
                }
                ALogger.i("LiveFocusScaleGestureListener", "not allow zoom");
                return false;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                String str;
                Intrinsics.checkNotNullParameter(detector, "detector");
                float scaleFactor = detector.getScaleFactor();
                HashMap map = new HashMap();
                map.put("event_page", "live_take_detail");
                if (scaleFactor >= 1.0d) {
                    str = "zoom_in";
                } else {
                    str = "zoom_out";
                }
                map.put("zoom_type", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_pinch_zoom", map, Room.class);
                ALogger.i("LiveFocusScaleGestureListener", "onScaleEnd");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("zoom_type", str);
                linkedHashMap.put("ratio", String.valueOf(scaleFactor));
                NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_CAMERA_START_ZOOM, linkedHashMap);
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = interfaceC639450Ovs;
                this.b = dataCenter;
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }
}
