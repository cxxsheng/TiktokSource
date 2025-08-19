package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06YA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YA extends C1627510sLS {
    public static final C06YG p;
    public static final /* synthetic */ KProperty<Object>[] q;
    public final boolean b = true;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public boolean g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final List<C06YP> k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f1206m;
    public final C951570alE n;
    public final C951570alE o;

    public final InterfaceC1162204Zt<Long> bl1() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, q[10]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, q[4]);
    }

    public final InterfaceC1162204Zt<Boolean> dl1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, q[3]);
    }

    public final InterfaceC1162204Zt<Boolean> el1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, q[2]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, q[1]);
    }

    public final InterfaceC1162204Zt<Boolean> gl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, q[0]);
    }

    public final boolean al1() {
        p.getClass();
        if (C06YG.LIZ() && dl1().getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public final void hl1() {
        cl1().setValue(Boolean.FALSE);
        Zk1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveVisibilityControlContext #  set enablePlayBackAbilityInMsg to ");
        sb.append(false);
        ALogger.i("enablePlayBackTag", StringBuilderCache.release(sb));
    }

    public final void Zk1() {
        if (this.g && cl1().getValue().booleanValue() && ((Boolean) ((InterfaceC1162304Zu) this.i.LIZ(this, q[5])).getValue()).booleanValue()) {
            if (!dl1().getValue().booleanValue()) {
                dl1().setValue(Boolean.TRUE);
            }
        } else {
            if (!dl1().getValue().booleanValue()) {
                return;
            }
            dl1().setValue(Boolean.FALSE);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C06YA.class, "isLocked", "isLocked()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C06YA.class, "viewVisible", "getViewVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C06YA.class, "playBackVisible", "getPlayBackVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C06YA.class, "enablePlayback", "getEnablePlayback()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C06YA.class, "enablePlayBackAbilityInMsg", "getEnablePlayBackAbilityInMsg()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C06YA.class, "enablePlayBackAbilityInShift", "getEnablePlayBackAbilityInShift()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C06YA.class, "playerViewVisibleTriggeredByUser", "getPlayerViewVisibleTriggeredByUser()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C06YA.class, "resetHideTaskEvent", "getResetHideTaskEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C06YA.class, "autoHideTaskEnable", "getAutoHideTaskEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C06YA.class, "controlAnimEndEvent", "getControlAnimEndEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C06YA.class, "customAnimDuration", "getCustomAnimDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        p = new C06YG();
    }

    public C06YA() {
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool2 = Boolean.TRUE;
        this.d = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = new ArrayList();
        this.l = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f1206m = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.o = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
    }

    public final void il1(boolean z) {
        if (z) {
            if (al1()) {
                ALogger.i("visibilityControlTag", "LiveVisibilityControlContext #  set playBackTetrisVisible true");
                el1().setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        ALogger.i("visibilityControlTag", "LiveVisibilityControlContext #  set playBackTetrisVisible false");
        el1().setValue(Boolean.FALSE);
    }

    public final void jl1(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("b change to  ");
        sb.append(z);
        ALogger.d("visibilityControlTag", StringBuilderCache.release(sb));
        fl1().setValue(Boolean.valueOf(z));
    }
}
