package X;

import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C20876016fr extends C1627510sLS {
    public static final C20872116fE d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final InterfaceC20901816k1 b;
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public final InterfaceC1702406ep<InterfaceC20872216fF> Zk1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, e[0]);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.16fE] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20876016fr.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
        d = new Object() { // from class: X.16fE
        };
    }

    public C20876016fr(InterfaceC20901816k1 interfaceC20901816k1) {
        this.b = interfaceC20901816k1;
    }

    public final void al1(long j) {
        if (j == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        C20871916fC.LIZ(d);
        sb.append("MultiLinkControlContext");
        sb.append('_');
        sb.append(j);
        C20974516vk.LIZ(this, StringBuilderCache.release(sb), this.b);
    }
}
