package X;

import com.bytedance.android.live.profit.lottery.LotteryPluginStore;
import com.bytedance.android.live.profit.lottery.LotteryScope;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17QX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QX implements C07VH, C17R1 {
    public final LotteryScope a;
    public final C21070117Qq b;
    public final LotteryPluginStore c;
    public final InterfaceC1605870rmY d;

    @Override // X.C17R1
    public final InterfaceC1616790s4A<Unit> DA() {
        return this.b.DA();
    }

    @Override // X.C17R1
    public final InterfaceC1616790s4A<JSONObject> Dy() {
        return this.b.Dy();
    }

    @Override // X.C17R1
    public final InterfaceC1162704Zy<? extends InterfaceC1476180oPN> VH0() {
        return this.b.VH0();
    }

    @Override // X.C17R1
    public final InterfaceC1162204Zt<? extends ParticipateStatus> fr0() {
        return this.b.fr0();
    }

    @Override // X.C17R1
    public final InterfaceC1616790s4A<Unit> gj0() {
        return this.b.gj0();
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17R1
    public final InterfaceC1525905rS w21() {
        return this.c;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.d.LIZJ(this.a, C17R1.class);
    }

    public C17QX(LotteryScope myScope, C21070117Qq ctx, LotteryPluginStore pluginStore, InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(pluginStore, "pluginStore");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = myScope;
        this.b = ctx;
        this.c = pluginStore;
        this.d = inst;
    }
}
