package X;

import android.app.Application;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.1G78, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G78 {
    public static volatile C1G78 LJFF;
    public Application LIZ;
    public InterfaceC459770Htk LIZIZ;
    public boolean LIZJ;
    public C1G72 LIZLLL;
    public C1G7Q LJ;

    public final void LIZ() {
        if (this.LIZJ) {
        } else {
            throw new IllegalStateException("has not initialized.");
        }
    }

    public final Map<C1G7C, C1G7F> LIZLLL() {
        LIZ();
        C1G72 c1g72 = this.LIZLLL;
        c1g72.LIZLLL();
        return c1g72.LJII;
    }

    public static C1G78 LIZIZ() {
        if (LJFF == null) {
            synchronized (C1G78.class) {
                LJFF = new C1G78();
            }
        }
        return LJFF;
    }

    public final void LJ(InterfaceC21750219xZ interfaceC21750219xZ) {
        LIZ();
        C1G72 c1g72 = this.LIZLLL;
        if (c1g72.LJI == null) {
            c1g72.LJI = new ArrayList();
        }
        if (!((ArrayList) c1g72.LJI).contains(interfaceC21750219xZ)) {
            ((ArrayList) c1g72.LJI).add(interfaceC21750219xZ);
        }
    }

    public final void LIZJ(Application application, C1G8D c1g8d, String str, InterfaceC459770Htk interfaceC459770Htk, boolean z, boolean z2) {
        String str2;
        if (this.LIZJ) {
            return;
        }
        this.LIZ = application;
        this.LIZIZ = interfaceC459770Htk;
        C1G7Q c1g7q = new C1G7Q(application);
        c1g7q.LJI = false;
        c1g7q.LJII = z2;
        this.LJ = c1g7q;
        C1G72 c1g72 = new C1G72(this.LIZ, c1g7q, c1g8d, this.LIZIZ, str, z);
        this.LIZLLL = c1g72;
        String strLIZ = c1g72.LIZLLL.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init in ");
        if (c1g72.LJIIJ) {
            str2 = "main";
        } else {
            str2 = "sub";
        }
        sb.append(str2);
        sb.append(" process, current host app version is ");
        sb.append(c1g72.LJIIJJI);
        StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.equals(c1g72.LJIIJJI, strLIZ)) {
            c1g72.LIZLLL.LIZ = c1g72.LJIIJJI;
            c1g72.LIZ(false);
        } else {
            if (TextUtils.isEmpty(c1g72.LIZLLL.LIZ())) {
                c1g72.LIZLLL.LIZ = c1g72.LJIIJJI;
            }
            c1g72.LJ(false);
        }
        this.LIZJ = true;
    }
}
