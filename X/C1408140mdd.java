package X;

import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408140mdd implements ILogger {
    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final boolean supportDebugInfo() {
        Boolean boolLIZ = C1409200mfL.LIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
    public final void log(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        C1408150mde.LIZ(str2);
    }
}
