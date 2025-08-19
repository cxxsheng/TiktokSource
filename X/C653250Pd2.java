package X;

import com.bytedance.android.live.soloktv.view.SegmentSelectResult;

/* renamed from: X.0Pd2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653250Pd2 extends AbstractC653120Pcp {
    public final Long LIZ;
    public final boolean LIZIZ;
    public final SegmentSelectResult LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C653250Pd2() {
        this(null, false, 0 == true ? 1 : 0, 7);
    }

    public C653250Pd2(Long l, boolean z, SegmentSelectResult segmentSelectResult) {
        this.LIZ = l;
        this.LIZIZ = z;
        this.LIZJ = segmentSelectResult;
    }

    public /* synthetic */ C653250Pd2(Long l, boolean z, SegmentSelectResult segmentSelectResult, int i) {
        this((i & 1) != 0 ? 0L : l, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : segmentSelectResult);
    }
}
