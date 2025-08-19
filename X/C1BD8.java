package X;

import Y.AObjectS75S0200000_19;
import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sight.SightBuilder;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.api.IC2SearchMiddlePageTraitService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2SearchMiddlePageTraitServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.mob.MobExtKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.1BD8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BD8 extends AbstractC2204171B8i {
    public SearchIntermediateViewModel b;
    public int a = -1;
    public final Map<Integer, C0UZU> c = new LinkedHashMap();

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = getCardContext().LIZ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(final View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        FragmentActivity fragmentActivityRequireActivity = getPageContext().getFragment().requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SearchIntermediateViewModel.Companion.getClass();
        this.b = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivityRequireActivity);
        SightBuilder sightBuilderLIZLLL = MobExtKt.LIZLLL(getPageContext().getFragment());
        sightBuilderLIZLLL.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDQ
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                return MobExtKt.LJ(this.LIZ.getAweme(), "search_show");
            }
        });
        sightBuilderLIZLLL.registerDetectorFactory(new InterfaceC2206161BFz() { // from class: X.1BFu
            public View LIZ;

            @Override // X.InterfaceC2206161BFz
            public final AbstractC2206101BFt LIZ(View view) {
                View view2;
                Intrinsics.checkNotNullParameter(view, "view");
                if (view instanceof SmartRefreshLayout) {
                    return new C2206131BFw((SmartRefreshLayout) view);
                }
                if ((view instanceof ViewPager) && (view2 = this.LIZ) != null) {
                    Intrinsics.checkNotNull(view2);
                    return new C1BGY((ViewPager) view, view2);
                }
                this.LIZ = view;
                return null;
            }
        });
        sightBuilderLIZLLL.delayMust(20L);
        C1BGL c1bglBuild = sightBuilderLIZLLL.build(itemView);
        c1bglBuild.LIZLLL(new InterfaceC2206221BGf() { // from class: X.1BD5
            @Override // X.InterfaceC2206221BGf
            public final void LIZ(boolean z, AbstractC1298010jm0 reason) {
                IC2SearchMiddlePageTraitService iC2SearchMiddlePageTraitServiceLIZJ;
                String str;
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (z) {
                    C1BD8 c1bd8 = this.LIZ;
                    c1bd8.getCardContext().LJII(C2204461B9l.class);
                    HashMap<String, String> mapLIZIZ = MobExtKt.LIZIZ(c1bd8.getCardContext());
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2SearchMiddlePageTraitService.class, false);
                    if (serviceFromMap != null) {
                        iC2SearchMiddlePageTraitServiceLIZJ = (IC2SearchMiddlePageTraitService) serviceFromMap;
                    } else {
                        iC2SearchMiddlePageTraitServiceLIZJ = C2SearchMiddlePageTraitServiceImpl.LIZJ();
                    }
                    if (iC2SearchMiddlePageTraitServiceLIZJ != null) {
                        iC2SearchMiddlePageTraitServiceLIZJ.LIZ(c1bd8.getCardContext().l);
                    }
                    C1BBI ctx = MobExtKt.LIZJ(c1bd8, c1bd8.getCardContext().c);
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Aweme aweme = ctx.LIZ;
                    if (aweme != null) {
                        if (C1BCM.LJIJ(aweme)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                        MobExtKt.LIZ(eventMapBuilderNewBuilder, ctx);
                        eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(ctx.LIZ)));
                        eventMapBuilderNewBuilder.appendParam("rank", String.valueOf(ctx.LJ));
                        eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                        eventMapBuilderNewBuilder.appendParam("btm", C1231880i3L.LJFF(ctx.LIZJ));
                        eventMapBuilderNewBuilder.appendParam("recommended_rank", C1230240i0h.LIZ(ctx.LIZ));
                        C1231880i3L.LJ(eventMapBuilderNewBuilder, aweme);
                        C1231880i3L.LIZJ(eventMapBuilderNewBuilder, aweme);
                        C1231880i3L.LIZIZ(eventMapBuilderNewBuilder, aweme);
                        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) mapLIZIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("middle_page_content_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "C2MobMiddlePageContentShow", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;Ljava/util/Map;)V", ProfileManager.VERSION);
                    }
                }
            }
        });
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C1229570hzc.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(c1bglBuild, 494));
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c788130Up6.getClass();
        InterfaceC1163310gGk interfaceC1163310gGk = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, (ComponentActivity) context);
        if (interfaceC1163310gGk != null) {
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            interfaceC1163310gGk.N41((ComponentActivity) context2, new AObjectS75S0200000_19(this, itemView, 3));
        }
        SightBuilder sightBuilder = new SightBuilder();
        FragmentActivity fragmentActivityRequireActivity2 = getCardContext().c.getFragment().requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        sightBuilder.sightActivityState(fragmentActivityRequireActivity2, true, 0L);
        sightBuilder.registerDetectorFactory(new InterfaceC2206161BFz() { // from class: X.1BFu
            public View LIZ;

            @Override // X.InterfaceC2206161BFz
            public final AbstractC2206101BFt LIZ(View view) {
                View view2;
                Intrinsics.checkNotNullParameter(view, "view");
                if (view instanceof SmartRefreshLayout) {
                    return new C2206131BFw((SmartRefreshLayout) view);
                }
                if ((view instanceof ViewPager) && (view2 = this.LIZ) != null) {
                    Intrinsics.checkNotNull(view2);
                    return new C1BGY((ViewPager) view, view2);
                }
                this.LIZ = view;
                return null;
            }
        });
        sightBuilder.delayMust(20L);
        sightBuilder.ignoreDetectorDefaultPostOnAnimation(true);
        sightBuilder.notifyPercentWhenVisible(true);
        sightBuilder.notifyPercentDuringVisible(true);
        sightBuilder.sightAppState(0L, true, true);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDN
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                if (ancestor instanceof CoordinatorLayout) {
                    return new C1BE4(true, false, 6);
                }
                if (ancestor instanceof ViewPager) {
                    return new C1BE4(true, true, 4);
                }
                if (ancestor instanceof SmartRefreshLayout) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        C1BGL c1bglBuild2 = sightBuilder.build(itemView);
        c1bglBuild2.LIZIZ(new InterfaceC2206261BGj() { // from class: X.1BD4
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                String str;
                C1BD8 c1bd8 = this.LIZ;
                Aweme aweme = c1bd8.getAweme();
                if (aweme != null) {
                    if (z) {
                        c1bd8.c.put(Integer.valueOf(c1bd8.a), new C0UZU(aweme, System.currentTimeMillis()));
                        return;
                    }
                    C0UZU c0uzu = (C0UZU) ((LinkedHashMap) c1bd8.c).get(Integer.valueOf(c1bd8.a));
                    if (c0uzu == null) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - c0uzu.LIZIZ;
                    long j = c0uzu.LIZLLL;
                    c1bd8.getCardContext().LJII(C2204461B9l.class);
                    HashMap<String, String> mapLIZIZ = MobExtKt.LIZIZ(c1bd8.getCardContext());
                    C1BBI ctx = MobExtKt.LIZJ(c1bd8, c1bd8.getCardContext().c);
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Aweme aweme2 = ctx.LIZ;
                    if (aweme2 != null) {
                        if (C1BCM.LJIJ(aweme2)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                        MobExtKt.LIZ(eventMapBuilderNewBuilder, ctx);
                        eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(ctx.LIZ)));
                        eventMapBuilderNewBuilder.appendParam("rank", String.valueOf(ctx.LJ));
                        eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                        eventMapBuilderNewBuilder.appendParam("btm", C1231880i3L.LJFF(ctx.LIZJ));
                        eventMapBuilderNewBuilder.appendParam("recommended_rank", C1230240i0h.LIZ(ctx.LIZ));
                        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                        eventMapBuilderNewBuilder.appendParam("effective_duration", j);
                        eventMapBuilderNewBuilder.appendParam("enter_from", "search_middle_page");
                        C1231880i3L.LJ(eventMapBuilderNewBuilder, aweme2);
                        C1231880i3L.LIZJ(eventMapBuilderNewBuilder, aweme2);
                        C1231880i3L.LIZIZ(eventMapBuilderNewBuilder, aweme2);
                        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) mapLIZIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("middle_page_client_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "C2MobMiddlePageClientStayTime", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Lcom/ss/android/ugc/aweme/image/CoverCutInfo;Ljava/util/Map;JJ)V", ProfileManager.VERSION);
                    }
                    c1bd8.c.remove(Integer.valueOf(c1bd8.a));
                }
            }
        });
        c1bglBuild2.LIZJ(new InterfaceC2206271BGk() { // from class: X.0UaP
            @Override // X.InterfaceC2206271BGk
            public final void LIZ(int i) {
                C1BD8 c1bd8 = this.LIZ;
                c1bd8.LIZ(itemView, c1bd8.getAweme(), i);
            }
        });
        FragmentActivity fragmentActivityRequireActivity3 = getPageContext().getFragment().requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        SearchIntermediateViewModel searchIntermediateViewModel = this.b;
        if (searchIntermediateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIntermediateViewModel");
            searchIntermediateViewModel = null;
        }
        searchIntermediateViewModel.yl1().observe(fragmentActivityRequireActivity3, new C509600Jrv(new ALambdaS930S0100000_46(c1bglBuild2, 495)));
    }

    public final void LIZ(View view, Aweme aweme, int i) {
        boolean zIsKeyboardShowing;
        int iIJ0;
        if (aweme == null) {
            return;
        }
        C0UZU c0uzu = (C0UZU) ((LinkedHashMap) this.c).get(Integer.valueOf(this.a));
        if (c0uzu == null) {
            return;
        }
        if (i < 0) {
            i = c0uzu.LJ;
        }
        c0uzu.LJ = i;
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c788130Up6.getClass();
        InterfaceC1163310gGk interfaceC1163310gGk = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, (ComponentActivity) context);
        if (interfaceC1163310gGk != null) {
            zIsKeyboardShowing = interfaceC1163310gGk.isKeyboardShowing();
        } else {
            zIsKeyboardShowing = false;
        }
        long jLongValue = 0;
        if (!zIsKeyboardShowing) {
            if (i > 80) {
                if (c0uzu.LIZJ == null) {
                    c0uzu.LIZJ = Long.valueOf(System.currentTimeMillis());
                    return;
                }
                return;
            } else {
                if (i >= 20 || c0uzu.LIZJ == null) {
                    return;
                }
                long j = c0uzu.LIZLLL;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = c0uzu.LIZJ;
                if (l != null) {
                    jLongValue = l.longValue();
                }
                c0uzu.LIZLLL = j + (jCurrentTimeMillis - jLongValue);
                c0uzu.LIZJ = null;
                return;
            }
        }
        if (interfaceC1163310gGk != null) {
            iIJ0 = interfaceC1163310gGk.iJ0();
        } else {
            iIJ0 = 0;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i2 = iArr[1];
        int height = view.getHeight();
        if (i2 <= iIJ0 && ((int) (((iIJ0 - i2) * 100.0f) / height)) > 80) {
            if (c0uzu.LIZJ != null) {
                return;
            }
            c0uzu.LIZJ = Long.valueOf(System.currentTimeMillis());
        } else {
            if (c0uzu.LIZJ == null) {
                return;
            }
            long j2 = c0uzu.LIZLLL;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Long l2 = c0uzu.LIZJ;
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            c0uzu.LIZLLL = j2 + (jCurrentTimeMillis2 - jLongValue);
            c0uzu.LIZJ = null;
        }
    }
}
