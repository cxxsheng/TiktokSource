package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0QZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676610QZc {
    public final UIEvent<Boolean> LIZ;
    public final Pair<Integer, Integer> LIZIZ;

    public C676610QZc() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C676610QZc) {
            return CheckNpe.checkEqual(((C676610QZc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterDetailProgressStates:%s,%s", LIZIZ());
    }

    public /* synthetic */ C676610QZc(int i) {
        this(new UIEvent(Boolean.TRUE), new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 33, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0));
    }

    public C676610QZc(UIEvent<Boolean> stopScrollEvent, Pair<Integer, Integer> trackViewMarginVertical) {
        Intrinsics.checkNotNullParameter(stopScrollEvent, "stopScrollEvent");
        Intrinsics.checkNotNullParameter(trackViewMarginVertical, "trackViewMarginVertical");
        this.LIZ = stopScrollEvent;
        this.LIZIZ = trackViewMarginVertical;
    }

    public static C676610QZc LIZ(C676610QZc c676610QZc, UIEvent stopScrollEvent, Pair trackViewMarginVertical, int i) {
        if ((i & 1) != 0) {
            stopScrollEvent = c676610QZc.LIZ;
        }
        if ((i & 2) != 0) {
            trackViewMarginVertical = c676610QZc.LIZIZ;
        }
        c676610QZc.getClass();
        Intrinsics.checkNotNullParameter(stopScrollEvent, "stopScrollEvent");
        Intrinsics.checkNotNullParameter(trackViewMarginVertical, "trackViewMarginVertical");
        return new C676610QZc(stopScrollEvent, trackViewMarginVertical);
    }
}
