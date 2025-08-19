package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0BzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310440BzT extends C1627510sLS {
    public static final C310390BzO d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public static final Set<Integer> f;
    public static final Set<Integer> g;
    public final C951570alE b = C1606420rnR.LIZ(this, new LinkedHashSet(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    public final InterfaceC1162204Zt<Set<Integer>> bl1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, e[0]);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0BzO] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C310440BzT.class, "playModes", "getPlayModes()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C310440BzT.class, "addPlayModeEvent", "getAddPlayModeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new Object() { // from class: X.0BzO
        };
        Integer numValueOf = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
        f = SetsKt__SetsKt.setOf((Object[]) new Integer[]{8, 9, 10, numValueOf, 21, 23});
        g = SetsKt__SetsKt.setOf((Object[]) new Integer[]{8, 9, 10, numValueOf, 21});
    }

    public final void al1() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Integer> it = bl1().getValue().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (f.contains(Integer.valueOf(iIntValue))) {
                linkedHashSet.add(Integer.valueOf(iIntValue));
            }
        }
        bl1().getValue().clear();
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPerformanceManager.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        ((IPerformanceManager) iServiceLJIIJ).onMultiModuleStop("play_mode");
        bl1().getValue().addAll(linkedHashSet);
    }

    public final void Zk1(int i) {
        if (!bl1().getValue().contains(Integer.valueOf(i))) {
            bl1().getValue().add(Integer.valueOf(i));
        }
        C312620C7d.LJFF(CollectionsKt___CollectionsKt.toIntArray(bl1().getValue()));
    }

    public final void cl1(int i) {
        bl1().getValue().remove(Integer.valueOf(i));
        C312620C7d.LJFF(CollectionsKt___CollectionsKt.toIntArray(bl1().getValue()));
    }
}
