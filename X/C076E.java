package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076E, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076E {
    public final Room LIZ;
    public final DataCenter LIZIZ;
    public final Map<String, Object> LIZJ = new LinkedHashMap();

    public C076E(Room room, DataCenter dataCenter) {
        this.LIZ = room;
        this.LIZIZ = dataCenter;
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LIZJ.put(key, obj);
        }
    }
}
