package com.bytedance.android.livesdk.interactivity.interactive;

import X.C1606420rnR;
import X.C1615840s2d;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class EpisodeInteractiveContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(481));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(485));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(483));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(479));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(477));
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.i.LIZ(this, j[7]);
    }

    public final InterfaceC1162704Zy<C1615840s2d> al1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, j[1]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, j[6]);
    }

    public EpisodeInteractiveContext() {
        Boolean bool = Boolean.FALSE;
        this.g = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EpisodeInteractiveContext.class, "interactiveStorage", "getInteractiveStorage()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "liveInteractiveInfo", "getLiveInteractiveInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "liveInteractiveAnnieXInfo", "getLiveInteractiveAnnieXInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "episodeInteractiveInfo", "getEpisodeInteractiveInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "episodeInteractiveAnnieXInfo", "getEpisodeInteractiveAnnieXInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "firstShowHasFirstResume", "getFirstShowHasFirstResume()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "isInteractConfigExist", "isInteractConfigExist()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(EpisodeInteractiveContext.class, "enableInteractive", "getEnableInteractive()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }
}
