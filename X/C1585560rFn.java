package X;

import com.bytedance.android.livesdk.interactivity.asr.AnchorAsrManager;
import com.bytedance.android.livesdk.interactivity.asr.UserActionCollector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585560rFn extends C1627510sLS implements InterfaceC1578800r4t {
    public final InterfaceC1578810r4u b;
    public final InterfaceC1579380r5p c;

    @Override // X.InterfaceC1578800r4t
    public final InterfaceC1578810r4u xb1() {
        return this.b;
    }

    @Override // X.InterfaceC1578800r4t
    public final InterfaceC1579380r5p zO0() {
        return this.c;
    }

    public C1585560rFn(AnchorAsrManager anchorAsrManager, UserActionCollector userActionCollector) {
        Intrinsics.checkNotNullParameter(anchorAsrManager, "anchorAsrManager");
        Intrinsics.checkNotNullParameter(userActionCollector, "userActionCollector");
        this.b = anchorAsrManager;
        this.c = userActionCollector;
    }
}
