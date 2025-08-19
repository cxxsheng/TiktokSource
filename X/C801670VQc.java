package X;

import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0VQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801670VQc {
    public static InterfaceC801680VQd LIZ;

    public static AvoidRestartData LIZ() {
        AvoidRestartData avoidRestartDataLIZ;
        InterfaceC801680VQd interfaceC801680VQd = LIZ;
        if (interfaceC801680VQd == null || (avoidRestartDataLIZ = interfaceC801680VQd.LIZ()) == null) {
            return new AvoidRestartData(false, CollectionsKt__CollectionsKt.emptyList(), false, false);
        }
        return avoidRestartDataLIZ;
    }
}
