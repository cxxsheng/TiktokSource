package X;

import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.unisus.ttpkg.Format;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472000IWd extends C472010IWe {
    public final String LJ;
    public final File LJFF;
    public final File LJI;

    @Override // X.C472010IWe
    public final Format LIZ() {
        return this.LIZ.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C472000IWd(C472100IWn pkgSource, String sourceName, String md5, File tmpFile, File pkgFile) {
        super(pkgSource, PkgSourceType.Net.INSTANCE, sourceName);
        Intrinsics.checkNotNullParameter(pkgSource, "pkgSource");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(tmpFile, "tmpFile");
        Intrinsics.checkNotNullParameter(pkgFile, "pkgFile");
        this.LJ = md5;
        this.LJFF = tmpFile;
        this.LJI = pkgFile;
    }
}
