package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.UtilsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LynxViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.TempoViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986120bex extends RecyclerView.ViewCacheExtension {
    public final LifeMallPreRenderExp LIZ;
    public final FeedPrerenderManager LIZIZ;
    public final C991710bny LIZJ;
    public final C986140bez LIZLLL;
    public final List<C992170boi> LJ;
    public final List<Integer> LJFF;

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public final View getViewForPositionAndType(RecyclerView.Recycler recycler, final int i, int i2) {
        FeedPrerenderManager feedPrerenderManager;
        C992170boi c992170boi;
        final C986290bfE c986290bfE;
        String str;
        boolean z;
        Direction direction;
        Direction value;
        boolean z2;
        List<Integer> listLIZJ;
        final int i3;
        MutableLiveData<Direction> mutableLiveData;
        Integer numValueOf;
        RecyclerView.ViewHolder viewHolder;
        AbstractC991550bni abstractC991550bni;
        RecyclerView.ViewHolder viewHolder2;
        RecyclerView.RecycledViewPool recycledViewPool;
        int size;
        int size2;
        String str2;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        if (this.LJ == null || (feedPrerenderManager = this.LIZIZ) == null || feedPrerenderManager.LJIILLIIL == null || this.LIZLLL == null) {
            return null;
        }
        Function1<? super RecyclerView.Recycler, Unit> function1 = feedPrerenderManager.LJIILJJIL;
        if (function1 != null) {
            function1.invoke(recycler);
        }
        if (!this.LIZIZ.LIZ()) {
            return null;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LJ, i);
        if (orNull instanceof C992170boi) {
            c992170boi = (C992170boi) orNull;
        } else {
            c992170boi = null;
        }
        if (c992170boi == null) {
            return null;
        }
        boolean z3 = false;
        if (c992170boi instanceof LynxViewModel) {
            Map<String, String> mapLJI = c992170boi.LIZIZ.LJI();
            if (mapLJI == null || (str2 = mapLJI.get("url")) == null) {
                return null;
            }
            c986290bfE = UtilsKt.LJI(str2, this.LIZIZ.LJIILLIIL, false);
        } else if (c992170boi instanceof TempoViewModel) {
            Map<String, String> mapLJI2 = c992170boi.LIZIZ.LJI();
            if (mapLJI2 == null || (str = mapLJI2.get("url")) == null) {
                return null;
            }
            c986290bfE = UtilsKt.LJI(str, this.LIZIZ.LJIILLIIL, false);
        } else if (c992170boi instanceof LiveViewModel) {
            c986290bfE = new C986290bfE("native", "live_card");
        } else if (c992170boi instanceof VideoViewModel) {
            c986290bfE = new C986290bfE("native", "video_card");
        } else {
            c986290bfE = null;
        }
        if (c986290bfE == null) {
            return null;
        }
        List<C986290bfE> list = this.LIZ.LJIIIIZZ;
        if (list != null && !list.contains(c986290bfE)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        FeedPrerenderManager feedPrerenderManager2 = this.LIZIZ;
        feedPrerenderManager2.getClass();
        if (!feedPrerenderManager2.LJI) {
            RecyclerView recyclerView = feedPrerenderManager2.LIZIZ;
            if (recyclerView != null) {
                recycledViewPool = recyclerView.getRecycledViewPool();
            } else {
                recycledViewPool = null;
            }
            if (!(recycledViewPool instanceof C986330bfI)) {
                recycledViewPool = null;
            }
            if (recycledViewPool != null) {
                size = recycledViewPool.size();
            } else {
                size = 0;
            }
            C986140bez c986140bez = feedPrerenderManager2.LIZJ;
            if (c986140bez != null) {
                synchronized (c986140bez) {
                    Iterator it = ((LinkedHashMap) c986140bez.LIZJ).entrySet().iterator();
                    size2 = 0;
                    while (it.hasNext()) {
                        size2 += ((C986200bf5) ((Map.Entry) it.next()).getValue()).size();
                    }
                }
            } else {
                size2 = 0;
            }
            if (size + size2 >= ((Number) feedPrerenderManager2.LIZ.LIZLLL.getValue()).intValue()) {
                RecyclerView recyclerView2 = feedPrerenderManager2.LIZIZ;
                if (recyclerView2 != null) {
                    recyclerView2.setItemViewCacheSize(((Number) feedPrerenderManager2.LIZ.LJI.getValue()).intValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("设置RecyclerView 可缓存大小为");
                sb.append(((Number) feedPrerenderManager2.LIZ.LJI.getValue()).intValue());
                C986020ben.LIZ(StringBuilderCache.release(sb));
                feedPrerenderManager2.LJI = true;
            }
        }
        C986250bfA c986250bfALJ = this.LIZLLL.LJ(c986290bfE, new C986360bfL<>(i2, c992170boi));
        if (c986250bfALJ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("获取到了缓存的卡片[viewholder=");
            C986370bfM c986370bfM = c986250bfALJ.LIZJ;
            if (c986370bfM != null && (viewHolder2 = c986370bfM.LIZ) != null) {
                numValueOf = Integer.valueOf(viewHolder2.hashCode());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append("][position=");
            sb2.append(i);
            sb2.append("[数据为");
            sb2.append(c992170boi.hashCode());
            sb2.append("]]>>>");
            C986020ben.LIZ(StringBuilderCache.release(sb2));
            if (c986250bfALJ.LIZ != -1) {
                final int iHashCode = c992170boi.hashCode();
                final int i4 = 1;
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<Integer> listLIZJ2;
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("big_scene", this.a.LIZ.LIZ), TuplesKt.to("session_id", String.valueOf(iHashCode)), TuplesKt.to("result", String.valueOf(i4)), TuplesKt.to("template", c986290bfE.toString()), TuplesKt.to("position", String.valueOf(i)));
                        int i5 = i4;
                        C986120bex c986120bex = this.a;
                        C986290bfE c986290bfE2 = c986290bfE;
                        if (i5 != 1) {
                            C986140bez c986140bez2 = c986120bex.LIZLLL;
                            if (c986140bez2 != null) {
                                listLIZJ2 = c986140bez2.LIZJ(c986290bfE2);
                            } else {
                                listLIZJ2 = null;
                            }
                            mapMutableMapOf.put("prerender_positions", String.valueOf(listLIZJ2));
                        }
                        C1002310c54.LIZJ("feeds_prerendered_lynx_fetch", mapMutableMapOf);
                    }
                });
            }
            C986370bfM c986370bfM2 = c986250bfALJ.LIZJ;
            if (c986370bfM2 != null) {
                viewHolder = c986370bfM2.LIZ;
            } else {
                viewHolder = null;
            }
            if (viewHolder instanceof AbstractC991550bni) {
                abstractC991550bni = (AbstractC991550bni) viewHolder;
            } else {
                abstractC991550bni = null;
            }
            if (abstractC991550bni != null) {
                abstractC991550bni.g = new C986280bfD<>(c986290bfE, c992170boi);
            }
            if (viewHolder == null) {
                return null;
            }
            return viewHolder.itemView;
        }
        if (!((ArrayList) this.LJFF).contains(Integer.valueOf(i))) {
            if (((ArrayList) this.LJFF).size() >= 2) {
                ((ArrayList) this.LJFF).remove(0);
            }
            ((ArrayList) this.LJFF).add(Integer.valueOf(i));
            C986140bez c986140bez2 = this.LIZLLL;
            FeedPrerenderManager feedPrerenderManager3 = this.LIZIZ;
            if (feedPrerenderManager3 != null) {
                direction = feedPrerenderManager3.LJIIJJI;
            } else {
                direction = null;
            }
            C991710bny c991710bny = this.LIZJ;
            if (c991710bny != null && (mutableLiveData = c991710bny.LJIILJJIL) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            if (direction == value) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                i3 = -1;
            } else {
                if (c986140bez2 != null) {
                    listLIZJ = c986140bez2.LIZJ(c986290bfE);
                } else {
                    listLIZJ = null;
                }
                if (listLIZJ == null || listLIZJ.isEmpty()) {
                    z3 = true;
                }
                if (z3) {
                    i3 = -2;
                } else if (i < ((Number) CollectionsKt___CollectionsKt.first((List) listLIZJ)).intValue()) {
                    i3 = -3;
                } else if (i > ((Number) CollectionsKt___CollectionsKt.last((List) listLIZJ)).intValue()) {
                    i3 = -4;
                } else {
                    i3 = -5;
                }
            }
            final int iHashCode2 = c992170boi.hashCode();
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bf4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<Integer> listLIZJ2;
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("big_scene", this.a.LIZ.LIZ), TuplesKt.to("session_id", String.valueOf(iHashCode2)), TuplesKt.to("result", String.valueOf(i3)), TuplesKt.to("template", c986290bfE.toString()), TuplesKt.to("position", String.valueOf(i)));
                    int i5 = i3;
                    C986120bex c986120bex = this.a;
                    C986290bfE c986290bfE2 = c986290bfE;
                    if (i5 != 1) {
                        C986140bez c986140bez22 = c986120bex.LIZLLL;
                        if (c986140bez22 != null) {
                            listLIZJ2 = c986140bez22.LIZJ(c986290bfE2);
                        } else {
                            listLIZJ2 = null;
                        }
                        mapMutableMapOf.put("prerender_positions", String.valueOf(listLIZJ2));
                    }
                    C1002310c54.LIZJ("feeds_prerendered_lynx_fetch", mapMutableMapOf);
                }
            });
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("未获取到了缓存的卡片[position=");
        sb3.append(i);
        sb3.append("[数据为");
        sb3.append(c992170boi.hashCode());
        sb3.append("]]<<<");
        C986020ben.LIZ(StringBuilderCache.release(sb3));
        return null;
    }

    public C986120bex(LifeMallPreRenderExp config, FeedPrerenderManager feedPrerenderManager, C991710bny c991710bny, C986140bez c986140bez, List<C992170boi> list) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = feedPrerenderManager;
        this.LIZJ = c991710bny;
        this.LIZLLL = c986140bez;
        this.LJ = list;
        this.LJFF = new ArrayList();
    }
}
