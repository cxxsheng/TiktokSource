package X;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483380Iqj {
    public final Map<String, BdpAppInstanceEventListener> LIZ;

    public C483380Iqj(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = new LinkedHashMap();
    }

    public final Bundle LIZ(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpAppInstanceEventListener bdpAppInstanceEventListener = (BdpAppInstanceEventListener) ((LinkedHashMap) this.LIZ).get(event);
        if (bdpAppInstanceEventListener != null) {
            return bdpAppInstanceEventListener.onEvent(event, bundle);
        }
        return null;
    }
}
