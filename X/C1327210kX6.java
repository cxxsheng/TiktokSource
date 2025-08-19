package X;

import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327210kX6 {
    public final TimingCloseType LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public /* synthetic */ C1327210kX6(TimingCloseType timingCloseType, String str) {
        this(0L, timingCloseType, str);
    }

    public C1327210kX6(long j, TimingCloseType type, String desc) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = type;
        this.LIZIZ = desc;
        this.LIZJ = j;
    }
}
