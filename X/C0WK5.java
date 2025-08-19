package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WK5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WK5 extends AbstractC825440WJn {
    public final String LJIILJJIL;
    public final boolean LJIILL;
    public final String LJIILLIIL;

    @Override // X.AbstractC825440WJn
    public final int LIZLLL() {
        return 6000;
    }

    @Override // X.AbstractC825440WJn
    public final String LJFF() {
        return "sms";
    }

    @Override // X.AbstractC825440WJn
    public final int LJI() {
        return 1;
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        return "sms";
    }

    @Override // X.AbstractC825440WJn
    public final void LIZ(StringBuilder queryBuilder) {
        Intrinsics.checkNotNullParameter(queryBuilder, "queryBuilder");
        C0WJV.LIZJ(queryBuilder, Scene.SCENE_SERVICE, this.LJIILJJIL);
        C0WJV.LIZIZ(queryBuilder, this.LJIILL ? 1 : 0, "show_success_toast");
        C0WJV.LIZJ(queryBuilder, "uid", this.LJIILLIIL);
        C825650WKi c825650WKi = C825650WKi.LIZ;
        C0WJV.LIZIZ(queryBuilder, C825650WKi.LJII(), "use_dialog_size_v2");
    }

    public /* synthetic */ C0WK5(String str, int i) {
        this(null, false, (i & 4) != 0 ? null : str);
    }

    public C0WK5(String str, boolean z, String str2) {
        this.LJIILJJIL = str;
        this.LJIILL = z;
        this.LJIILLIIL = str2;
        this.LIZ = true;
    }
}
