package X;

import com.google.gson.JsonObject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0iM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243470iM2 implements Function1<String, JsonObject> {
    public final ConcurrentHashMap<String, JsonObject> a = new ConcurrentHashMap<>();
    public final Function1<String, JsonObject> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1243470iM2(Function1<? super String, JsonObject> function1) {
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final JsonObject invoke(String str) {
        JsonObject jsonObjectInvoke = this.a.get(str);
        if (jsonObjectInvoke == null) {
            Function1<String, JsonObject> function1 = this.b;
            if (function1 != null && (jsonObjectInvoke = function1.invoke(str)) != null) {
                this.a.put(str, jsonObjectInvoke);
            } else {
                return null;
            }
        }
        return jsonObjectInvoke;
    }
}
