package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416410GEi {
    public final Function0<C0GFD> LIZ;
    public final Function0<List<String>> LIZIZ;
    public final Function0<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C416410GEi) {
            return CheckNpe.checkEqual(((C416410GEi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingDownloadResourceInput:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C416410GEi(Function0<C0GFD> config, Function0<? extends List<String>> downloadUrls, Function0<String> saveDirPath) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(downloadUrls, "downloadUrls");
        Intrinsics.checkNotNullParameter(saveDirPath, "saveDirPath");
        this.LIZ = config;
        this.LIZIZ = downloadUrls;
        this.LIZJ = saveDirPath;
    }
}
