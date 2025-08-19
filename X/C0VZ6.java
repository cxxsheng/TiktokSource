package X;

import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.0VZ6, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VZ6<T> extends C0VZ7<T> {
    public final String LIZ;
    public final T LIZIZ;
    public final Function0<JSONObject> LIZJ;

    public abstract Object LIZIZ(String str, Object obj, JSONObject jSONObject);

    @Override // X.C0VZ7
    public final T LIZ() {
        return (T) LIZIZ(this.LIZ, this.LIZIZ, this.LIZJ.invoke());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0VZ6(String str, T t2, Function0<? extends JSONObject> function0) {
        this.LIZ = str;
        this.LIZIZ = t2;
        this.LIZJ = function0;
    }
}
