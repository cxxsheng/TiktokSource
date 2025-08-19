package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345560l0h {
    public final String LIZ;
    public final MusicModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1345560l0h)) {
            return false;
        }
        C1345560l0h c1345560l0h = (C1345560l0h) obj;
        return Intrinsics.areEqual(this.LIZ, c1345560l0h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1345560l0h.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MusicModel musicModel = this.LIZIZ;
        return iHashCode + (musicModel != null ? musicModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToVideoProgress(musicFilePath=");
        sb.append(this.LIZ);
        sb.append(", musicModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1345560l0h() {
        this(null, null);
    }

    public C1345560l0h(MusicModel musicModel, String str) {
        this.LIZ = str;
        this.LIZIZ = musicModel;
    }
}
