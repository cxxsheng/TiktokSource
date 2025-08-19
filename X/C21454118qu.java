package X;

import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import org.json.JSONObject;

/* renamed from: X.18qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21454118qu extends AbstractC21459318rk {
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    @Override // X.AbstractC21459318rk
    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        ExtensionsKt.safePut(jSONObject, "is_success", Integer.valueOf(this.LIZIZ ? 1 : 0));
        ExtensionsKt.safePut(jSONObject, "has_more", Integer.valueOf(this.LIZJ ? 1 : 0));
        ExtensionsKt.safePut(jSONObject, "last_ad_index", Integer.valueOf(this.LIZLLL));
        ExtensionsKt.safePut(jSONObject, "is_load_more", Integer.valueOf(this.LJ ? 1 : 0));
        ExtensionsKt.safePut(jSONObject, "ad_count", Integer.valueOf(this.LJFF));
        return jSONObject;
    }

    public C21454118qu(boolean z, boolean z2, int i, boolean z3, int i2) {
        super("onAdRequestResult");
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = z3;
        this.LJFF = i2;
    }
}
