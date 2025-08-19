package X;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.experiment.LiveLocalLifeShelfPreloadExperiment;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GcT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340301GcT {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C2340301GcT(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public final void LIZ(final Context context) {
        boolean z;
        GoodsShelfCardPreloadManager goodsShelfCardPreloadManagerJl1;
        C2341531GeS c2341531GeSHl1;
        Object obj;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        InterfaceC2341261Ge1 interfaceC2341261Ge1;
        Map map;
        Intrinsics.checkNotNullParameter(context, "context");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZ);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
            return;
        }
        HostServiceUtilsKt.LJJLIIIJ().LIZ("life_live_shelf_api_preload");
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("secondaryPreload started notFistTime: ");
        sb.append(this.LIZIZ);
        interfaceC1912620zlJLJ.i("LiveLifePreloadUtil", StringBuilderCache.release(sb));
        if (1 == ((Number) LiveLocalLifeShelfPreloadExperiment.LIZ.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Map mapLIZIZ = HostServiceUtilsKt.LJJLIIIJ().LIZIZ();
            if (mapLIZIZ != null) {
                obj = mapLIZIZ.get("life_live_shelf_api_preload");
            } else {
                obj = null;
            }
            if ((!(obj instanceof Map) || (map = (Map) obj) == null || map.isEmpty()) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZ)) != null && (interfaceC2341261Ge1 = liveLocalLifeViewModelLIZ.s) != null) {
                interfaceC2341261Ge1.LIZ(this.LIZ, null);
            }
        }
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        if (context instanceof FragmentActivity) {
            ((ComponentActivity) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0pUT
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    HostServiceUtilsKt.LJJIFFI().LIZJ((Activity) context);
                    ((ComponentActivity) context).getLifecycle().removeObserver(this);
                }
            });
            HostServiceUtilsKt.LJJIFFI().LJFF((Activity) context, DetailEnterPage.LIVE);
            C2322351Foc.LIZ("goods_detail_preload", null);
        }
        if (!C5819028o.LIZ()) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.LIZ);
            if (liveLocalLifeViewModelLIZ3 != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ3.hl1()) != null) {
                c2341531GeSHl1.LIZLLL(context);
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.LIZ);
            if (liveLocalLifeViewModelLIZ4 != null && (goodsShelfCardPreloadManagerJl1 = liveLocalLifeViewModelLIZ4.jl1()) != null) {
                goodsShelfCardPreloadManagerJl1.LIZLLL(context, this.LIZ);
            }
        }
    }
}
