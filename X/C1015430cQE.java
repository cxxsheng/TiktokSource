package X;

import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyTrackVerifyData;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015430cQE {
    public final InterfaceC1015460cQH LIZ;
    public final Function4<InterfaceC1015460cQH, C1014730cP6, NearbyTrackVerifyData, C0IPC, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1015430cQE(InterfaceC1015460cQH rule, Function4<? super InterfaceC1015460cQH, ? super C1014730cP6, ? super NearbyTrackVerifyData, ? super C0IPC, Unit> action) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = rule;
        this.LIZIZ = action;
    }
}
