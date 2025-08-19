package X;

import android.content.Context;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1567305y8 extends C1567205y7 {
    public final InterfaceC1572905z2 LJIIJ;
    public C1641106Ny LJIIJJI;
    public final Lazy LJIIL;

    @Override // X.C1567205y7, com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext, com.bytedance.android.live.core.tetris.layer.LayerContext
    public final InterfaceC1572905z2 LIZ() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567305y8(Context context, DataCenter dataCenter, AbilityCenter abilityCenter) {
        super(context, dataCenter, abilityCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(abilityCenter, "abilityCenter");
        this.LJIIJ = abilityCenter;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 457));
    }
}
