package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0o2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1461890o2K extends AbstractC1461900o2L {
    public static final C1461940o2P d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<ShelfInfo> Zk1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractC1461890o2K.class, "shelfInfo", "getShelfInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
        d = new C1461940o2P();
    }
}
