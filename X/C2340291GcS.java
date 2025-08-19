package X;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeShelfPreloadExperiment;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340291GcS {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C2340291GcS(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public final void LIZ(final Context context) {
        boolean z;
        GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
        C2321471FnC c2321471FnCHl1;
        Object obj;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        InterfaceC2341271Ge2 interfaceC2341271Ge2;
        Map map;
        Intrinsics.checkNotNullParameter(context, "context");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.LIZ);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
            return;
        }
        C2238841CdD.LIZ(new C20300514Oq("life_live_shelf_api_preload"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("secondaryPreload started notFistTime: ");
        sb.append(this.LIZIZ);
        ALog.i("LiveLifePreloadUtil", StringBuilderCache.release(sb));
        if (1 == ((Number) LiveLocalLifeShelfPreloadExperiment.LIZ.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Map<String, Object> mapLIZIZ = VirgoServiceImpl.LJIIIIZZ().LIZIZ("life_live_shelf_api_preload", VirgoStrategyType.Smart);
            if (mapLIZIZ != null) {
                obj = mapLIZIZ.get("life_live_shelf_api_preload");
            } else {
                obj = null;
            }
            if ((!(obj instanceof Map) || (map = (Map) obj) == null || map.isEmpty()) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LIZ)) != null && (interfaceC2341271Ge2 = liveLocalLifeViewModelLIZ.s) != null) {
                interfaceC2341271Ge2.LIZ(this.LIZ, null);
            }
        }
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        if (context instanceof FragmentActivity) {
            ((ComponentActivity) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0pUS
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    GoodsDetailServiceImpl.LJFF().LJ((Activity) context, null);
                    ((ComponentActivity) context).getLifecycle().removeObserver(this);
                }
            });
            GoodsDetailServiceImpl.LJFF().LIZLLL((Activity) context, null, DetailEnterPage.LIVE);
            C2322381Fof.LIZ("goods_detail_preload", null);
        }
        if (!C302600zd.LIZ()) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.LIZ);
            if (liveLocalLifeViewModelLIZ3 != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ3.hl1()) != null) {
                c2321471FnCHl1.LJ(context);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(this.LIZ);
            if (liveLocalLifeViewModelLIZ4 != null && (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ4.jl1()) != null) {
                goodsShelfCardPreloadManagerJl1.LIZLLL(context, this.LIZ);
            }
        }
    }
}
