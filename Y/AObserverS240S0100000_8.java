package Y;

import X.C1016980cSj;
import X.C384410EvU;
import X.InterfaceC384630Evq;
import androidx.lifecycle.Observer;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.history.SkyLightHistoryViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.KMPSkyLightOperationViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.paster.vm.SkyLightPasterViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.lego.RelationMainPageLegoTask;
import com.ss.android.ugc.aweme.common.lego.RelationMainPageLegoTask$onTabChange$1;
import com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager;
import com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$darkModeChangeListener$1$1;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.xtab.newtab.component.KMPRevisitComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public class AObserverS240S0100000_8 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
        }
    }

    public AObserverS240S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$8(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        ((Boolean) obj).booleanValue();
        BuildersKt__Builders_commonKt.launch$default(((TabBadgeStyleMonitorManager) aObserverS240S0100000_8.l0).LIZIZ, Dispatchers.getMain(), null, new TabBadgeStyleMonitorManager$darkModeChangeListener$1$1((TabBadgeStyleMonitorManager) aObserverS240S0100000_8.l0, null), 2, null);
    }

    public static final void onChanged$0(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            SkyLightAppointmentViewModel skyLightAppointmentViewModel = (SkyLightAppointmentViewModel) aObserverS240S0100000_8.l0;
            if (skyLightAppointmentViewModel.LIZJ) {
                skyLightAppointmentViewModel.LIZJ = false;
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    return;
                }
                ((SkyLightAppointmentViewModel) aObserverS240S0100000_8.l0).LJI();
            }
        }
    }

    public static final void onChanged$1(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            SkyLightHistoryViewModel skyLightHistoryViewModel = (SkyLightHistoryViewModel) aObserverS240S0100000_8.l0;
            if (skyLightHistoryViewModel.LIZIZ) {
                skyLightHistoryViewModel.LIZIZ = false;
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    return;
                }
                ((SkyLightHistoryViewModel) aObserverS240S0100000_8.l0).LJI();
            }
        }
    }

    public static final void onChanged$3(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            ((KMPSkyLightOperationViewModel) aObserverS240S0100000_8.l0).LIZJ = bool.booleanValue();
            KMPSkyLightOperationViewModel kMPSkyLightOperationViewModel = (KMPSkyLightOperationViewModel) aObserverS240S0100000_8.l0;
            if (kMPSkyLightOperationViewModel.LJFF) {
                kMPSkyLightOperationViewModel.LJFF = false;
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    return;
                }
                KMPSkyLightOperationViewModel kMPSkyLightOperationViewModel2 = (KMPSkyLightOperationViewModel) aObserverS240S0100000_8.l0;
                kMPSkyLightOperationViewModel2.getClass();
                ICommonOperationViewModel.DefaultImpls.LIZIZ(kMPSkyLightOperationViewModel2);
            }
        }
    }

    public static final void onChanged$4(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            SkyLightPasterViewModel skyLightPasterViewModel = (SkyLightPasterViewModel) aObserverS240S0100000_8.l0;
            if (skyLightPasterViewModel.LIZIZ) {
                skyLightPasterViewModel.LIZIZ = false;
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    return;
                }
                ((SkyLightPasterViewModel) aObserverS240S0100000_8.l0).LJI();
            }
        }
    }

    public static final void onChanged$5(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            SkylightTabsViewModel skylightTabsViewModel = (SkylightTabsViewModel) aObserverS240S0100000_8.l0;
            if (skylightTabsViewModel.LIZJ) {
                skylightTabsViewModel.LIZJ = false;
                skylightTabsViewModel.LJII();
            }
            SkylightTabsViewModel skylightTabsViewModel2 = (SkylightTabsViewModel) aObserverS240S0100000_8.l0;
            if (skylightTabsViewModel2.LIZIZ) {
                skylightTabsViewModel2.LIZIZ = false;
            } else {
                bool.booleanValue();
                skylightTabsViewModel2.LJII();
            }
        }
    }

    public static final void onChanged$6(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            C384410EvU c384410EvU = (C384410EvU) aObserverS240S0100000_8.l0;
            if (c384410EvU.LJFF) {
                c384410EvU.LJFF = false;
            } else {
                if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    return;
                }
                ((C384410EvU) aObserverS240S0100000_8.l0).LJI();
            }
        }
    }

    public static final void onChanged$2(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            SkyLightOftenWatchViewModel skyLightOftenWatchViewModel = (SkyLightOftenWatchViewModel) aObserverS240S0100000_8.l0;
            if (skyLightOftenWatchViewModel.LIZIZ) {
                skyLightOftenWatchViewModel.LIZIZ = false;
                return;
            }
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            ((SkyLightOftenWatchViewModel) aObserverS240S0100000_8.l0).LJII();
            if (!((SkyLightOftenWatchViewModel) aObserverS240S0100000_8.l0).LJI()) {
                return;
            }
            ((SkyLightOftenWatchViewModel) aObserverS240S0100000_8.l0).LJIIIIZZ.getValue().LJ = true;
            KMPLiveTabMobHelper.LJII("my_history_live_cover");
        }
    }

    public static final void onChanged$7(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        C1016980cSj it = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationMainPageLegoTask relationMainPageLegoTask = (RelationMainPageLegoTask) aObserverS240S0100000_8.l0;
        relationMainPageLegoTask.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mainPage onTabChange ");
        sb.append(it.LIZ);
        sb.append(" -> ");
        sb.append(it.LIZIZ);
        RelationLog.i("relation_log", StringBuilderCache.release(sb));
        String str = it.LIZ;
        if (str != null && str.length() != 0 && !relationMainPageLegoTask.b) {
            relationMainPageLegoTask.b = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new RelationMainPageLegoTask$onTabChange$1(null), 3, null);
        }
    }

    public static final void onChanged$9(AObserverS240S0100000_8 aObserverS240S0100000_8, Object obj) {
        Integer num = (Integer) obj;
        int i = ((KMPRevisitComponent) aObserverS240S0100000_8.l0).D;
        if (num != null && num.intValue() == i) {
            return;
        }
        KMPRevisitComponent kMPRevisitComponent = (KMPRevisitComponent) aObserverS240S0100000_8.l0;
        Intrinsics.checkNotNull(num);
        kMPRevisitComponent.D = num.intValue();
        KMPRevisitComponent kMPRevisitComponent2 = (KMPRevisitComponent) aObserverS240S0100000_8.l0;
        InterfaceC384630Evq interfaceC384630EvqLIZ = kMPRevisitComponent2.L.LIZ();
        if (interfaceC384630EvqLIZ == null || !interfaceC384630EvqLIZ.LJ()) {
            return;
        }
        QmiHandler.removeCallbacks2(kMPRevisitComponent2.b, kMPRevisitComponent2.l);
        kMPRevisitComponent2.b.postDelayed(kMPRevisitComponent2.l, kMPRevisitComponent2.k);
    }
}
