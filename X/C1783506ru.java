package X;

import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1783506ru extends C1627510sLS {
    public static final C1783606rv d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = ConstantKt.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE c = C1606420rnR.LIZ(this, CollectionsKt__CollectionsKt.emptyList(), AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<List<LiveRoomPermission>> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    public final InterfaceC1702306eo<Boolean> al1() {
        return (InterfaceC1702306eo) this.b.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1783506ru.class, "shouldRefinePermission", "getShouldRefinePermission()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1783506ru.class, "currentPermissions", "getCurrentPermissions()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new C1783606rv();
    }
}
