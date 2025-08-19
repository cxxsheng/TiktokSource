package X;

import android.app.Application;
import com.bytedance.common.push.interfaze.IAccountService;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Hag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C447950Hag {
    public final Application LIZ;
    public boolean LIZIZ;
    public String LIZLLL;
    public C0HZU LJ;
    public C0HK3 LJI;
    public boolean LJIIIIZZ;
    public InterfaceC449000HcN LJIIIZ;
    public InterfaceC448890HcC LJIIJ;
    public InterfaceC451330Hg8 LJIIJJI;
    public InterfaceC448950HcI LJIIL;
    public C0HIC LJIILIIL;
    public InterfaceC448540Hbd LJIILJJIL;
    public final C448060Har LJIILL;
    public IAccountService LJIILLIIL;
    public boolean LJIIZILJ;
    public InterfaceC448910HcE LJIJI;
    public InterfaceC448900HcD LJIJJ;
    public InterfaceC445180HQz LJIJJLI;
    public InterfaceC448920HcF LJIL;
    public String LJJI;
    public IPushCommonConfiguration LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public int LIZJ = 3;
    public List<C0HKX> LJFF = new ArrayList();
    public long LJIJ = TimeUnit.MINUTES.toMillis(2);
    public boolean LJJ = true;
    public boolean LJJIFFI = false;
    public boolean LJJII = false;
    public boolean LJJIII = true;
    public final String LJII = "https://ib.snssdk.com";

    /* JADX WARN: Removed duplicated region for block: B:48:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C447790HaQ LIZ() {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447950Hag.LIZ():X.0HaQ");
    }

    public final void LIZIZ(String str) {
        if (!this.LIZIZ) {
            C0HZA.LJ("init", str);
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public C447950Hag(Application application, C448060Har c448060Har) {
        this.LIZ = application;
        this.LJIILL = c448060Har;
    }
}
