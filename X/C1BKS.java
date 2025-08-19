package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutServiceImpl;
import com.bytedance.ies.ugc.aweme.hangout.service.IHangoutService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BKS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BKS implements C1BKT {
    public static final C1BKS b = new C1BKS();
    public final /* synthetic */ C1BKT a;

    @Override // X.C1BKT
    public final void LIZ(Activity activity) {
        this.a.LIZ(activity);
    }

    @Override // X.C1BKT
    public final boolean LIZJ(String str) {
        return this.a.LIZJ(str);
    }

    @Override // X.C1BKT
    public final boolean LIZLLL(String enterFrom, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.a.LIZLLL(enterFrom, jSONObject);
    }

    @Override // X.C1BKT
    public final void LJI() {
        this.a.LJI();
    }

    @Override // X.C1BKT
    public final void LJIIIIZZ(Integer num, String str) {
        this.a.LJIIIIZZ(num, str);
    }

    @Override // X.C1BKT
    public final void LJIIIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.a.LJIIIZ(bundle);
    }

    @Override // X.C1BKT
    public final C11IY LJIIJ() {
        return this.a.LJIIJ();
    }

    @Override // X.C1BKT
    public final boolean LJIIJJI() {
        return this.a.LJIIJJI();
    }

    public C1BKS() {
        IHangoutService iHangoutServiceLIZIZ = HangoutServiceImpl.LIZIZ();
        Intrinsics.checkNotNull(iHangoutServiceLIZIZ);
        this.a = iHangoutServiceLIZIZ.LJJI();
    }
}
