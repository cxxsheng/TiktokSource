package X;

import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.unisus.ttpkg.Format;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C472010IWe {
    public final InterfaceC471990IWc LIZ;
    public final PkgSourceType LIZIZ;
    public final String LIZJ;
    public InputStream LIZLLL;

    public Format LIZ() {
        return null;
    }

    public final long LIZIZ() {
        return this.LIZ.getLength();
    }

    public final synchronized InputStream LIZJ() {
        InputStream inputStream;
        if (this.LIZLLL == null) {
            this.LIZLLL = this.LIZ.LIZLLL();
        }
        inputStream = this.LIZLLL;
        Intrinsics.checkNotNull(inputStream);
        return inputStream;
    }

    public C472010IWe(InterfaceC471990IWc pkgSource, PkgSourceType sourceType, String sourceName) {
        Intrinsics.checkNotNullParameter(pkgSource, "pkgSource");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.LIZ = pkgSource;
        this.LIZIZ = sourceType;
        this.LIZJ = sourceName;
    }
}
