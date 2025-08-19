package X;

import Y.AObjectS202S0200000_41;
import android.util.SparseArray;
import com.im.platform.PlatformAbility;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.1587, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1587 implements C158B {
    public final C205110157p LIZ = new C205110157p();
    public final AnonymousClass1589 LIZIZ = new AnonymousClass1589();
    public final AnonymousClass1583 LIZLLL = new AnonymousClass1583();
    public final C158A LJI = new C158A();
    public final C158B LIZJ = PlatformAbility.LIZIZ.getInnerPush().LJIJI();
    public final AnonymousClass1588 LJ = new AnonymousClass1588();
    public final SparseArray<C158B> LJII = new SparseArray<>();
    public final C155X LJFF = new C155X();

    @Override // X.C158B
    public final Object LIZ(C155W c155w) {
        if (c155w.getMethod() == 1 && c155w.getService() == 1) {
            return this.LIZ.LIZ(c155w);
        }
        if ((c155w.getMethod() == 1 && c155w.getService() == 5) || (c155w.getMethod() == 1 && c155w.getService() == 1015)) {
            return this.LIZJ.LIZ(c155w);
        }
        if (c155w.getMethod() == 1 && c155w.getService() == 6) {
            return this.LIZIZ.LIZ(c155w);
        }
        if (c155w.getMethod() == 1 && c155w.getService() == 7) {
            return this.LIZLLL.LIZ(c155w);
        }
        if (c155w.getMethod() == 1 && c155w.getService() == 20003) {
            return this.LJ.LIZ(c155w);
        }
        if (c155w.getMethod() == 2 && c155w.getService() == 6) {
            return this.LJFF.LIZ(c155w);
        }
        if (c155w.getMethod() == 1 && c155w.getService() == 20145) {
            return AwemePaasTargetUtilsKt.call(new AObjectS202S0200000_41(this, c155w, 1));
        }
        C158B c158b = this.LJII.get(c155w.getService());
        if (c158b != null) {
            return c158b.LIZ(c155w);
        }
        return null;
    }
}
