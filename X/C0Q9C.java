package X;

import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Q9C, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9C extends C1627510sLS implements InterfaceC670010Q9s {
    public static final C0Q9D e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, LinkmicSubtitleStatus.UNKNOWN, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, C21248617yr.LIZLLL(LinkmicSubtitleSettingStatus.class), AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<LinkmicSubtitleSettingStatus> Zk1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, f[2]);
    }

    public final InterfaceC1162204Zt<LinkmicSubtitleStatus> al1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0Q9C.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0Q9C.class, "status", "getStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0Q9C.class, "linkmicSubtitleSettingStatus", "getLinkmicSubtitleSettingStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        e = new C0Q9D();
    }
}
