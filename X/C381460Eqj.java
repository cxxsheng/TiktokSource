package X;

import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0Eqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381460Eqj extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";

    @EntityColumn(name = "items")
    public String LJ = "";

    @EntityColumn(name = "notes")
    public String LJFF = "";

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
