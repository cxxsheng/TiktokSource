package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.navi.userinfo_p.UserInfoContextExtKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Unit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1640806Nv extends C1627510sLS implements InterfaceC1612340rwz {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final C951570alE b;
    public final InterfaceC1162704Zy<? extends Unit> c;
    public final C951570alE d;
    public final InterfaceC1162704Zy<? extends Unit> e;
    public final C951570alE f;
    public final InterfaceC1162704Zy<? extends IRoom> g;
    public final C951570alE h;
    public final InterfaceC1162704Zy<? extends Unit> i;

    @Override // X.InterfaceC1612340rwz
    public final InterfaceC1162704Zy<? extends Unit> FY() {
        return this.i;
    }

    @Override // X.InterfaceC1612340rwz
    public final InterfaceC1162704Zy<? extends Unit> Ra0() {
        return this.c;
    }

    @Override // X.InterfaceC1612340rwz
    public final InterfaceC1162704Zy<? extends IRoom> iC() {
        return this.g;
    }

    @Override // X.InterfaceC1612340rwz
    public final InterfaceC1162704Zy<? extends Unit> nK0() {
        return this.e;
    }

    @Override // X.InterfaceC1612340rwz
    public final void BS() {
        ALogger.d("UserInfoWidgetLifecycleContext", "notifyWidgetLoad");
        ((InterfaceC1162304Zu) this.b.LIZ(this, j[0])).setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1612340rwz
    public final void E50() {
        ALogger.d("UserInfoWidgetLifecycleContext", "notifyWidgetUnload");
        ((InterfaceC1162304Zu) this.h.LIZ(this, j[3])).setValue(Unit.INSTANCE);
    }

    @Override // X.InterfaceC1612340rwz
    public final void Gq0() {
        ALogger.d("UserInfoWidgetLifecycleContext", "notifyWidgetViewPrepared");
        ((InterfaceC1162304Zu) this.d.LIZ(this, j[1])).setValue(Unit.INSTANCE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1640806Nv.class, "_onWidgetLoad", "get_onWidgetLoad()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1640806Nv.class, "_onWidgetViewPrepared", "get_onWidgetViewPrepared()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1640806Nv.class, "_onWidgetRoomEnter", "get_onWidgetRoomEnter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1640806Nv.class, "_onWidgetUnload", "get_onWidgetUnload()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C1640806Nv() {
        C951570alE c951570alELIZ = UserInfoContextExtKt.LIZ(this);
        this.b = c951570alELIZ;
        KProperty<?>[] kPropertyArr = j;
        this.c = (InterfaceC1162704Zy) c951570alELIZ.LIZ(this, kPropertyArr[0]);
        C951570alE c951570alELIZ2 = UserInfoContextExtKt.LIZ(this);
        this.d = c951570alELIZ2;
        this.e = (InterfaceC1162704Zy) c951570alELIZ2.LIZ(this, kPropertyArr[1]);
        C951570alE c951570alELIZ3 = UserInfoContextExtKt.LIZ(this);
        this.f = c951570alELIZ3;
        this.g = (InterfaceC1162704Zy) c951570alELIZ3.LIZ(this, kPropertyArr[2]);
        C951570alE c951570alELIZ4 = UserInfoContextExtKt.LIZ(this);
        this.h = c951570alELIZ4;
        this.i = (InterfaceC1162704Zy) c951570alELIZ4.LIZ(this, kPropertyArr[3]);
    }

    @Override // X.InterfaceC1612340rwz
    public final void CG0(IRoom iRoom) {
        ALogger.d("UserInfoWidgetLifecycleContext", "notifyWidgetRoomEnter");
        ((InterfaceC1162304Zu) this.f.LIZ(this, j[2])).setValue(iRoom);
    }
}
