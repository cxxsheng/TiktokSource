package X;

import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.api.tab.ability.HomePageTopTabIndicatorType;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQV, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BQV implements C1BN7 {
    public final C1BNM a;
    public final C1BQW b;

    @Override // X.C1BN7
    public void LIZ(Bundle bundle) {
    }

    @Override // X.C1BN7
    public Integer LIZIZ() {
        return null;
    }

    @Override // X.C1BN7
    public boolean LJ() {
        return true;
    }

    @Override // X.C1BN7
    public final Class<?> LJIIJ() {
        return null;
    }

    @Override // X.C1BN7
    public void LJIILL(Bundle bundle) {
    }

    @Override // X.C1BN7
    public void LJIIZILJ() {
    }

    @Override // X.C1BN7
    public void LJIJ(Bundle bundle) {
    }

    @Override // X.C1BN7
    public final void LJIL() {
    }

    @Override // X.C1BN7
    public boolean LJJIFFI() {
        return true;
    }

    @Override // X.C1BN7
    public int LJJIJ() {
        return 0;
    }

    public void LJJJLIIL() {
    }

    public void LJJJLL(Bundle bundle) {
    }

    @Override // X.C1BN7
    public boolean isDarkMode() {
        return true;
    }

    public long LJJIJL() {
        this.b.LJJ();
        return -1L;
    }

    public final FragmentActivity LJJIJLIJ() {
        return this.b.getCurActivity();
    }

    public final Handler LJJIL() {
        return this.b.LJIIL();
    }

    public HomePageTopTabIndicatorType LJJIZ() {
        return this.b.LJIJJ();
    }

    public boolean LJJJIL() {
        this.b.LJIIJ();
        return true;
    }

    public final boolean LJJJJI() {
        return this.b.LJIIJJI();
    }

    public boolean LJJJJIZL() {
        this.b.LJIILL();
        return false;
    }

    public boolean LJJJJLI() {
        this.b.LJIIIZ();
        return false;
    }

    public void LJJJJZ() {
        this.b.LJIJI();
    }

    public void LJJJJZI() {
        this.b.LJIILJJIL();
    }

    public void LJJJLZIJ() {
        this.b.LJIJJLI();
    }

    public void LJJJZ() {
        this.b.LJIL();
    }

    @Override // X.C1BN7
    public Fragment fragment() {
        return this.b.fragment();
    }

    @Override // X.C1BN7
    public boolean l3() {
        return isDarkMode();
    }

    @Override // X.C1BN7
    public final String tabId() {
        return this.b.tabId();
    }

    @Override // X.C1BN7
    public String title() {
        return this.b.title();
    }

    public static void LJJIJIL(C1BQV c1bqv) {
        c1bqv.b.LJI(null);
    }

    @Override // X.C1BN7
    public void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        this.b.LIZ();
    }

    @Override // X.C1BN7
    public Map<String, String> LJJIJIIJI(C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return null;
    }

    public void LJJJJJ(int i) {
        this.b.LIZIZ();
    }

    public void LJJJJL(int i) {
        this.b.LJII();
    }

    public void LJJJJLL(float f) {
        this.b.LJIIZILJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1BQU] */
    public C1BQV(C1BNM tabContext) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.a = tabContext;
        this.b = C1BXN.LIZIZ.J7(tabContext, new C1BQS() { // from class: X.1BQU
            @Override // X.C1BQS
            public final void LIZ(Bundle bundle) {
                this.LIZ.LIZ(bundle);
            }

            @Override // X.C1BQS
            public final void LIZIZ(Bundle bundle) {
                this.LIZ.LJJJLL(bundle);
            }
        });
    }

    @Override // X.C1BN7
    @Deprecated(message = "已废弃，参见onEnter")
    public void LIZLLL(String str, Map map) {
        C1BKX.LIZIZ(map, str);
    }

    @Override // X.C1BN7
    @Deprecated(message = "已废弃，参见onLeave")
    public void LJIILIIL(String str, Map map) {
        C1BKX.LIZJ(map, str);
    }

    @Override // X.C1BN7
    public void LLLILZLLLI(String str, Map map) {
        C1BKX.LIZLLL(map, str);
    }

    @Override // X.C1BN7
    public void LJI(Bundle bundle, String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
    }

    @Override // X.C1BN7
    public void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
    }

    @Override // X.C1BN7
    public Map<String, String> LJLL(MainPageMobEvent mainPageMobEvent, C1BKW c1bkw) {
        return C1BKX.LIZ(mainPageMobEvent, c1bkw);
    }
}
