package X;

import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0X8Y, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8Y {
    public static final Map<DanmakuConfig, C0X8Y> LJIIIZ = new LinkedHashMap();
    public final boolean LIZ;
    public final MutableStateFlow<Integer> LIZIZ = StateFlowKt.MutableStateFlow(255);
    public final MutableStateFlow<Float> LIZJ;
    public final MutableStateFlow<Integer> LIZLLL;
    public final MutableStateFlow<Boolean> LJ;
    public final MutableStateFlow<Float> LJFF;
    public final MutableStateFlow<Long> LJI;
    public final C0X8X LJII;
    public final MutableStateFlow<Integer> LJIIIIZZ;

    public C0X8Y(boolean z) {
        this.LIZ = z;
        Float fValueOf = Float.valueOf(0.0f);
        this.LIZJ = StateFlowKt.MutableStateFlow(fValueOf);
        this.LIZLLL = StateFlowKt.MutableStateFlow(0);
        this.LJ = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.LJFF = StateFlowKt.MutableStateFlow(fValueOf);
        this.LJI = StateFlowKt.MutableStateFlow(0L);
        this.LJII = new C0X8X();
        this.LJIIIIZZ = StateFlowKt.MutableStateFlow(0);
    }
}
