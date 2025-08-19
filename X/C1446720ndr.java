package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ndr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1446720ndr extends AbstractC1446950neE {
    public final AbstractC783390UhS LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return this.LIZJ;
    }

    public C1446720ndr(AbstractC783390UhS taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.LIZJ = taskName;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        if (this.LIZLLL) {
            return C1446980neH.LIZ;
        }
        return C1446970neG.LIZ;
    }

    public final void LIZIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyNodeCheckTask ");
        sb.append(this.LIZJ);
        sb.append(" onTrigger.");
        ALogger.i("KeyNodeCheckTask", StringBuilderCache.release(sb));
        this.LIZLLL = true;
        taskContext.LIZ(this);
    }
}
