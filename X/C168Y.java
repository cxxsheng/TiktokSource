package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.168Y, reason: invalid class name */
/* loaded from: classes38.dex */
public class C168Y implements InterfaceC207680168l {
    public final String LIZ;
    public final EventMapBuilder LIZIZ;
    public final JSONObject LIZJ;
    public final Map<String, String> LIZLLL;

    @Override // X.InterfaceC207680168l
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.InterfaceC207680168l
    public final JSONObject toJson() {
        EventMapBuilder eventMapBuilder = this.LIZIZ;
        if (eventMapBuilder != null) {
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            if (mapBuilder == null) {
                mapBuilder = MapsKt__MapsKt.emptyMap();
            }
            return new JSONObject(mapBuilder);
        }
        Map<String, String> map = this.LIZLLL;
        if (map != null) {
            return new JSONObject(map);
        }
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null) {
            return jSONObject;
        }
        return new JSONObject();
    }

    @Override // X.InterfaceC207680168l
    public final void put(Object obj) throws JSONException {
        if (obj == null) {
            return;
        }
        put("suffix", obj);
    }

    public C168Y(String mEvent) {
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        this.LIZ = mEvent;
        this.LIZJ = new JSONObject();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C168Y(String event, Map<String, String> builder) {
        this(event);
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = builder;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C168Y(String event, JSONObject builder) {
        this(event);
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZJ = builder;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C168Y(String event, EventMapBuilder builder) {
        this(event);
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZIZ = builder;
    }

    @Override // X.InterfaceC207680168l
    public final void put(String name, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        EventMapBuilder eventMapBuilder = this.LIZIZ;
        if (eventMapBuilder != null) {
            eventMapBuilder.appendParam(name, obj);
            return;
        }
        Map<String, String> map = this.LIZLLL;
        if (map != null) {
            map.put(name, String.valueOf(obj));
            return;
        }
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null) {
            return;
        }
        jSONObject.put(name, obj);
    }
}
