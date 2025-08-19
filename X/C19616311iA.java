package X;

import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.11iA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19616311iA extends C1627510sLS {
    public static final C19616511iC h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public static volatile C19616311iA j;
    public final Set<String> b = new LinkedHashSet();
    public final Set<String> c = new LinkedHashSet();
    public final Set<String> d = new LinkedHashSet();
    public final Map<String, List<PlatformSupportPkg>> e = new LinkedHashMap();
    public final C951570alE f;
    public final C951570alE g;

    public final InterfaceC1162204Zt<String> Zk1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, i[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C19616311iA.class, "hasDownloadedGame", "getHasDownloadedGame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C19616311iA.class, "downloadedGameIconUri", "getDownloadedGameIconUri()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C19616311iA.class, "hasDownloadingGame", "getHasDownloadingGame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C19616311iA.class, "isAutoDownload", "isAutoDownload()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C19616311iA.class, "manualPauseGame", "getManualPauseGame()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        h = new C19616511iC();
    }

    public C19616311iA() {
        Boolean bool = Boolean.FALSE;
        this.f = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    }
}
