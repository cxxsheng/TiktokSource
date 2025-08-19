package X;

import androidx.sqlite.db.SimpleSQLiteQuery;
import java.util.List;

/* renamed from: X.0wZV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1789980wZV implements InterfaceC1789800wZD<C1790010wZY> {
    public abstract void LJIIJ(int i);

    public abstract void LJIIJJI(int i, String str);

    public abstract void LJIIL(long j);

    public abstract void LJIILIIL(long j, String str);

    public abstract List LJIILJJIL(SimpleSQLiteQuery simpleSQLiteQuery);

    public abstract List LJIILL(long j, String str);

    public abstract List LJIILLIIL(long j, String str, String str2);

    public abstract List LJIIZILJ(int i, long j, String str);

    public abstract List LJIJ(int i, long j, String str, String str2);

    public abstract List LJIJI(int i, long j, String str);

    public abstract List LJIJJ(int i, long j, String str, String str2);

    public abstract int LJIJJLI();

    public abstract int LJIL(long j, long j2);

    public abstract int LJJ(long j, long j2);

    public void LJIIIZ(int i, long j, String str) {
        if (j > 0) {
            if (str != null && str.length() != 0) {
                LJIILIIL(j, str);
            } else {
                LJIIL(j);
            }
        }
        int iLJIJJLI = LJIJJLI() - i;
        if (iLJIJJLI > 0) {
            if (str != null && str.length() != 0) {
                LJIIJJI(iLJIJJLI, str);
            } else {
                LJIIJ(iLJIJJLI);
            }
        }
    }
}
