package X;

import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyTrackVerifyData;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015420cQD {
    public final InterfaceC1015450cQG LIZ;
    public final Function4<InterfaceC1015450cQG, C1002320c55, NearbyTrackVerifyData, C1015440cQF, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1015420cQD(InterfaceC1015450cQG rule, Function4<? super InterfaceC1015450cQG, ? super C1002320c55, ? super NearbyTrackVerifyData, ? super C1015440cQF, Unit> action) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = rule;
        this.LIZIZ = action;
    }
}
