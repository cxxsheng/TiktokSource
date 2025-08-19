package X;

import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDC {
    public final DownloadResourceType LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PDC)) {
            return false;
        }
        C0PDC c0pdc = (C0PDC) obj;
        return this.LIZ == c0pdc.LIZ && this.LIZIZ == c0pdc.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadResourceType == ");
        sb.append(this.LIZ.getValue());
        sb.append(" ;; isDownloading == ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0PDC(DownloadResourceType downloadResourceType, boolean z) {
        Intrinsics.checkNotNullParameter(downloadResourceType, "downloadResourceType");
        this.LIZ = downloadResourceType;
        this.LIZIZ = z;
    }
}
