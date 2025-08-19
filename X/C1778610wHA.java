package X;

import java.io.File;
import kotlin.io.FilesKt__UtilsKt;

/* renamed from: X.0wHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778610wHA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final File LIZ() {
        return FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(new File(this.LIZ), this.LIZIZ), this.LIZJ);
    }

    public C1778610wHA(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
