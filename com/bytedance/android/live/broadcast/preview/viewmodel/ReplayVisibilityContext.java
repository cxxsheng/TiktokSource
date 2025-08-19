package com.bytedance.android.live.broadcast.preview.viewmodel;

import X.C1606420rnR;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class ReplayVisibilityContext extends StartLiveVisibilityContext {
    public static final /* synthetic */ KProperty<Object>[] L0;
    public int H0;
    public final String U = "ReplayVisibilityContext";
    public final C951570alE V;
    public final C951570alE W;

    /* renamed from: X, reason: collision with root package name */
    public Long f5632X;

    /* renamed from: Y, reason: collision with root package name */
    public final List<User> f5633Y;
    public final List<User> Z;

    @Override // com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext
    public final void Cl1() {
        Wl1();
    }

    @Override // com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext
    public final void Dl1() {
        Wl1();
    }

    public final InterfaceC1162704Zy<Episode> getEpisode() {
        return (InterfaceC1162704Zy) this.W.LIZ(this, L0[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReplayVisibilityContext.class, "selectedStartLiveVisibility", "getSelectedStartLiveVisibility()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReplayVisibilityContext.class, "episode", "getEpisode()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        L0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public ReplayVisibilityContext() {
        C951570alE c951570alELIZ = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
        this.V = c951570alELIZ;
        this.W = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.f5633Y = new ArrayList();
        this.Z = new ArrayList();
        RxUtilKt.LJIIJ(((InterfaceC1162204Zt) c951570alELIZ.LIZ(this, L0[0])).onValueChanged(), "ReplayVisibilityContext", new ALambdaS914S0100000_30(this, 245));
    }

    public final void Wl1() {
        rl1().getValue().clear();
        rl1().getValue().addAll(this.f5633Y);
        sl1().setValue(Integer.valueOf(((ArrayList) this.f5633Y).size()));
        tl1().getValue().clear();
        tl1().getValue().addAll(this.Z);
        ul1().setValue(Integer.valueOf(((ArrayList) this.Z).size()));
    }

    @Override // com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext
    public final boolean Ql1(List<? extends User> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.f5633Y).clear();
        ((ArrayList) this.f5633Y).addAll(list);
        return true;
    }

    @Override // com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext
    public final boolean Rl1(List<? extends User> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.Z).clear();
        ((ArrayList) this.Z).addAll(list);
        return true;
    }
}
