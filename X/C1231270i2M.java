package X;

import X.C0ME3;
import X.C1224800hrv;
import X.C1231650i2y;
import X.InterfaceC2205021BBp;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.assemble.IC2ComposerService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.C2ConfigForMiddlePageKt$c2HubbleComposerForMiddlePage$1;
import com.ss.android.ugc.aweme.hubble.feed.fixWrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231270i2M extends C1231310i2Q {
    public InterfaceC1231300i2P l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC569000MDf f3100m;

    @Override // X.C1231310i2Q, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hubble/feed/C2HubbleMiddlePageFragment";
    }

    @Override // X.C1231310i2Q, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "C2HubbleMiddlePageFragment";
    }

    @Override // X.C1231310i2Q, X.C1B2O
    public final boolean nf(boolean z) {
        return true;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    public final InterfaceC1231300i2P CV() {
        InterfaceC1231300i2P interfaceC1231300i2P = this.l;
        if (interfaceC1231300i2P != null) {
            return interfaceC1231300i2P;
        }
        Intrinsics.throwUninitializedPropertyAccessException("composer");
        return null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        CV().onDestroyView();
        super.onDestroyView();
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        CV().setUserVisibleHint(z);
    }

    public final void BV(boolean z) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C1B63 c1b63 = CV().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView2 = c1b63.getRecyclerView()) != null) {
            recyclerView2.setLayoutManager(new fixWrapStaggeredGridLayoutManager());
        }
        C1B63 c1b632 = CV().getViewContext().LIZ;
        if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hubble.feed.fixWrapStaggeredGridLayoutManager");
        fixWrapStaggeredGridLayoutManager fixwrapstaggeredgridlayoutmanager = (fixWrapStaggeredGridLayoutManager) layoutManager;
        if (z) {
            fixwrapstaggeredgridlayoutmanager.b = false;
        } else {
            fixwrapstaggeredgridlayoutmanager.b = true;
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) throws NumberFormatException {
        IC2ComposerService iC2ComposerServiceLIZLLL;
        int readHoldCount;
        Intrinsics.checkNotNullParameter(context, "context");
        C504820JkD.LIZ().LIZ = System.currentTimeMillis();
        SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(C1217130hfY.LIZ(context));
        if (searchEnterParamLIZJ != null) {
            long j = Long.parseLong(C1168500gP7.LIZIZ(searchEnterParamLIZJ));
            if (j > 0) {
                C2VariableStore.INSTANCE.getClass();
                C2VariableStore.LJIIIZ("search_middle_page").LJII = j;
            }
        }
        super.onAttach(context);
        C2Scene scene = C2Scene.SEARCH_MIDDLE_PAGE;
        C2ConfigForMiddlePageKt$c2HubbleComposerForMiddlePage$1 argumentsBuilder = (C2ConfigForMiddlePageKt$c2HubbleComposerForMiddlePage$1) new Function3<C2FeedArguments.Builder, C0ME3, InterfaceC2205021BBp, Unit>() { // from class: com.ss.android.ugc.aweme.hubble.feed.C2ConfigForMiddlePageKt$c2HubbleComposerForMiddlePage$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C2FeedArguments.Builder builder, C0ME3 c0me3, InterfaceC2205021BBp interfaceC2205021BBp) {
                C2FeedArguments.Builder bindC2FeedCustomFragment = builder;
                Intrinsics.checkNotNullParameter(bindC2FeedCustomFragment, "$this$bindC2FeedCustomFragment");
                Intrinsics.checkNotNullParameter(c0me3, "<unused var>");
                Intrinsics.checkNotNullParameter(interfaceC2205021BBp, "<unused var>");
                AFLambdaS405S0000000_46 pageConfigBuilder = AFLambdaS405S0000000_46.get$arr$(172);
                bindC2FeedCustomFragment.getClass();
                Intrinsics.checkNotNullParameter(pageConfigBuilder, "pageConfigBuilder");
                bindC2FeedCustomFragment.LIZ = pageConfigBuilder;
                AFLambdaS405S0000000_46 cardConfigBuilder = AFLambdaS405S0000000_46.get$arr$(178);
                Intrinsics.checkNotNullParameter(cardConfigBuilder, "cardConfigBuilder");
                bindC2FeedCustomFragment.LIZIZ = cardConfigBuilder;
                bindC2FeedCustomFragment.LIZLLL = new C1224800hrv();
                C1231650i2y c1231650i2y = new C1231650i2y() { // from class: X.0i2h
                    {
                        MapsKt__MapsKt.mapOf(TuplesKt.to(C2MobEventName.DUAL_SCENE_SLIDE, new AbstractC20294514Mi<C1B8Y>() { // from class: X.0i2i
                            {
                                C2MobEventName c2MobEventName = C2MobEventName.DUAL_SCENE_SLIDE;
                            }

                            @Override // X.AbstractC20294414Mh
                            public final Map LIZJ(C1B8Z extras) {
                                Intrinsics.checkNotNullParameter(extras, "extras");
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "search_middle_page");
                                C1231880i3L.LIZLLL(eventMapBuilderNewBuilder);
                                return eventMapBuilderNewBuilder.builder();
                            }
                        }), TuplesKt.to(C2MobEventName.DISLIKE, new AbstractC20294014Md() { // from class: X.0i2g
                            {
                                C2MobEventName c2MobEventName = C2MobEventName.DISLIKE;
                            }

                            @Override // X.AbstractC20294114Me
                            public final Map<String, String> LIZIZ(Object obj) {
                                Aweme aweme;
                                Integer numValueOf;
                                boolean z;
                                String str;
                                String str2;
                                Integer numValueOf2;
                                FragmentActivity fragmentActivity;
                                String previousPage;
                                Integer numValueOf3;
                                String shareUrl;
                                FeedDislikeParam feedDislikeParam;
                                FeedDislikeParam feedDislikeParam2;
                                boolean z2 = obj instanceof FeedDislikeParam;
                                String str3 = null;
                                if (z2 && (feedDislikeParam2 = (FeedDislikeParam) obj) != null) {
                                    aweme = feedDislikeParam2.LIZ;
                                } else {
                                    aweme = null;
                                }
                                if (z2 && (feedDislikeParam = (FeedDislikeParam) obj) != null) {
                                    numValueOf = Integer.valueOf(feedDislikeParam.LIZJ);
                                } else {
                                    numValueOf = null;
                                }
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "search_middle_page");
                                String str4 = "";
                                if (aweme == null) {
                                    str2 = "";
                                } else {
                                    if (aweme.getAwemeType() == 68 && !C1975207hj.LIZ(aweme) && !C1BCM.LJI(aweme)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        str = "static_photo";
                                    } else if (aweme.getAwemeType() == 68 && !C1975207hj.LIZ(aweme) && C1BCM.LJI(aweme)) {
                                        str = "playable_photos";
                                    } else if (aweme.getAwemeType() != 101 && aweme.getAwemeType() != 68 && !C1BCM.LJI(aweme) && !C1BKR.LIZIZ.LJIIZILJ(aweme) && !C1975207hj.LIZ(aweme) && aweme.getAwemeType() != 145) {
                                        str = "static_video";
                                    } else if (C21629519e6.LJJLIIJ(aweme) && C1BCM.LJI(aweme)) {
                                        str = "playable_video";
                                    } else {
                                        str = "static_live";
                                    }
                                    if (!Intrinsics.areEqual(str, "static_photo") && !Intrinsics.areEqual(str, "playable_photos")) {
                                        str2 = "a1128.b6573.c774359.d0";
                                    } else {
                                        str2 = "a1128.b6573.c993823.d0";
                                    }
                                }
                                eventMapBuilderNewBuilder.appendParam("btm", str2);
                                eventMapBuilderNewBuilder.appendParam("enter_from", "search_middle_page");
                                if (aweme != null) {
                                    numValueOf2 = Integer.valueOf(aweme.getPullType());
                                } else {
                                    numValueOf2 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("pull_type", numValueOf2);
                                eventMapBuilderNewBuilder.appendParam("search_dual_params", C1230240i0h.LIZIZ(aweme));
                                if (aweme != null && C1BCM.LJI(aweme) && C1BCM.LJII(aweme)) {
                                    eventMapBuilderNewBuilder.appendParam("cover_play_type", "cover_auto_play");
                                }
                                Activity topActivity = ActivityStack.getTopActivity();
                                if (topActivity instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) topActivity;
                                } else {
                                    fragmentActivity = null;
                                }
                                SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
                                if (searchEnterParamLJIJJLI != null) {
                                    previousPage = searchEnterParamLJIJJLI.getPreviousPage();
                                } else {
                                    previousPage = null;
                                }
                                String str5 = C1224800hrv.LIZLLL;
                                String strValueOf = String.valueOf(previousPage);
                                String string = new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(401))).toString();
                                if (numValueOf != null) {
                                    numValueOf3 = Integer.valueOf(numValueOf.intValue() - 1);
                                } else {
                                    numValueOf3 = null;
                                }
                                if (aweme != null) {
                                    int awemeType = aweme.getAwemeType();
                                    if (awemeType == 68) {
                                        str3 = "aweme_image";
                                    } else if (awemeType == 101) {
                                        str3 = "aweme_live";
                                    } else {
                                        str3 = "aweme_video";
                                    }
                                }
                                String strLIZLLL = C1230240i0h.LIZLLL(aweme);
                                if (aweme != null && (shareUrl = aweme.getShareUrl()) != null) {
                                    str4 = shareUrl;
                                }
                                C1218010hgy c1218010hgy = new C1218010hgy("search_middle_page", "first", str5, numValueOf3, str3, strLIZLLL, str4, strValueOf, string);
                                eventMapBuilderNewBuilder.appendParam("search_params", GsonProtectorUtils.toJson(new Gson(), c1218010hgy));
                                eventMapBuilderNewBuilder.appendParam("process_id", c1218010hgy.LIZ());
                                return eventMapBuilderNewBuilder.builder();
                            }
                        }));
                    }

                    @Override // X.C1231650i2y
                    public final boolean LIZLLL(String eventName, C1BBI cardMobInfo) {
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
                        if (!Intrinsics.areEqual(eventName, "feed_client_show_v2") && !Intrinsics.areEqual(eventName, "feed_client_stay_time")) {
                            return false;
                        }
                        return true;
                    }
                };
                c1231650i2y.b = true;
                bindC2FeedCustomFragment.LIZJ = c1231650i2y;
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(argumentsBuilder, "argumentsBuilder");
        int i = 0;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2ComposerService.class, false);
        if (serviceFromMap != null) {
            iC2ComposerServiceLIZLLL = (IC2ComposerService) serviceFromMap;
        } else {
            iC2ComposerServiceLIZLLL = C2ComposerServiceImpl.LIZLLL();
        }
        this.l = iC2ComposerServiceLIZLLL.LIZIZ(this, scene, argumentsBuilder);
        CV().LIZ(context);
        ReentrantReadWriteLock reentrantReadWriteLock = C1224800hrv.LJIIL;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C1224800hrv.LJI = 0;
            C1224800hrv.LIZLLL = null;
            C1224800hrv.LJFF = 0;
            C1224800hrv.LJII.set(0);
            C1224800hrv.LJIIIIZZ = 0L;
            C1224800hrv.LJIIIZ = 0L;
            C1224800hrv.LJIIJ = 0L;
            C1224800hrv.LJIIJJI = false;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        CV().onViewCreated(view, bundle);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CV().y31().LJIIIZ(new ALambdaS897S0100000_13(this, 187));
        return CV().onCreateView(inflater, viewGroup, bundle);
    }
}
