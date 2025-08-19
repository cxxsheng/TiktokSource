package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.19mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681519mU {
    public final int LIZ;
    public final C21682519me LIZIZ;
    public final int LIZJ;
    public final C21681619mV LIZLLL;
    public final C21682119ma LJ;
    public final C02GQ LJFF;
    public final List<String> LJI;
    public final String LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupConfig-");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C21681519mU(int i, C21682519me version, int i2, C21681619mV frequency, C21682119ma priority, C02GQ c02gq, List<String> supportEventTypes, String reportUrl) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(supportEventTypes, "supportEventTypes");
        Intrinsics.checkNotNullParameter(reportUrl, "reportUrl");
        this.LIZ = i;
        this.LIZIZ = version;
        this.LIZJ = i2;
        this.LIZLLL = frequency;
        this.LJ = priority;
        this.LJFF = c02gq;
        this.LJI = supportEventTypes;
        this.LJII = reportUrl;
        if (i2 <= 0) {
            frequency.LIZLLL = UserPublishActiveness.INVALID_VALUE;
        } else {
            if (frequency.LIZLLL > 0) {
                return;
            }
            frequency.LIZLLL = RangesKt___RangesKt.coerceAtLeast(60 / i2, 10);
        }
    }
}
