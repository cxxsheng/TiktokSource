package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316870kGQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    static {
        new Object() { // from class: X.0kGR
        };
    }

    public final int LIZ() {
        return C855730Xaq.LIZJ.LIZ(0, this.LIZIZ);
    }

    public final int LIZIZ() {
        return C855730Xaq.LIZJ.LIZ(0, this.LIZ);
    }

    public C1316870kGQ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anti_addiction_manage_time_sleep_range_of_");
        sb.append(tag);
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("anti_addiction_manage_time_remind_interval_of_");
        sb2.append(tag);
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("anti_addiction_manage_time_rest_remind_state_of_");
        sb3.append(tag);
        this.LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("anti_addiction_manage_time_sleep_interval_of_");
        sb4.append(tag);
        this.LIZLLL = StringBuilderCache.release(sb4);
    }
}
