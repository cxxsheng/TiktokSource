package X;

import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent;
import java.util.Map;

/* renamed from: X.0rPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1591830rPu {
    void LIZ(long j);

    void LIZIZ(MonitorEvent monitorEvent);

    boolean LIZJ(EventName eventName, String str, String str2);

    void LIZLLL();

    void LJ(EventName eventName, Map<String, String> map);

    void onDescFieldEvent(EventName eventName, String str, String str2);

    void onIndicatorUpdateEvent(EventName eventName, String str, long j, long j2);

    void onValueNodeEvent(EventName eventName, String str, long j);
}
