package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861560XkF {
    public final Aweme LIZ;
    public final ItemMobParam LIZIZ;
    public final Integer LIZJ;
    public final Surface LIZLLL;
    public final Boolean LJ;
    public final IPlayerManager LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C861560XkF)) {
            return false;
        }
        C861560XkF c861560XkF = (C861560XkF) obj;
        return Intrinsics.areEqual(this.LIZ, c861560XkF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c861560XkF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c861560XkF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c861560XkF.LIZLLL) && Intrinsics.areEqual(this.LJ, c861560XkF.LJ) && Intrinsics.areEqual(this.LJFF, c861560XkF.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ItemMobParam itemMobParam = this.LIZIZ;
        int iHashCode2 = (iHashCode + (itemMobParam == null ? 0 : itemMobParam.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Surface surface = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (surface == null ? 0 : surface.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        IPlayerManager iPlayerManager = this.LJFF;
        return iHashCode5 + (iPlayerManager != null ? iPlayerManager.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterPhotoAlbumParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", itemMobParam=");
        sb.append(this.LIZIZ);
        sb.append(", outerPhotoPosition=");
        sb.append(this.LIZJ);
        sb.append(", surface=");
        sb.append(this.LIZLLL);
        sb.append(", allowSharePlayerToPhotoAlbum=");
        sb.append(this.LJ);
        sb.append(", player=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C861560XkF(Aweme aweme, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = itemMobParam;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
