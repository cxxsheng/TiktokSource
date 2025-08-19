package X;

import com.ss.android.ugc.aweme.usercenter.internal.debug.EntityColumn;

/* renamed from: X.0Eoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380380Eoz extends AbstractC380560EpH {

    @EntityColumn(index = 10, isEncrypted = true, name = "uid")
    public String LIZLLL = "";
    public String LJ;

    @Override // X.InterfaceC380590EpK
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC380590EpK
    public final String getPrimaryKey() {
        String str = this.LJ;
        if (str == null) {
            String strLIZ = C453470Hja.LIZ(this.LIZLLL);
            this.LJ = strLIZ;
            return strLIZ;
        }
        return str;
    }
}
