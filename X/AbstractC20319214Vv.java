package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.14Vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20319214Vv<T> implements ReadOnlyProperty<AbstractC20319314Vw, T> {
    public abstract boolean LIZ();

    public abstract T LIZIZ(JSONObject jSONObject);

    public final Object LIZJ(AbstractC20319314Vw abstractC20319314Vw) {
        T tLIZIZ;
        JSONObject jSONObject;
        T tLIZIZ2;
        if (!LIZ()) {
            return LIZIZ(AbstractC20319314Vw.LIZ(abstractC20319314Vw));
        }
        JSONObject jSONObject2 = abstractC20319314Vw.LIZIZ;
        if (jSONObject2 != null && (tLIZIZ2 = LIZIZ(jSONObject2)) != null) {
            return tLIZIZ2;
        }
        synchronized (this) {
            JSONObject jSONObject3 = abstractC20319314Vw.LIZIZ;
            if (jSONObject3 == null || (tLIZIZ = LIZIZ(jSONObject3)) == null) {
                JSONObject jSONObjectLIZ = AbstractC20319314Vw.LIZ(abstractC20319314Vw);
                tLIZIZ = LIZIZ(jSONObjectLIZ);
                if (jSONObjectLIZ != null) {
                    jSONObject = new JSONObject();
                    Iterator<String> itKeys = jSONObjectLIZ.keys();
                    Intrinsics.checkExpressionValueIsNotNull(itKeys, "original.keys()");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObjectLIZ.get(next));
                    }
                } else {
                    jSONObject = null;
                }
                abstractC20319314Vw.LIZIZ = jSONObject;
            }
        }
        return tLIZIZ;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final /* bridge */ /* synthetic */ Object getValue(AbstractC20319314Vw abstractC20319314Vw, KProperty kProperty) {
        return LIZJ(abstractC20319314Vw);
    }
}
