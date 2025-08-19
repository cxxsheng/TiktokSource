package X;

import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.11U9, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C11U9 {
    public final C11UZ LIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final C11UA LJ = new C11UZ() { // from class: X.11UA
        @Override // X.C11UZ
        public final void onSuccess() {
        }

        @Override // X.C11UZ
        public final void onFailed() {
            this.LIZ.LIZIZ.incrementAndGet();
            this.LIZ.LIZ();
        }

        @Override // X.C11UZ
        public final void onRawSuccess(JSONObject jSONObject) {
            C11U9 c11u9 = this.LIZ;
            c11u9.LIZJ = jSONObject;
            c11u9.LIZIZ.incrementAndGet();
            this.LIZ.LIZ();
        }
    };
    public final C11U8 LJFF = new C11U8(this);

    public abstract JSONObject LIZIZ(JSONObject jSONObject, JSONObject jSONObject2);

    public final void LIZ() {
        if (this.LIZIZ.get() != 2) {
            return;
        }
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject == null && this.LIZLLL == null) {
            return;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(jSONObject, this.LIZLLL);
        C11UZ c11uz = this.LIZ;
        if (c11uz != null) {
            c11uz.onRawSuccess(jSONObjectLIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.11UA] */
    public C11U9(C11UZ c11uz) {
        this.LIZ = c11uz;
    }
}
