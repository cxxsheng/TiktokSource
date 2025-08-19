package X;

import android.accounts.Account;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.0I8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465800I8h extends C465890I8q {
    public static void LIZ(final Context context, C0IBU c0ibu, C466050I9g c466050I9g) {
        String strRelease;
        String strLIZIZ;
        Object objLIZIZ;
        if (c0ibu.c) {
            strLIZIZ = C466460IAv.LIZIZ(c0ibu, "dp");
        } else {
            if (c466050I9g.LJJJI) {
                strRelease = "device_parameters";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("device_parameters_");
                sb.append(c466050I9g.LIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            strLIZIZ = C466460IAv.LIZIZ(c0ibu, strRelease);
        }
        if (c466050I9g.LJJIII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZIZ);
            sb2.append("_local");
            strLIZIZ = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strLIZIZ);
        sb3.append(".dat");
        String strRelease2 = StringBuilderCache.release(sb3);
        final C465880I8p c465880I8p = new C465880I8p();
        c465880I8p.LIZ = strRelease2;
        c465880I8p.LIZIZ = c0ibu.LIZ(c466050I9g);
        c465880I8p.LIZLLL = c466050I9g.LJJIIZI;
        c465880I8p.LIZJ = c466050I9g.LJJIII;
        Account account = c466050I9g.LJJI;
        String strLIZIZ2 = C466460IAv.LIZIZ(c0ibu, "");
        c465880I8p.LJ = account;
        c465880I8p.LJFF = strLIZIZ2;
        c465880I8p.LJI = c466050I9g.LJJIJIIJI;
        c465880I8p.LJII = c466050I9g;
        if (!c0ibu.c) {
            objLIZIZ = new C465750I8c(context, c465880I8p);
        } else {
            objLIZIZ = new AbstractC465740I8b(context, c465880I8p) { // from class: X.0I8g
                @Override // X.C0I99
                public final void clearAll() {
                    this.LIZJ.LJ(Arrays.asList("openudid", "clientudid", "device_id", "install_id"));
                }
            };
        }
        C0I9S c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, c466050I9g.LIZ());
        if (c0i9s != null) {
            objLIZIZ = c0i9s.LIZIZ();
        }
        C465940I8v.LIZIZ(C0I99.class, objLIZIZ, c466050I9g.LIZ());
    }
}
