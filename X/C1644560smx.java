package X;

import android.view.View;
import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0smx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644560smx implements InterfaceC1643890sls, C07VH, InterfaceC1814206wr {
    public final InterfaceC1644580smz a;
    public final InterfaceC1644590sn0 b;
    public final InterfaceC1644400smh c;
    public final InterfaceC1605870rmY d;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1814206wr
    public final List<Object> J3() {
        return this.c.J3();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1605870rmY interfaceC1605870rmY = this.d;
        interfaceC1605870rmY.LIZJ(interfaceC1605870rmY.getScope(), InterfaceC1814206wr.class);
    }

    @Override // X.InterfaceC1643890sls
    public final void YK(RevToolbarConstants constants) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        this.b.Tj0(constants);
    }

    @Override // X.InterfaceC1643890sls
    public final void de(RevToolbarConstants constants) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        this.b.de(constants);
    }

    @Override // X.InterfaceC1643890sls
    public final void Kb(View view, boolean z) {
        this.a.Kb(view, z);
    }

    @Override // X.InterfaceC1643890sls
    public final void P60(RevToolbarConstants constants, AbstractC1934707bC behavior) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        YK(constants);
    }

    @Override // X.InterfaceC1643890sls
    public final void uF(DataCenter dataCenter, boolean z) {
        boolean zBooleanValue;
        Boolean bool;
        ((InterfaceC1644580smz) C658270Pl8.LIZ(InterfaceC1644580smz.class)).bM(dataCenter);
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (z && !zBooleanValue) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1644610sn2 interfaceC1644610sn2 = (InterfaceC1644610sn2) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1644610sn2.class);
            if (interfaceC1644610sn2 != null) {
                interfaceC1644610sn2.Fl(dataCenter);
            }
        }
    }

    @Override // X.InterfaceC1643890sls
    public final void I80(RevToolbarConstants constants, AbstractC1934707bC behavior, Function1<? super InterfaceC1643960slz, Unit> builder) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1644570smy c1644570smy = new C1644570smy();
        builder.invoke(c1644570smy);
        C1644600sn1 c1644600sn1 = c1644570smy.LIZ;
        C497890JXs c497890JXs = c1644570smy.LIZIZ;
        this.c.R81(behavior, constants, new C1932507aq(c1644600sn1.LIZ));
        Function1<? super Long, Boolean> function1 = c497890JXs.LIZ;
        if (function1 != null) {
            this.b.xr(constants, function1);
        }
    }

    public C1644560smx(InterfaceC1644580smz service, InterfaceC1644590sn0 animService, InterfaceC1644400smh roomService, InterfaceC1605870rmY instance) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(animService, "animService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a = service;
        this.b = animService;
        this.c = roomService;
        this.d = instance;
    }

    @Override // X.InterfaceC1643890sls
    public final boolean M80(RevToolbarConstants constants, IRoom room, boolean z, RevResKeyEnum resKeyEnum) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(resKeyEnum, "resKeyEnum");
        if (this.a.Nq()) {
            if (vz(constants, room, z, resKeyEnum) == null && !this.a.VU(constants, room, z)) {
                return false;
            }
            return true;
        }
        return this.a.VU(constants, room, z);
    }

    @Override // X.InterfaceC1643890sls
    public final String vz(RevToolbarConstants constants, IRoom room, boolean z, RevResKeyEnum resKeyEnum) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(resKeyEnum, "resKeyEnum");
        if (this.a.Nq()) {
            return this.a.ZT0(constants, room, z).LIZ(resKeyEnum);
        }
        return null;
    }
}
