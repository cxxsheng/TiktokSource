package X;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.preload.NearbyTempoPreloadOptExperiment;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.TempoContextVM;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2SaasFeedCacheManager;
import com.ss.android.ugc.aweme.bizmodule.common.preload.BasePreloadService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0blY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990210blY extends BasePreloadService {
    public static final C990210blY LIZLLL = new C990210blY();

    @Override // X.InterfaceC989970blA
    public final void LIZIZ(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final String name() {
        return "tempo_preload";
    }

    public C990210blY() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZJ() {
        final Activity activity;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Object mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner instanceof Activity) {
            activity = (Activity) mainActivityLifecycleOwner;
            if (activity != null) {
                LIZLLL.getClass();
                LJIIIZ(activity);
            }
        } else {
            activity = null;
        }
        if ((activity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bna
                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                }

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        onStart();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    Activity activity2 = activity;
                    if (activity2 != null) {
                        WeakHashMap<Context, C1870200yet> weakHashMap = TempoContextVM.LIZJ;
                        synchronized (weakHashMap) {
                            C1870200yet c1870200yet = weakHashMap.get(activity2);
                            if (c1870200yet != null) {
                                c1870200yet.LJ();
                                weakHashMap.remove(activity2);
                            }
                        }
                    }
                }
            });
        }
    }

    public static void LJIIIZ(Context context) {
        List<C964530b68> listLIZ;
        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
        if (GuessLikePerfManager.LIZIZ() == null) {
            return;
        }
        C1870200yet c1870200yetLIZ = C991480bnb.LIZ(context);
        AnonymousClass0304 anonymousClass0304 = (AnonymousClass0304) NearbyTempoPreloadOptExperiment.LIZ.getValue();
        if (anonymousClass0304 != null && (listLIZ = anonymousClass0304.LIZ()) != null) {
            for (C964530b68 c964530b68 : listLIZ) {
                if (c964530b68.LIZLLL() != null) {
                    int iLIZJ = c964530b68.LIZJ();
                    if (iLIZJ != 0) {
                        if (iLIZJ != 1) {
                            if (iLIZJ == 2) {
                                String templateUrl = c964530b68.LIZLLL();
                                Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
                                DefaultPipeLineController.LIZLLL(templateUrl, c1870200yetLIZ);
                            }
                        } else {
                            Iterator<Integer> it = RangesKt___RangesKt.until(0, c964530b68.LIZIZ()).iterator();
                            while (it.hasNext()) {
                                ((IntIterator) it).nextInt();
                                TempoEngine.LJII(c1870200yetLIZ, context, c964530b68.LIZLLL(), null, new C961590b1O(new C961580b1N(c964530b68.LIZ()), c964530b68.LIZIZ()), 28);
                            }
                        }
                    } else {
                        c1870200yetLIZ.LJI(c964530b68.LIZLLL());
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC989970blA
    public final void LJ(Fragment fragment, NearbyPageType nearbyPageType) {
        Context context;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        C972830bJW<NearbyC2SaasFeedCacheManager> c972830bJW = NearbyC2SaasFeedCacheManager.LJIJ;
        NearbyC2SaasFeedCacheManager nearbyC2SaasFeedCacheManagerLIZ = C974610bMO.LIZ(nearbyPageType);
        if ((nearbyC2SaasFeedCacheManagerLIZ != null && nearbyC2SaasFeedCacheManagerLIZ.LJI()) || nearbyPageType != NearbyPageType.TAB_GROUP_BUY || (context = fragment.getContext()) == null) {
            return;
        }
        LIZLLL.getClass();
        LJIIIZ(context);
    }
}
