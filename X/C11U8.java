package X;

import org.json.JSONObject;

/* renamed from: X.11U8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11U8 implements C11SR {
    public final /* synthetic */ C11U9 LIZ;

    @Override // X.C11SR
    public final void onFailed() {
        this.LIZ.LIZIZ.incrementAndGet();
        this.LIZ.LIZ();
    }

    public C11U8(C11U9 c11u9) {
        this.LIZ = c11u9;
    }

    @Override // X.C11SR
    public final void onRawSuccess(JSONObject jSONObject) {
        C11U9 c11u9 = this.LIZ;
        c11u9.LIZLLL = jSONObject;
        c11u9.LIZIZ.incrementAndGet();
        this.LIZ.LIZ();
    }
}
