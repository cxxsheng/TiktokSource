package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.HashMap;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q6T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q6T {
    public static final C0Q6T LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0Q6T.class, "livePkTaskScoreWebp", "getLivePkTaskScoreWebp()Ljava/util/HashMap;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0Q6T.class, "livePkTeamTaskOptType", "getLivePkTeamTaskOptType()I", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0Q6T.class, "livePkTeamTaskReset", "getLivePkTeamTaskReset()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LIZIZ = kPropertyArr;
        LIZ = new C0Q6T();
        HashMap map = new HashMap();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        C0Q60 c0q60 = new C0Q60("pk_task_score_webp", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_pk_team_task_opt_type", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_pk_team_task_reset", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
