package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.data.UpdateLyricsMethod;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198611AuW {
    public final List<AbstractC2198771Aum> LIZ;
    public final Integer LIZIZ;
    public final boolean LIZJ;
    public final UpdateLyricsMethod LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2198611AuW)) {
            return false;
        }
        C2198611AuW c2198611AuW = (C2198611AuW) obj;
        return Intrinsics.areEqual(this.LIZ, c2198611AuW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2198611AuW.LIZIZ) && this.LIZJ == c2198611AuW.LIZJ && this.LIZLLL == c2198611AuW.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateLyricsViewData(LyricViewDataList=");
        sb.append(this.LIZ);
        sb.append(", currentPlayingLyricViewIndex=");
        sb.append(this.LIZIZ);
        sb.append(", shouldAutoScrollLyricsWithPlayer=");
        sb.append(this.LIZJ);
        sb.append(", method=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2198611AuW(List<? extends AbstractC2198771Aum> LyricViewDataList, Integer num, boolean z, UpdateLyricsMethod method) {
        Intrinsics.checkNotNullParameter(LyricViewDataList, "LyricViewDataList");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = LyricViewDataList;
        this.LIZIZ = num;
        this.LIZJ = z;
        this.LIZLLL = method;
    }
}
