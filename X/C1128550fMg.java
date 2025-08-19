package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128550fMg extends C1128560fMh implements InterfaceC1128810fN6 {
    public final String k;
    public final C1128420fMT l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2940m;
    public final C1126380fJB n;

    @Override // X.C1128560fMh, X.InterfaceC1126420fJF
    public final String getEnterFrom() {
        return "allowance_flow_page";
    }

    @Override // X.C1128560fMh
    public final String LLZ() {
        return this.k;
    }

    @Override // X.C1128560fMh
    public final C1128420fMT LLZLLLL() {
        return this.l;
    }

    @Override // X.C1128560fMh, X.InterfaceC1126760fJn
    public final void startPendantCount() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPendantCount failed, enableLoop=");
        sb.append(false);
        sb.append(", blockPendantShow=");
        sb.append(false);
        sb.append(", isPendantShow=");
        sb.append(this.f2940m);
        ALog.i("ShoppingInnerPresenter", StringBuilderCache.release(sb));
    }

    @Override // X.C1128560fMh, X.InterfaceC1129150fNe
    public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return true;
    }

    @Override // X.C1128560fMh, X.InterfaceC1128400fMR
    public final <T extends IGoldPendantAbility> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.n.query(clazz);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1128550fMg(C1128420fMT pipelineConfig) {
        super(pipelineConfig);
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        this.k = "shopping_allowance";
        this.l = pipelineConfig;
        C1126380fJB c1126380fJB = new C1126380fJB();
        this.n = c1126380fJB;
        c1126380fJB.LJJIJL(InterfaceC1126420fJF.class, this);
        c1126380fJB.LJJIJL(InterfaceC1128810fN6.class, this);
        c1126380fJB.LJJIJL(InterfaceC1126760fJn.class, this);
        c1126380fJB.LJJIJL(InterfaceC1126420fJF.class, this);
        c1126380fJB.LJJIJL(InterfaceViewOnClickListenerC1651106Ru.class, new C1128880fND(c1126380fJB));
        c1126380fJB.LJJIJL(InterfaceViewOnClickListenerC1127150fKQ.class, new C1126270fJ0(c1126380fJB));
        c1126380fJB.LJJIJL(InterfaceViewOnClickListenerC1650906Rs.class, new C1126170fIq(c1126380fJB));
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LJJLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        super.LJJLJ(layerContext, viewHolder, showCallback);
        this.f2940m = true;
        startPendantCount();
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLJ(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> hideCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(hideCallback, "hideCallback");
        super.LLLLJ(layerContext, viewHolder, hideCallback);
        this.f2940m = false;
        stopPendantCount();
    }

    @Override // X.AbstractC1128570fMi, X.InterfaceC1129150fNe
    public final void LLLLLIL(InterfaceC1128610fMm layerContext, C1128120fLz viewHolder, Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        super.LLLLLIL(layerContext, viewHolder, showCallback);
        this.f2940m = true;
        startPendantCount();
    }
}
