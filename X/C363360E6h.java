package X;

import android.widget.FrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0E6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363360E6h {
    public static final /* synthetic */ KProperty[] LJ;
    public FrameLayout LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(227));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(226));
    public final Map<String, C354170Dno> LIZLLL = new LinkedHashMap();

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C363360E6h.class), "recyclerViewContainerViewMap", "getRecyclerViewContainerViewMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C363360E6h.class), "linearContainerViewMap", "getLinearContainerViewMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl2);
        LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }
}
