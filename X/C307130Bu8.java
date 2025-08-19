package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionStatus;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307130Bu8 extends C1627510sLS implements InterfaceC307140Bu9 {
    public static final C307120Bu7 e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, ThemedCompetitionStatus.UNKNOWN, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<IThemedCompetitionInfo> Zk1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, f[2]);
    }

    public final InterfaceC1162204Zt<ThemedCompetitionStatus> al1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C307130Bu8.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C307130Bu8.class, "status", "getStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C307130Bu8.class, "info", "getInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        e = new C307120Bu7();
    }
}
