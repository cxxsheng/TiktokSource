package X;

import org.json.JSONObject;

/* renamed from: X.0LSA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSA<T> implements C0LS9 {
    public final int a;
    public final T b;
    public JSONObject c;
    public final C0LSB<Throwable> d = new C0LSB<>(this, "errorThrowable", null);

    public final JSONObject LIZ() {
        return this.c;
    }

    @Override // X.C0LS9
    public final JSONObject getExtraJson() {
        if (LIZ() == null) {
            LIZIZ(new JSONObject());
        }
        return LIZ();
    }

    public final void LIZIZ(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public C0LSA(int i, T t2) {
        this.a = i;
        this.b = t2;
    }
}
