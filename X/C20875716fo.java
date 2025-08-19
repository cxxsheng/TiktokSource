package X;

import Y.AObjectS134S0000000_43;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20875716fo extends C1627510sLS implements InterfaceC20873116fO {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final InterfaceC1162704Zy<C785470Uko> b;
    public final C951570alE c;

    @Override // X.InterfaceC20873116fO
    public final InterfaceC1162704Zy<C785470Uko> qe1() {
        return this.b;
    }

    @Override // X.InterfaceC20873116fO
    public final InterfaceC1162204Zt<Map<String, C14P6>> Ic1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20875716fo.class, "renderFrames", "getRenderFrames()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public C20875716fo(InterfaceC1162704Zy<C785470Uko> forwardInfo) {
        Intrinsics.checkNotNullParameter(forwardInfo, "forwardInfo");
        this.b = forwardInfo;
        this.c = C1606420rnR.LIZ(this, MapsKt__MapsKt.emptyMap(), new AObjectS134S0000000_43(102));
    }
}
