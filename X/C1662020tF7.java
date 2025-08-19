package X;

import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0tF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662020tF7 extends AbstractC1662070tFC implements Observer<MusicProgressParams> {
    public long[] f;
    public long g;
    public long h;

    @Override // X.InterfaceC1661760tEh
    public final void unbind() {
        this.f = null;
    }

    @Override // X.AbstractC1662070tFC, X.InterfaceC1661760tEh
    public final long LLIILZL() {
        int currentPosition = this.b.getCurrentPosition();
        if (currentPosition == 0) {
            return this.g;
        }
        long jLIZ = LIZ(currentPosition - 1);
        long j = this.h;
        long j2 = this.g;
        long j3 = j - j2;
        if (j3 <= 0) {
            return 0L;
        }
        return (j2 + jLIZ) % j3;
    }

    @Override // X.InterfaceC1661760tEh
    public final long LLIL() {
        int currentPosition = this.b.getCurrentPosition();
        if (currentPosition == 0) {
            return LIZ(currentPosition);
        }
        return RangesKt___RangesKt.coerceAtLeast(LIZ(currentPosition) - LIZ(currentPosition - 1), 0L);
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public final long LIZ(int i) {
        Long orNull;
        long[] jArr = this.f;
        if (jArr != null && (orNull = ArraysKt___ArraysKt.getOrNull(jArr, i)) != null) {
            return orNull.longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC1661760tEh
    public final void bind(Aweme aweme) {
        long j;
        ImageAlbumMusicInfo imageAlbumMusicInfo;
        ImageAlbumMusicInfo imageAlbumMusicInfo2;
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            this.c = aid;
        }
        int i = 0;
        if (aweme != null && !aweme.isAd()) {
            this.d = C1664990tJu.LIZIZ();
            this.e = C1664990tJu.LIZ();
        } else {
            this.d = 600L;
            this.e = 1800L;
        }
        long j2 = 0;
        if (aweme != null && (imageAlbumMusicInfo2 = aweme.imageAlbumMusicInfo) != null) {
            j = imageAlbumMusicInfo2.beginTime;
        } else {
            j = 0;
        }
        this.g = j;
        if (aweme != null && (imageAlbumMusicInfo = aweme.imageAlbumMusicInfo) != null) {
            j2 = imageAlbumMusicInfo.endTime;
        }
        this.h = j2;
        if (aweme != null) {
            List<ImageUrlStruct> list = aweme.images;
            if (list != null) {
                list.size();
            }
            List<Integer> list2 = aweme.slidesMusicBeats;
            if (list2 != null) {
                this.f = new long[list2.size()];
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Integer num = (Integer) obj;
                    try {
                        long[] jArr = this.f;
                        if (jArr != null) {
                            jArr[i] = num.intValue();
                        }
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.mu.sli40", "bi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    }
                    i = i2;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1662020tF7(HorizonItemViewModel horizonItemViewModel, CommonHorizonParams params) {
        super(horizonItemViewModel, params);
        Intrinsics.checkNotNullParameter(horizonItemViewModel, "horizonItemViewModel");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
