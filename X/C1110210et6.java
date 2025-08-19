package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0et6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110210et6 implements InterfaceC1110430etS {
    public static String LIZ(C1110350etK c1110350etK) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1110350etK.LIZLLL.LIZ);
        sb.append('_');
        sb.append(c1110350etK.LIZLLL.getEnterFrom());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        DmtToast.makeNeutralToast(ActivityStack.getTopActivity(), "已经添加过了", 0).show();
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LJIILIIL(sceneInfo);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LJIILIIL(sceneInfo);
                }
            }
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
        AppWidgetKey appWidgetKeyLIZIZ;
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
        if (Intrinsics.areEqual(desktopAppStatusChangeInfo.LIZJ, "install") && (appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(desktopAppStatusChangeInfo.LIZIZ)) != null) {
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZIZ().getClass();
            if (!InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ)) {
                return;
            }
        }
        C1110190et4.LJI(desktopAppStatusChangeInfo.LIZ, desktopAppStatusChangeInfo.LIZIZ, desktopAppStatusChangeInfo.LIZJ, desktopAppStatusChangeInfo.LIZLLL, desktopAppStatusChangeInfo.LJ, desktopAppStatusChangeInfo.LJFF, desktopAppStatusChangeInfo.LJI, desktopAppStatusChangeInfo.LJII, desktopAppStatusChangeInfo.LJIIIIZZ, desktopAppStatusChangeInfo.LJIIIZ);
        Collection<CopyOnWriteArrayList<InterfaceC1110430etS>> collectionValues = C1109870esY.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) it.next();
            if (copyOnWriteArrayList != null) {
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1110430etS) it2.next()).LJIJI(desktopAppStatusChangeInfo);
                }
            }
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LIZIZ(C1110350etK sceneInfo, String failType) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(failType, "failType");
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LIZIZ(sceneInfo, failType);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LIZIZ(sceneInfo, failType);
                }
            }
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        C1110190et4.LJIIJ(desktopAppStrategyInfo.LJ, desktopAppStrategyInfo.LJFF, desktopAppStrategyInfo.LIZLLL, desktopAppStrategyInfo.LIZ, desktopAppStrategyInfo.LIZIZ, desktopAppStrategyInfo.LIZJ, desktopAppStrategyInfo.LJI, sceneInfo.LIZLLL.LJFF, sceneInfo.LJ);
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LJ(sceneInfo, desktopAppStrategyInfo);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LJ(sceneInfo, desktopAppStrategyInfo);
                }
            }
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
        C1110190et4.LJIIIIZZ(desktopAppGuideClickInfo.LJFF, desktopAppGuideClickInfo.LJI, desktopAppGuideClickInfo.LJ, desktopAppGuideClickInfo.LIZ, desktopAppGuideClickInfo.LIZIZ, desktopAppGuideClickInfo.LIZLLL, desktopAppGuideClickInfo.LIZJ, desktopAppGuideClickInfo.LJII, sceneInfo.LIZLLL.LJFF, sceneInfo.LJ);
        C811960VmR.LIZ(sceneInfo.LIZLLL, desktopAppGuideClickInfo.LIZJ);
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LJFF(sceneInfo, desktopAppGuideClickInfo);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LJFF(sceneInfo, desktopAppGuideClickInfo);
                }
            }
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        C1110190et4.LJFF(desktopAppStrategyInfo.LJ, desktopAppStrategyInfo.LJFF, desktopAppStrategyInfo.LIZ, desktopAppStrategyInfo.LIZIZ, desktopAppStrategyInfo.LIZJ, sceneInfo.LIZLLL.LJFF, desktopAppStrategyInfo.LJI);
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LJII(sceneInfo, desktopAppStrategyInfo);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LJII(sceneInfo, desktopAppStrategyInfo);
                }
            }
        }
        C1110830eu6.LIZIZ(sceneInfo.LIZLLL, "show");
        C811960VmR.LIZ(sceneInfo.LIZLLL, "show");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
        C1110190et4.LJ(desktopAppGuideClickInfo.LJFF, desktopAppGuideClickInfo.LJI, desktopAppGuideClickInfo.LIZ, desktopAppGuideClickInfo.LIZIZ, desktopAppGuideClickInfo.LIZLLL, desktopAppGuideClickInfo.LIZJ, sceneInfo.LIZLLL.LJFF, desktopAppGuideClickInfo.LJII);
        C811960VmR.LIZ(sceneInfo.LIZLLL, desktopAppGuideClickInfo.LIZJ);
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LJIILJJIL(sceneInfo, desktopAppGuideClickInfo);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LJIILJJIL(sceneInfo, desktopAppGuideClickInfo);
                }
            }
        }
        C1110830eu6.LIZIZ(sceneInfo.LIZLLL, "consume");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList = C1109870esY.LIZIZ.get(sceneInfo.LIZLLL.LIZ);
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1110430etS> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1110430etS next = it.next();
                if (next != null) {
                    next.LJIILLIIL(sceneInfo, desktopAppStrategyInfo);
                }
            }
        }
        CopyOnWriteArrayList<InterfaceC1110430etS> copyOnWriteArrayList2 = C1109870esY.LIZIZ.get(LIZ(sceneInfo));
        if (copyOnWriteArrayList2 != null) {
            Iterator<InterfaceC1110430etS> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                InterfaceC1110430etS next2 = it2.next();
                if (next2 != null) {
                    next2.LJIILLIIL(sceneInfo, desktopAppStrategyInfo);
                }
            }
        }
        C1110830eu6.LIZIZ(sceneInfo.LIZLLL, "hide");
    }
}
