package X;

import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260881DUl {
    public final String LIZ;
    public final String LIZIZ;
    public final Pair<String, String> LIZJ;
    public final CopyOnWriteArrayList<DownloadVideoListener> LIZLLL;
    public boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2260881DUl) {
            return CheckNpe.checkEqual(((C2260881DUl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadVideoServiceImpl$DownloadInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C2260881DUl(String key, String url, Pair<String, String> path, CopyOnWriteArrayList<DownloadVideoListener> listener, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = key;
        this.LIZIZ = url;
        this.LIZJ = path;
        this.LIZLLL = listener;
        this.LJ = z;
    }
}
