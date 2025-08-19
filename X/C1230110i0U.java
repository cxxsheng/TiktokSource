package X;

import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CardMonitorAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230110i0U implements InterfaceC534800KrT {
    public final C2CardContext LIZ;
    public final C2CardMonitorAction LIZIZ;
    public final Aweme LIZJ;
    public final ImageInfo LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final Throwable LJI;
    public long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1230110i0U)) {
            return false;
        }
        C1230110i0U c1230110i0U = (C1230110i0U) obj;
        return Intrinsics.areEqual(this.LIZ, c1230110i0U.LIZ) && this.LIZIZ == c1230110i0U.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1230110i0U.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1230110i0U.LIZLLL) && this.LJ == c1230110i0U.LJ && Intrinsics.areEqual(this.LJFF, c1230110i0U.LJFF) && Intrinsics.areEqual(this.LJI, c1230110i0U.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        ImageInfo imageInfo = this.LIZLLL;
        int iHashCode3 = imageInfo == null ? 0 : imageInfo.hashCode();
        long j = this.LJ;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LJFF;
        int iHashCode4 = (i + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.LJI;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2CardMonitorEvent(cardContext=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", imageInfo=");
        sb.append(this.LIZLLL);
        sb.append(", startTime=");
        sb.append(this.LJ);
        sb.append(", uri=");
        sb.append(this.LJFF);
        sb.append(", error=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        this.LJII = System.currentTimeMillis();
    }

    public C1230110i0U(C2CardContext cardContext, C2CardMonitorAction action, Aweme aweme, ImageInfo imageInfo, long j, String str, Throwable th, int i) {
        aweme = (i & 4) != 0 ? null : aweme;
        imageInfo = (i & 8) != 0 ? null : imageInfo;
        j = (i & 16) != 0 ? System.currentTimeMillis() : j;
        str = (i & 32) != 0 ? null : str;
        th = (i & 64) != 0 ? null : th;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = cardContext;
        this.LIZIZ = action;
        this.LIZJ = aweme;
        this.LIZLLL = imageInfo;
        this.LJ = j;
        this.LJFF = str;
        this.LJI = th;
        this.LJII = -1L;
    }
}
