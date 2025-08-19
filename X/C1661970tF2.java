package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0tF2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661970tF2 extends AbstractC1661980tF3 implements Observer<MusicProgressParams> {
    public long[] e;
    public long f;
    public long g;

    @Override // X.InterfaceC1661760tEh
    public final void unbind() {
        this.e = null;
    }

    @Override // X.AbstractC1661980tF3, X.InterfaceC1661760tEh
    public final long LLIILZL() {
        int i = this.a.d;
        if (i == 0) {
            return this.f;
        }
        long jLIZ = LIZ(i - 1);
        long j = this.g;
        long j2 = this.f;
        long j3 = j - j2;
        if (j3 <= 0) {
            return 0L;
        }
        return (j2 + jLIZ) % j3;
    }

    @Override // X.InterfaceC1661760tEh
    public final boolean LLIIZ() {
        if ((!this.a.dl1()) && !Intrinsics.areEqual(this.a.b.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1661760tEh
    public final long LLIL() {
        int i = this.a.d;
        if (i == 0) {
            return LIZ(i);
        }
        return RangesKt___RangesKt.coerceAtLeast(LIZ(i) - LIZ(i - 1), 0L);
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public final long LIZ(int i) {
        Long orNull;
        long[] jArr = this.e;
        if (jArr != null && (orNull = ArraysKt___ArraysKt.getOrNull(jArr, i)) != null) {
            return orNull.longValue();
        }
        return 0L;
    }

    @Override // X.AbstractC1661980tF3, X.InterfaceC1661760tEh
    public final void bind(Aweme aweme) {
        long j;
        ImageAlbumMusicInfo imageAlbumMusicInfo;
        ImageAlbumMusicInfo imageAlbumMusicInfo2;
        super.bind(aweme);
        long j2 = 0;
        if (aweme != null && (imageAlbumMusicInfo2 = aweme.imageAlbumMusicInfo) != null) {
            j = imageAlbumMusicInfo2.beginTime;
        } else {
            j = 0;
        }
        this.f = j;
        if (aweme != null && (imageAlbumMusicInfo = aweme.imageAlbumMusicInfo) != null) {
            j2 = imageAlbumMusicInfo.endTime;
        }
        this.g = j2;
        if (aweme != null) {
            List<ImageUrlStruct> list = aweme.images;
            if (list != null) {
                list.size();
            }
            List<Integer> list2 = aweme.slidesMusicBeats;
            if (list2 != null) {
                this.e = new long[list2.size()];
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Integer num = (Integer) obj;
                    try {
                        long[] jArr = this.e;
                        if (jArr != null) {
                            jArr[i] = num.intValue();
                        }
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.pre.sli40", "bi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    }
                    i = i2;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1661970tF2(C1661510tEI mSlidesItemViewModel, C1661240tDr params) {
        super(mSlidesItemViewModel);
        Intrinsics.checkNotNullParameter(mSlidesItemViewModel, "mSlidesItemViewModel");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
