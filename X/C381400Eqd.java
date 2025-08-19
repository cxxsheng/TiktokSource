package X;

import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0Eqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381400Eqd extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";
    public String LJ;
    public String LJFF;
    public String LJI;

    @EntityColumn(index = 9, name = "nickname")
    public String LJII;
    public String LJIIIIZZ;

    @EntityColumn(name = "remark_name")
    public String LJIIIZ;

    @EntityColumn(name = "follow_status")
    public int LJIIJ;

    @EntityColumn(name = "follower_status")
    public int LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;

    @EntityColumn(name = "secret")
    public int LJIIZILJ;

    @EntityColumn(name = "gender")
    public int LJIJ;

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
