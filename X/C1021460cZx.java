package X;

/* renamed from: X.0cZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021460cZx extends AbstractC1021420cZt {
    public final long LIZLLL;

    public final void LIZ(Long l) {
        if (l != null) {
            l.longValue();
            C1021450cZw.LIZ(this.LIZ, "timestamp_api_start", l);
        }
    }

    public final void LIZIZ(Long l) {
        if (l != null) {
            l.longValue();
            C1021450cZw.LIZ(this.LIZ, "timestamp_build_request_body_end", l);
        }
    }

    public final void LIZJ(Long l) {
        if (l != null) {
            l.longValue();
            C1021450cZw.LIZ(this.LIZ, "timestamp_build_request_body_start", l);
        }
    }

    public C1021460cZx(long j) {
        this.LIZLLL = j;
        C1021450cZw.LIZ(this.LIZ, "timestamp_trigger", Long.valueOf(j));
    }
}
