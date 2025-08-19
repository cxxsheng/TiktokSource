package X;

import com.ss.android.ugc.aweme.search.monitor.JankReason;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2380511I0o {
    public final C2380421I0f LIZ;
    public final TraceType LIZIZ;

    public int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public JankReason LIZIZ() {
        switch (C2380541I0r.LIZ[this.LIZIZ.ordinal()]) {
            case 1:
                return JankReason.CARD_CREATE;
            case 2:
                return JankReason.CARD_BIND;
            case 3:
                return JankReason.CARD_ATTACH;
            case 4:
                return JankReason.CARD_MEASURE_LAYOUT;
            case 5:
                return JankReason.RV_SCROLL;
            case 6:
                return JankReason.TIME_COST_MESSAGE;
            case 7:
                return JankReason.LOAD_MORE;
            case 8:
                return JankReason.PLAY_VIDEO;
            case 9:
                return JankReason.PAUSE_VIDEO;
            case 10:
                return JankReason.LYNX_LIVE_CARD_BIND;
            case 11:
                return JankReason.CALLBACK_ON_VIDEO_FIRST_FRAME;
            case 12:
                return JankReason.CALLBACK_ON_PHOTO_SLIDE_PROGRESS_CHANGED;
            case 13:
                return JankReason.PAGE_MEASURE_LAYOUT;
            case 14:
                return JankReason.VIDEO_RECOMMEND_WORDS;
            case 15:
                return JankReason.LYNX_CARD_UPDATE;
            default:
                return JankReason.UNKNOWN;
        }
    }

    public final boolean LIZ(C2380511I0o target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C2380421I0f c2380421I0f = target.LIZ;
        long j = c2380421I0f.LIZIZ;
        C2380421I0f c2380421I0f2 = this.LIZ;
        if (j >= c2380421I0f2.LIZIZ && c2380421I0f.LIZJ <= c2380421I0f2.LIZJ) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.TraceNode");
        C2380511I0o c2380511I0o = (C2380511I0o) obj;
        if (this.LIZIZ == c2380511I0o.LIZIZ && Intrinsics.areEqual(this.LIZ, c2380511I0o.LIZ)) {
            return true;
        }
        return false;
    }

    public C2380511I0o(C2380421I0f rootTrace, TraceType type) {
        Intrinsics.checkNotNullParameter(rootTrace, "rootTrace");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = rootTrace;
        this.LIZIZ = type;
    }
}
