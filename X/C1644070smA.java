package X;

import android.view.View;
import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0smA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644070smA implements InterfaceC1643890sls, C07VH {
    @Override // X.InterfaceC1643890sls
    public final void I80(RevToolbarConstants constants, AbstractC1934707bC behavior, Function1<? super InterfaceC1643960slz, Unit> builder) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // X.InterfaceC1643890sls
    public final void Kb(View view, boolean z) {
    }

    @Override // X.InterfaceC1643890sls
    public final boolean M80(RevToolbarConstants constants, IRoom room, boolean z, RevResKeyEnum resKeyEnum) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(resKeyEnum, "resKeyEnum");
        return false;
    }

    @Override // X.InterfaceC1643890sls
    public final void P60(RevToolbarConstants constants, AbstractC1934707bC behavior) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
    }

    @Override // X.InterfaceC1643890sls
    public final void YK(RevToolbarConstants constants) {
        Intrinsics.checkNotNullParameter(constants, "constants");
    }

    @Override // X.InterfaceC1643890sls
    public final void de(RevToolbarConstants constants) {
        Intrinsics.checkNotNullParameter(constants, "constants");
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643890sls
    public final void uF(DataCenter dataCenter, boolean z) {
    }

    @Override // X.InterfaceC1643890sls
    public final String vz(RevToolbarConstants constants, IRoom room, boolean z, RevResKeyEnum resKeyEnum) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(resKeyEnum, "resKeyEnum");
        return null;
    }
}
