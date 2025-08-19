package X;

import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverUpdateSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766200Tup {
    public final Function2<Float, CoverUpdateSource, Unit> LIZ;
    public final Function1<Long, Unit> LIZIZ;
    public final Function4<Integer, Integer, Integer, Integer, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<Boolean, Unit> LJFF;
    public final Function3<Float, String, Integer, Unit> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C766200Tup(Function2<? super Float, ? super CoverUpdateSource, Unit> updateCoverFrame, Function1<? super Long, Unit> seek, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> triggerFrameExtract, Function0<Unit> openAlbumClick, Function0<Unit> updateAlbumDrawable, Function1<? super Boolean, Unit> deleteAlbumDrawable, Function3<? super Float, ? super String, ? super Integer, Unit> updateRecommendCover) {
        Intrinsics.checkNotNullParameter(updateCoverFrame, "updateCoverFrame");
        Intrinsics.checkNotNullParameter(seek, "seek");
        Intrinsics.checkNotNullParameter(triggerFrameExtract, "triggerFrameExtract");
        Intrinsics.checkNotNullParameter(openAlbumClick, "openAlbumClick");
        Intrinsics.checkNotNullParameter(updateAlbumDrawable, "updateAlbumDrawable");
        Intrinsics.checkNotNullParameter(deleteAlbumDrawable, "deleteAlbumDrawable");
        Intrinsics.checkNotNullParameter(updateRecommendCover, "updateRecommendCover");
        this.LIZ = updateCoverFrame;
        this.LIZIZ = seek;
        this.LIZJ = triggerFrameExtract;
        this.LIZLLL = openAlbumClick;
        this.LJ = updateAlbumDrawable;
        this.LJFF = deleteAlbumDrawable;
        this.LJI = updateRecommendCover;
    }
}
