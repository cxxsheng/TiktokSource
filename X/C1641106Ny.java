package X;

import Y.AActionS571S0100000_3;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1641106Ny extends C1627510sLS {
    public static final C1555905wI f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, MapsKt__MapsKt.emptyMap(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, MapsKt__MapsKt.emptyMap(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162204Zt<Map<ExtendedToolbarButton, Function0<View>>> Zk1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, g[2]);
    }

    public final InterfaceC1162704Zy<View.OnTouchListener> al1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, g[3]);
    }

    public final InterfaceC1162204Zt<Map<InterfaceC15989067s, InterfaceC1939807c1>> bl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1641106Ny.class, "liveCore", "getLiveCore()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1641106Ny.class, "roomPlaceHolders", "getRoomPlaceHolders()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1641106Ny.class, "externalViewForButton", "getExternalViewForButton()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1641106Ny.class, "interceptViewTouchListener", "getInterceptViewTouchListener()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        f = new C1555905wI();
    }

    public C1641106Ny() throws Throwable {
        Yk1().subscribe(new AActionS571S0100000_3(this, 13));
    }
}
