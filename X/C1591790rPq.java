package X;

import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent;
import com.bytedance.android.livesdk.interactivity.service.monitor.UploadMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591790rPq {
    public final EventName LIZ;
    public final UploadMode LIZIZ;
    public final long LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final Map<String, String> LJFF;
    public final List<String> LJI;
    public final List<String> LJII;
    public final List<AbstractC1591800rPr> LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final MonitorEvent LJFF() {
        MonitorEvent monitorEvent = new MonitorEvent(this.LIZ, this.LIZIZ, this.LIZJ);
        ((ArrayList) monitorEvent.LIZLLL).addAll(this.LIZLLL);
        ((ArrayList) monitorEvent.LJIIIIZZ).addAll(this.LJIIIIZZ);
        for (Map.Entry entry : ((LinkedHashMap) this.LJFF).entrySet()) {
            String str = (String) entry.getValue();
            if (str != null) {
                monitorEvent.LJFF.put(entry.getKey(), new C1591840rPv((String) entry.getKey(), str));
            }
        }
        return monitorEvent;
    }

    public final void LIZ(AbstractC1591800rPr alarm) {
        Intrinsics.checkNotNullParameter(alarm, "alarm");
        ((ArrayList) this.LJIIIIZZ).add(alarm);
    }

    public /* synthetic */ C1591790rPq(EventName eventName, UploadMode uploadMode) {
        this(eventName, uploadMode, 0L);
    }

    public final void LIZIZ(String nodeName, boolean z) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        if (((ArrayList) this.LJII).contains(nodeName)) {
            return;
        }
        ((ArrayList) this.LJII).add(nodeName);
        if (z) {
            ((ArrayList) this.LIZLLL).add(nodeName);
        }
    }

    public final void LIZLLL(String indiName, boolean z) {
        Intrinsics.checkNotNullParameter(indiName, "indiName");
        if (((ArrayList) this.LJI).contains(indiName)) {
            return;
        }
        ((ArrayList) this.LJI).add(indiName);
        if (z) {
            ((ArrayList) this.LIZLLL).add(indiName);
        }
    }

    public final void LJ(String itemName, boolean z) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        if (((ArrayList) this.LJ).contains(itemName)) {
            return;
        }
        ((ArrayList) this.LJ).add(itemName);
        if (z) {
            ((ArrayList) this.LIZLLL).add(itemName);
        }
    }

    public final void LIZJ(String descName, String str, boolean z) {
        Intrinsics.checkNotNullParameter(descName, "descName");
        if (this.LJFF.containsKey(descName)) {
            return;
        }
        this.LJFF.put(descName, str);
        if (z) {
            ((ArrayList) this.LIZLLL).add(descName);
        }
    }

    public C1591790rPq(EventName eventName, UploadMode uploadMode, long j) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(uploadMode, "uploadMode");
        this.LIZ = eventName;
        this.LIZIZ = uploadMode;
        this.LIZJ = j;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new LinkedHashMap();
        this.LJI = new ArrayList();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
    }
}
