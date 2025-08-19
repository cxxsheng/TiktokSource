package X;

import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C978470bSc extends C465480I7b<C978470bSc> {
    public boolean LJFF;

    public final void LJ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978470bSc(String eventName, NearbyBaseMonitorType type) {
        super(eventName, type);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
