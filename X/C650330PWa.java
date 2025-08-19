package X;

import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650330PWa extends C1627510sLS {
    public static final C268680AYd n;
    public static final /* synthetic */ KProperty<Object>[] o;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE h = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE i = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE k = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE l = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f1952m = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<Float> Zk1() {
        return (InterfaceC1162704Zy) this.f1952m.LIZ(this, o[11]);
    }

    public final InterfaceC1162704Zy<String> al1() {
        return (InterfaceC1162704Zy) this.j.LIZ(this, o[8]);
    }

    public final InterfaceC1162704Zy<C0AYX> bl1() {
        return (InterfaceC1162704Zy) this.g.LIZ(this, o[5]);
    }

    public final InterfaceC1162704Zy<C269780Aaz> cl1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, o[0]);
    }

    public final InterfaceC1162704Zy<Integer> dl1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, o[1]);
    }

    public final InterfaceC1162704Zy<C0PWW> el1() {
        return (InterfaceC1162704Zy) this.h.LIZ(this, o[6]);
    }

    public final InterfaceC1162704Zy<Integer> gl1() {
        return (InterfaceC1162704Zy) this.i.LIZ(this, o[7]);
    }

    public final InterfaceC1162204Zt<Integer> hl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, o[9]);
    }

    public final InterfaceC1162704Zy<Boolean> jl1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, o[3]);
    }

    public final long fl1() {
        Long value;
        C0PWW value2 = el1().getValue();
        if (value2 != null && (value = value2.e.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final String il1() {
        Integer value;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1 = gl1();
        if (interfaceC1162704ZyGl1 != null) {
            value = interfaceC1162704ZyGl1.getValue();
        } else {
            value = null;
        }
        int value2 = KtvComponentAudienceLogicWidget.OpenSource.AUTO.getValue();
        if (value != null && value.intValue() == value2) {
            return "auto";
        }
        int value3 = KtvComponentAudienceLogicWidget.OpenSource.CHORUS.getValue();
        if (value == null || value.intValue() != value3) {
            return null;
        }
        return "pk_chorus";
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C650330PWa.class, "ktvComponentCmd", "getKtvComponentCmd()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C650330PWa.class, "ktvComponentStatus", "getKtvComponentStatus()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C650330PWa.class, "enableVideoChorus", "getEnableVideoChorus()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C650330PWa.class, "isAudienceEnableSing", "isAudienceEnableSing()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C650330PWa.class, "curWaitingUserList", "getCurWaitingUserList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C650330PWa.class, "kSongSettingViewModel", "getKSongSettingViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C650330PWa.class, "ktvComponentUIContext", "getKtvComponentUIContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C650330PWa.class, "openSource", "getOpenSource()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C650330PWa.class, "fromSource", "getFromSource()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C650330PWa.class, "panelState", "getPanelState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C650330PWa.class, "panelTop", "getPanelTop()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C650330PWa.class, "ballRelativeY", "getBallRelativeY()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
        n = new C268680AYd();
    }

    public final void kl1(long j) {
        C0PWW value = el1().getValue();
        if (value != null) {
            value.d.setValue(Long.valueOf(j));
        }
    }
}
