package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.music.SlidesBeatInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725690SRw {
    public final C723090SHw LIZ;
    public final int LIZIZ;
    public final ArrayList<SlidesBeatInfo> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C725690SRw)) {
            return false;
        }
        C725690SRw c725690SRw = (C725690SRw) obj;
        return Intrinsics.areEqual(this.LIZ, c725690SRw.LIZ) && this.LIZIZ == c725690SRw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c725690SRw.LIZJ);
    }

    public final int hashCode() {
        C723090SHw c723090SHw = this.LIZ;
        return ((((c723090SHw == null ? 0 : c723090SHw.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBeatSnapshot(info=");
        sb.append(this.LIZ);
        sb.append(", musicBeatState=");
        sb.append(this.LIZIZ);
        sb.append(", slidesBeatInfoList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C725690SRw(C723090SHw c723090SHw, int i, ArrayList<SlidesBeatInfo> slidesBeatInfoList) {
        Intrinsics.checkNotNullParameter(slidesBeatInfoList, "slidesBeatInfoList");
        this.LIZ = c723090SHw;
        this.LIZIZ = i;
        this.LIZJ = slidesBeatInfoList;
    }
}
