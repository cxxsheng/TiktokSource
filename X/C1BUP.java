package X;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BUP, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BUP implements C1BN7, InterfaceC2307941FFl {
    public final C1BNM a;
    public final C1BUQ b;

    @Override // X.C1BN7
    public final Integer LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC2308071FFy
    public void LJIIIZ(int i, Throwable th, String str, boolean z) {
    }

    @Override // X.C1BN7
    public void LJIIZILJ() {
    }

    @Override // X.InterfaceC2307941FFl
    public boolean LJIJJLI() {
        return true;
    }

    @Override // X.C1BN7
    public final void LJIL() {
    }

    @Override // X.C1BN7
    public final boolean LJJIFFI() {
        return true;
    }

    @Override // X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
    }

    @Override // X.InterfaceC2307941FFl
    public boolean LJJIIZI() {
        return false;
    }

    @Override // X.C1BN7
    public int LJJIJ() {
        return 0;
    }

    public void LJJJJIZL() {
    }

    public void LJJJJJ(C1BMZ c1bmz) {
    }

    public void LJJJJL(Bundle bundle) {
    }

    public int LJJJJZI() {
        return 0;
    }

    @Override // X.InterfaceC2307941FFl
    public final boolean LIZJ() {
        this.b.LIZJ();
        return false;
    }

    @Override // X.C1BN7
    public boolean LJ() {
        return this.b.LJ();
    }

    @Override // X.InterfaceC2307941FFl
    public Double LJIIIIZZ() {
        this.b.LJIIIIZZ();
        return null;
    }

    @Override // X.C1BN7
    public final Class<?> LJIIJ() {
        return this.b.LJIIJ();
    }

    @Override // X.InterfaceC2307941FFl
    public boolean LJIIL() {
        this.b.LJIIL();
        return true;
    }

    public void LJIILJJIL() {
        this.b.LJIIJJI();
    }

    public final MainTab LJJIJIL() {
        return this.b.getTab();
    }

    public void LJJIJL() {
        this.b.LJIILL();
    }

    public final boolean LJJIJLIJ() {
        return this.b.LIZLLL();
    }

    public void LJJIL() {
        this.b.LJIILLIIL();
    }

    public void LJJJJI() {
        this.b.LJIIIZ();
    }

    @Override // X.C1BN7
    public final Fragment fragment() {
        return new Fragment();
    }

    @Override // X.C1BN7
    public boolean isDarkMode() {
        this.b.isDarkMode();
        return true;
    }

    @Override // X.C1BN7
    public final boolean l3() {
        return isDarkMode();
    }

    @Override // X.C1BN7
    public final String tabId() {
        String str = this.a.LJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C1BN7
    public String title() {
        String str = this.a.LJFF;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C1BN7
    public void LIZ(Bundle bundle) {
        this.b.LLLIZZ();
    }

    @Override // X.C1BN7
    public void LJIILL(Bundle bundle) {
        this.b.onEnter();
    }

    @Override // X.C1BN7
    public void LJIJ(Bundle bundle) {
        this.b.LJJLIIIJL();
    }

    @Override // X.C1BN7
    public Map<String, String> LJJIJIIJI(C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return null;
    }

    public void LJJIZ(int i) {
        this.b.LIZIZ();
    }

    public void LJJJIL(int i) {
        this.b.LJII();
    }

    public void LJJJJLL(C2210251BVs tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.b.LJIILJJIL(tab);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1BUR] */
    public C1BUP(C1BNM tabContext) {
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.a = tabContext;
        this.b = C1BXN.LIZIZ.I7(tabContext, new C1BUT() { // from class: X.1BUR
            @Override // X.C1BUT
            public final String LIZJ() {
                return this.LIZ.title();
            }

            @Override // X.C1BUT
            public final void init() {
                this.LIZ.LJJIJL();
            }

            @Override // X.C1BUT
            public final String tabId() {
                return this.LIZ.tabId();
            }

            @Override // X.C1BUT
            public final boolean e() {
                C1BUP c1bup = this.LIZ;
                c1bup.getClass();
                return C1BXN.LIZIZ.y7(c1bup.tabId());
            }

            @Override // X.C1BUT
            public final void LIZ(Bundle bundle) {
                this.LIZ.LIZ(bundle);
            }

            @Override // X.C1BUT
            public final void LIZIZ(Bundle bundle) {
                this.LIZ.LJJJJL(bundle);
            }
        });
    }

    @Override // X.C1BN7
    @Deprecated(message = "已废弃，参见onEnter")
    public final void LIZLLL(String str, Map map) {
        C1BKX.LIZIZ(map, str);
    }

    @Override // X.C1BN7
    @Deprecated(message = "已废弃，参见onLeave")
    public final void LJIILIIL(String str, Map map) {
        C1BKX.LIZJ(map, str);
    }

    @Override // X.C1BN7
    public void LLLILZLLLI(String str, Map map) {
        C1BKX.LIZLLL(map, str);
    }

    @Override // X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
    }

    @Override // X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
    }

    public void LJJJJLI(MotionEvent motionEvent, View view) {
        this.b.LJIILIIL();
    }

    @Override // X.C1BN7
    public Map<String, String> LJLL(MainPageMobEvent mainPageMobEvent, C1BKW c1bkw) {
        return C1BKX.LIZ(mainPageMobEvent, c1bkw);
    }

    public void LJJJJZ(String toTab, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(toTab, "toTab");
        this.b.LIZ(toTab, z, z2);
    }
}
