package X;

import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.17Qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21070117Qq extends C1627510sLS implements C17R1 {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE d = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE f = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE j = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE k = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE l = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f4429m = C1606420rnR.LIZ(this, ParticipateStatus.NOTPARTICIPATED, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    @Override // X.C17R1
    public final InterfaceC1525905rS w21() {
        throw new NotImplementedError("Should not be used by Lottery implementation");
    }

    @Override // X.C17R1
    public final InterfaceC1616790s4A<Unit> DA() {
        return (InterfaceC1616790s4A) this.l.LIZ(this, o[10]);
    }

    @Override // X.C17R1
    public final InterfaceC1616790s4A<JSONObject> Dy() {
        return (InterfaceC1616790s4A) this.n.LIZ(this, o[12]);
    }

    @Override // X.C17R1
    public final InterfaceC1162704Zy<Lottery> VH0() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, o[0]);
    }

    public final InterfaceC1616790s4A<C1485810oeu> Zk1() {
        return (InterfaceC1616790s4A) this.i.LIZ(this, o[7]);
    }

    public final InterfaceC1616790s4A<Integer> al1() {
        return (InterfaceC1616790s4A) this.h.LIZ(this, o[6]);
    }

    @Override // X.C17R1
    public final InterfaceC1162204Zt<ParticipateStatus> fr0() {
        return (InterfaceC1162204Zt) this.f4429m.LIZ(this, o[11]);
    }

    @Override // X.C17R1
    public final InterfaceC1616790s4A<Unit> gj0() {
        return (InterfaceC1616790s4A) this.g.LIZ(this, o[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21070117Qq.class, "currentLottery", "getCurrentLottery()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21070117Qq.class, "lotteryInfoSyncData", "getLotteryInfoSyncData()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C21070117Qq.class, "hasLotteryPermission", "getHasLotteryPermission()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C21070117Qq.class, "onSubmit", "getOnSubmit()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C21070117Qq.class, "onDismissIcon", "getOnDismissIcon()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C21070117Qq.class, "onToolbarButtonClick", "getOnToolbarButtonClick()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C21070117Qq.class, "onIconClick", "getOnIconClick()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C21070117Qq.class, "onFinish", "getOnFinish()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C21070117Qq.class, "onRefresh", "getOnRefresh()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C21070117Qq.class, "onReject", "getOnReject()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C21070117Qq.class, "onHidePanel", "getOnHidePanel()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C21070117Qq.class, "curCandidateState", "getCurCandidateState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C21070117Qq.class, "onPopupSchemaFailed", "getOnPopupSchemaFailed()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl13);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13};
    }
}
