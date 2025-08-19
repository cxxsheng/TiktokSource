package X;

import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0Ep8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380470Ep8 extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";

    @EntityColumn(index = 8, name = "time_idx")
    public int LJ;

    @EntityColumn(index = 9, name = "affinity")
    public int LJFF;

    @EntityColumn(index = 7, name = "is_cf")
    public int LJI;

    @EntityColumn(name = "close_time")
    public long LJII;

    @EntityColumn(name = "rev_close_time")
    public long LJIIIIZZ;

    @Override // X.InterfaceC380590EpK
    public final String LIZ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC380590EpK
    public final String getPrimaryKey() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }
}
