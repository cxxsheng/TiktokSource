package X;

import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0Ep2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380410Ep2 extends AbstractC380560EpH {

    @EntityColumn(index = 10, name = "uid")
    public String LIZLLL = "";

    @EntityColumn(index = 9, name = "status")
    public int LJ = 3;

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
