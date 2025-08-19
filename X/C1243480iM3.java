package X;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0iM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243480iM3 implements Function0<JsonObject> {
    public JsonObject a;
    public boolean b;
    public final Function0<JsonObject> c;

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final JsonObject invoke() {
        if (!this.b) {
            this.a = this.c.invoke();
            this.b = true;
        }
        return this.a;
    }

    public C1243480iM3(Function0<JsonObject> function0) {
        this.c = function0;
    }
}
