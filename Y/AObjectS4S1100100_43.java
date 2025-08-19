package Y;

import X.AbstractC21098317ac;
import X.AbstractC21098417ad;
import X.C17NQ;
import X.C20901916k2;
import X.C20912616ll;
import X.C21096217aH;
import X.C21096317aI;
import X.C21097917aY;
import X.C21098017aZ;
import X.C21098117aa;
import X.C21098517ae;
import X.C21223317um;
import X.InterfaceC1641620siD;
import X.InterfaceC20891216iJ;
import android.view.View;
import com.bytedance.android.live.profit.dress.api.LoadTriggeredBy;
import com.bytedance.android.live.profit.dress.config.ResourceLoadErrorType;
import com.bytedance.android.live.revlink.impl.multianchor.service.RevLinkPreloadService;
import com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkLynxWidget;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS4S1100100_43 implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$6(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        ((FeedPkLynxWidget) aObjectS4S1100100_43.l1).LJIL((View) obj, aObjectS4S1100100_43.j2, aObjectS4S1100100_43.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        ((FeedPkLynxWidget) aObjectS4S1100100_43.l1).LJIL((View) obj, aObjectS4S1100100_43.j2, aObjectS4S1100100_43.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) aObjectS4S1100100_43.l1;
        long j = aObjectS4S1100100_43.j2;
        String str = aObjectS4S1100100_43.s0;
        C17NQ createAnnieXCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        createAnnieXCardOrNull.LJ(new AObjectS4S1100100_43(feedPkLynxWidget, str, j, 4));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) aObjectS4S1100100_43.l1;
        long j = aObjectS4S1100100_43.j2;
        String str = aObjectS4S1100100_43.s0;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(new AObjectS4S1100100_43(feedPkLynxWidget, str, j, 5));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        RevLinkPreloadService revLinkPreloadService = (RevLinkPreloadService) aObjectS4S1100100_43.l1;
        long j = aObjectS4S1100100_43.j2;
        String str = aObjectS4S1100100_43.s0;
        Throwable th = (Throwable) obj;
        revLinkPreloadService.LJIILIIL = false;
        C20912616ll c20912616llLJJIJL = C20901916k2.LJJIJL();
        if (c20912616llLJJIJL != null) {
            c20912616llLJJIJL.LJIILJJIL(1, j, null, "", str, th);
        }
        InterfaceC20891216iJ interfaceC20891216iJ = revLinkPreloadService.LJIIJ;
        if (interfaceC20891216iJ != null) {
            interfaceC20891216iJ.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) aObjectS4S1100100_43.l1;
        long j = aObjectS4S1100100_43.j2;
        String str = aObjectS4S1100100_43.s0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS4S1100100_43(feedPkLynxWidget, str, j, 7));
        componentLifecycle.LIZJ(new AObjectS830S0100000_43(feedPkLynxWidget, 7));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        FeedPkLynxWidget feedPkLynxWidget = (FeedPkLynxWidget) aObjectS4S1100100_43.l1;
        long j = aObjectS4S1100100_43.j2;
        String str = aObjectS4S1100100_43.s0;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS4S1100100_43(feedPkLynxWidget, str, j, 6));
        componentLifecycle.LIZJ(new AObjectS830S0100000_43(feedPkLynxWidget, 6));
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS4S1100100_43 aObjectS4S1100100_43, Object obj) {
        LoadTriggeredBy loadTriggeredBy;
        AbstractC21098417ad it = (AbstractC21098417ad) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C21097917aY) {
            C21097917aY c21097917aY = (C21097917aY) it;
            String message = c21097917aY.LIZIZ;
            if (message == null) {
                Throwable th = c21097917aY.LIZJ;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
            }
            String strValueOf = String.valueOf(message);
            ResourceLoadErrorType resourceLoadErrorType = c21097917aY.LIZ;
            if (resourceLoadErrorType != ResourceLoadErrorType.NoResourceToLoad && (loadTriggeredBy = (LoadTriggeredBy) aObjectS4S1100100_43.l1) == LoadTriggeredBy.EnterRoom) {
                C21096217aH.LIZ.LJIIIIZZ(aObjectS4S1100100_43.s0, loadTriggeredBy, resourceLoadErrorType.getCode(), strValueOf);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to start load: dressId=");
                sb.append(aObjectS4S1100100_43.s0);
                sb.append(", msg=");
                sb.append(strValueOf);
                C21223317um.LIZJ(4, "DressResourceManager", StringBuilderCache.release(sb), null);
            }
        } else if (!(it instanceof C21098117aa)) {
            if (it instanceof C21098017aZ) {
                C21098017aZ c21098017aZ = (C21098017aZ) it;
                if (c21098017aZ.LIZ.LIZIZ()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - aObjectS4S1100100_43.j2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load profile dress resource finished: dressId=");
                    sb2.append(aObjectS4S1100100_43.s0);
                    sb2.append(", allLocally=");
                    sb2.append(c21098017aZ.LIZ.LIZ());
                    sb2.append(", cost=");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append("ms, description=");
                    sb2.append(c21098017aZ.LIZ.LIZJ());
                    C21223317um.LIZJ(4, "DressResourceManager", StringBuilderCache.release(sb2), null);
                    if (!c21098017aZ.LIZ.LIZ()) {
                        Map<String, AbstractC21098317ac<?>> map = c21098017aZ.LIZ.LIZ;
                        if (!map.isEmpty()) {
                            Iterator<Map.Entry<String, AbstractC21098317ac<?>>> it2 = map.entrySet().iterator();
                            while (it2.hasNext()) {
                                if (it2.next().getValue() instanceof C21098517ae) {
                                    C21096217aH.LIZ.LJIIIIZZ(aObjectS4S1100100_43.s0, (LoadTriggeredBy) aObjectS4S1100100_43.l1, ResourceLoadErrorType.DownloadPartFailed.getCode(), c21098017aZ.LIZ.LIZJ());
                                    return it;
                                }
                            }
                        }
                        C21096217aH c21096217aH = C21096217aH.LIZ;
                        String dressId = aObjectS4S1100100_43.s0;
                        LoadTriggeredBy triggeredBy = (LoadTriggeredBy) aObjectS4S1100100_43.l1;
                        Intrinsics.checkNotNullParameter(dressId, "dressId");
                        Intrinsics.checkNotNullParameter(triggeredBy, "triggeredBy");
                        C21096317aI c21096317aILIZJ = C21096217aH.LIZJ(c21096217aH, true, dressId, triggeredBy, jCurrentTimeMillis, 0, null, 96);
                        C21096217aH.LJI("ttlive_dress_resource_load_status_all", c21096317aILIZJ.LIZ, c21096317aILIZJ.LIZIZ, c21096317aILIZJ.LIZJ);
                        return it;
                    }
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return it;
    }

    public AObjectS4S1100100_43(Object obj, String str, long j, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.j2 = j;
    }
}
