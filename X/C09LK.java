package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.AlbumInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09LK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09LK implements InterfaceC2398009Lb {
    public final AlbumInfoStruct LIZ;
    public final LogPbBean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C09LK)) {
            return false;
        }
        C09LK c09lk = (C09LK) obj;
        return Intrinsics.areEqual(this.LIZ, c09lk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c09lk.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        LogPbBean logPbBean = this.LIZIZ;
        return iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverModel(album=");
        sb.append(this.LIZ);
        sb.append(", logPb=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C09LK(AlbumInfoStruct album, LogPbBean logPbBean) {
        Intrinsics.checkNotNullParameter(album, "album");
        this.LIZ = album;
        this.LIZIZ = logPbBean;
    }
}
