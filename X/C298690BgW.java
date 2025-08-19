package X;

import com.bytedance.live.datacontext.ConstantKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0BgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298690BgW extends C1627510sLS {
    public static final C271160AdD f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public int d;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final Map<String, C271120Ad9> c = new LinkedHashMap();
    public final C951570alE e = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1702406ep<InterfaceC271150AdC> Zk1() {
        return (InterfaceC1702406ep) this.b.LIZ(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C298690BgW.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C298690BgW.class, "openAudienceMultiChorusSwitch", "getOpenAudienceMultiChorusSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        f = new C271160AdD();
    }
}
