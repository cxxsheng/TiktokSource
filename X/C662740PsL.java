package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0PsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662740PsL extends C1627510sLS implements InterfaceC1593920rTH {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;

    @Override // X.InterfaceC1593920rTH
    public final boolean oR0() {
        return isCleared();
    }

    @Override // X.InterfaceC1593920rTH
    public final InterfaceC1162704Zy<Map<String, HighlightItem>> J80() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, h[0]);
    }

    @Override // X.InterfaceC1593920rTH
    public final InterfaceC1162204Zt<Integer> Qm() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, h[4]);
    }

    @Override // X.InterfaceC1593920rTH
    public final InterfaceC1162204Zt<Boolean> ja0() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, h[3]);
    }

    @Override // X.InterfaceC1593920rTH
    public final InterfaceC1616790s4A<HighlightItem> mO() {
        return (InterfaceC1616790s4A) this.c.LIZ(this, h[2]);
    }

    @Override // X.InterfaceC1593920rTH
    public final InterfaceC1162204Zt<Boolean> o60() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, h[5]);
    }

    @Override // X.InterfaceC1593920rTH
    public final InterfaceC1162204Zt<Integer> v50() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, h[6]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C662740PsL.class, "reviewingPinAndQAHighlightItems", "getReviewingPinAndQAHighlightItems()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C662740PsL.class, "displayingPinAndQAHighLightItems", "getDisplayingPinAndQAHighLightItems()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C662740PsL.class, "itemDisplayEndEvent", "getItemDisplayEndEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C662740PsL.class, "isPinContainerShown", "isPinContainerShown()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C662740PsL.class, "pinContainerBottom", "getPinContainerBottom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C662740PsL.class, "isAnnouncementShown", "isAnnouncementShown()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C662740PsL.class, "announcementBottom", "getAnnouncementBottom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public C662740PsL() {
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        Boolean bool = Boolean.FALSE;
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, Integer.valueOf(C0Q3R.LJ), AFLambdaS390S0000000_32.get$arr$(332));
    }
}
