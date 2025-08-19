package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181171AHw extends C2181161AHv {
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;

    @Override // X.C2181161AHv
    public final void LIZ() {
        this.LIZ.put("cost_time", String.valueOf(this.LIZJ));
        this.LIZ.put("event_type", this.LIZIZ);
        int i = this.LIZLLL;
        if (i != -1) {
            this.LIZ.put("column_mode", String.valueOf(i));
        }
        int i2 = this.LJ;
        if (i2 != -1) {
            this.LIZ.put("req_type", String.valueOf(i2));
        }
        int i3 = this.LJFF;
        if (i3 != -1) {
            this.LIZ.put("status", String.valueOf(i3));
        }
        int i4 = this.LJI;
        if (i4 != -1) {
            this.LIZ.put("is_external_flow", String.valueOf(i4));
        }
        int i5 = this.LJII;
        if (i5 != -1) {
            this.LIZ.put("is_first_request", String.valueOf(i5));
        }
        int i6 = this.LJIIIIZZ;
        if (i6 != -1) {
            this.LIZ.put("cover_type", String.valueOf(i6));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181171AHw(String mEventType) {
        super(mEventType);
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = "detail_feed_performance_statistics";
    }
}
