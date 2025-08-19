package X;

import Y.AObjectS146S0100000_6;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityGsExperiment;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchPoiSmartLoadmoreConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SmartLoadmoreConfig;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z6I, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z6I extends CachalotFeedViewModule {
    public C1210670hV8 u;

    public C0Z6I() {
        super(null);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0hYY] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final C0Z7B VS() {
        String strLJFF;
        final boolean enable;
        Integer triggerRemainRank;
        C0ZHL c0zhlB0 = B0();
        final String packageName = null;
        if (c0zhlB0 != null) {
            strLJFF = C897930Z4i.LJFF(c0zhlB0);
        } else {
            strLJFF = null;
        }
        if (Intrinsics.areEqual(strLJFF, "poi")) {
            final SmartLoadmoreConfig smartLoadmoreConfig = (SmartLoadmoreConfig) SearchPoiSmartLoadmoreConfig.LIZ.getValue();
            final int iIntValue = 0;
            if (smartLoadmoreConfig != null && (enable = smartLoadmoreConfig.getEnable())) {
                if (smartLoadmoreConfig != null) {
                    packageName = smartLoadmoreConfig.getPackageName();
                }
                if (smartLoadmoreConfig != null && (triggerRemainRank = smartLoadmoreConfig.getTriggerRemainRank()) != null) {
                    iIntValue = triggerRemainRank.intValue();
                }
                return new C0Z7B(enable, new C0Z7C() { // from class: X.0hYY
                    @Override // X.C0Z7C
                    public final boolean LIZJ(int i, int i2) {
                        int i3;
                        if (!enable || (i3 = iIntValue) <= 0 || (i2 - i) - 1 > i3) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
                    @Override // X.C0Z7C
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C0Z7N r8, X.C0Z7Q r9) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "baseLoadmoreInfo"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.lang.String r0 = "customLoadmoreCallback"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            X.0Z6I r0 = r7.LIZ
                            X.0ZHL r2 = r0.B0()
                            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SmartLoadmoreConfig r0 = r2
                            if (r0 == 0) goto Lc8
                            if (r2 == 0) goto Lc8
                            X.0Z6I r0 = r7.LIZ
                            X.0hV8 r3 = r0.u
                            r6 = 1
                            r5 = 0
                            if (r3 == 0) goto Lb8
                            X.0ZHL r0 = r0.B0()
                            if (r0 == 0) goto Lb5
                            java.lang.String r1 = X.C897930Z4i.LJIIIIZZ(r0)
                        L28:
                            boolean r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLoadmoreEventEnableExp.LIZ()
                            if (r0 == 0) goto Lb8
                            if (r1 == 0) goto Lb8
                            int r0 = r1.length()
                            if (r0 == 0) goto Lb8
                            java.util.HashMap<java.lang.String, X.0hV9> r0 = r3.g
                            java.lang.Object r1 = r0.get(r1)
                            X.0hV9 r1 = (X.C1210680hV9) r1
                            if (r1 == 0) goto La0
                            int r0 = r1.LJ
                            if (r0 <= 0) goto La0
                            int r0 = r1.LJII
                        L46:
                            r8.LIZJ = r0
                            X.0hYf r4 = new X.0hYf
                            java.lang.String r0 = r3
                            r4.<init>(r2, r0, r8, r9)
                            boolean r0 = r4
                            if (r0 == 0) goto Lc8
                            java.lang.String r0 = r3
                            if (r0 == 0) goto Lc8
                            X.0hYZ r3 = new X.0hYZ
                            r3.<init>()
                            r3.LIZ = r0
                            androidx.fragment.app.Fragment r0 = r2.LIZIZ
                            androidx.lifecycle.Lifecycle r1 = r0.getLifecycle()
                            java.lang.String r0 = "<get-lifecycle>(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            r3.LIZIZ = r1
                            r3.LIZJ = r4
                            r0 = 4
                            X.0hZF[] r2 = new X.AbstractC1213220hZF[r0]
                            X.0hZ7 r0 = new X.0hZ7
                            r0.<init>(r4)
                            r2[r5] = r0
                            X.0hZ9 r0 = new X.0hZ9
                            r0.<init>(r4)
                            r2[r6] = r0
                            com.ss.android.ugc.aweme.search.smart.rerank.handler.PitayaRequestHandler r1 = new com.ss.android.ugc.aweme.search.smart.rerank.handler.PitayaRequestHandler
                            r1.<init>(r4)
                            r0 = 2
                            r2[r0] = r1
                            X.0hZ8 r1 = new X.0hZ8
                            r1.<init>(r4)
                            r0 = 3
                            r2[r0] = r1
                            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r2)
                            java.lang.String r0 = "handlerList"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r3.LIZLLL = r1
                            X.0hYd r0 = r3.LIZ()
                            if (r0 != 0) goto Lba
                            return
                        La0:
                            X.0Ylb<?, X.0Z6o> r0 = r3.f
                            if (r0 == 0) goto Lb8
                            X.0Z6o r0 = r0.h()
                            if (r0 == 0) goto Lb8
                            java.util.List r0 = r0.getFlatList()
                            if (r0 == 0) goto Lb8
                            int r0 = r0.size()
                            goto L46
                        Lb5:
                            r1 = 0
                            goto L28
                        Lb8:
                            r0 = 0
                            goto L46
                        Lba:
                            com.ss.android.ugc.aweme.search.smart.common.api.SearchSmartTask r1 = new com.ss.android.ugc.aweme.search.smart.common.api.SearchSmartTask
                            r1.<init>(r0)
                            com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger r0 = com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger.WILL_LOAD_MORE
                            java.lang.String r0 = r0.getTrigger()
                            r1.LIZ(r0)
                        Lc8:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1212790hYY.LIZ(X.0Z7N, X.0Z7Q):void");
                    }

                    @Override // X.C0Z7C
                    public final boolean LIZIZ(int i, int i2, int i3) {
                        if (!enable || i3 <= 0 || (i2 - i) - 1 > i3) {
                            return false;
                        }
                        return true;
                    }
                });
            }
        }
        return null;
    }

    public C0Z6I(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public void R0(C898510Z6o c898510Z6o) {
        SearchResultParam searchResultParamLJIIIZ;
        FragmentActivity fragmentActivity;
        super.R0(c898510Z6o);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0);
        } else {
            searchResultParamLJIIIZ = null;
        }
        C2122508Dc.LIZ(searchResultParamLJIIIZ);
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null) {
            C0Z6J.LIZ(fragmentActivity).Yk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C1210670hV8)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C1210670hV8)) {
            next = null;
        }
        this.u = (C1210670hV8) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 266));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public Integer o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06013d);
        SearchUiQualityGsExperiment searchUiQualityGsExperiment = SearchUiQualityGsExperiment.INSTANCE;
        if (searchUiQualityGsExperiment.getEnable()) {
            try {
                String lightColorEnd = null;
                if (C0Z8X.LIZ(context)) {
                    SearchUiQualityGsExperiment.Config value = searchUiQualityGsExperiment.getValue();
                    if (value != null) {
                        lightColorEnd = value.getDarkColorEnd();
                    }
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorEnd);
                } else {
                    SearchUiQualityGsExperiment.Config value2 = searchUiQualityGsExperiment.getValue();
                    if (value2 != null) {
                        lightColorEnd = value2.getLightColorEnd();
                    }
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(lightColorEnd);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.f.sea287", "getContainerBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void W0(C0ZHL moduleContext, C0Z65 c0z65) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.W0(moduleContext, c0z65);
        if (C885150YhC.LIZ && c0z65 != null) {
            c0z65.q(new C888820Yn7());
        }
    }

    public void Y0(Context context, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C860140Xhx.LIZ()) {
            int iIntValue = o(context).intValue();
            int i = SearchUiQualityUpgradeHelper.LIZ;
            SearchUiQualityUpgradeHelper.LJII = Integer.valueOf(iIntValue);
            view.setBackgroundColor(iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity fragmentActivity;
        PopWindowViewModel popWindowViewModel;
        NextLiveData<Boolean> nextLiveDataYk1;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (popWindowViewModel = (PopWindowViewModel) ViewModelProviders.of(fragmentActivity).get(PopWindowViewModel.class)) != null && (nextLiveDataYk1 = popWindowViewModel.Yk1()) != null) {
            nextLiveDataYk1.observe(fragmentActivity, new AObjectS146S0100000_6(view, 118));
        }
        w wVar = new w() { // from class: X.0Z6N
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
            public final void LIZ(int i) {
                this.LIZ.getClass();
                if (i == 0) {
                    C1162760gFr.LJIIJ();
                } else {
                    C1162760gFr.LJIIIZ();
                }
            }
        };
        RecyclerViewAbstract recyclerViewAbstractE = e();
        if (recyclerViewAbstractE != null) {
            recyclerViewAbstractE.LJIILLIIL(wVar);
        }
    }
}
