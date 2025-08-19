package X;

import com.ss.android.ugc.aweme.pixelplastic.aigc.AigcRetryState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ger, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425060Ger {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public /* synthetic */ C425060Ger(String str, String str2) {
        this(str, str2, AigcRetryState.CAN_RETRY_AIGC_REQUEST.getValue());
    }

    public C425060Ger(String errorMsg, String tipMsg, int i) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(tipMsg, "tipMsg");
        this.LIZ = errorMsg;
        this.LIZIZ = tipMsg;
        this.LIZJ = i;
    }
}
