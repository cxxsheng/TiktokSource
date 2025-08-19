package com.bytedance.android.livesdk.chatroom.replay.widget;

import X.C072W;
import X.C1621630sBy;
import X.C1679506b8;
import X.C1704406f9;
import X.C1704906fE;
import X.C1833306zw;
import X.C18389072a;
import X.C18392072d;
import X.C2556109tE;
import X.C849740XEz;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679906bC;
import X.InterfaceC1702406ep;
import X.InterfaceC1732506jg;
import X.InterfaceC1819206xf;
import X.InterfaceC18373071k;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayListExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayReplayListWidget extends LiveRecyclableWidget implements InterfaceC18373071k {
    public final Function0<Unit> a;
    public List<? extends EpisodeGroup> b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public InterfaceC1679906bC j;
    public InterfaceC1732506jg k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6324m;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40f5;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public ReplayReplayListWidget() {
        this(null);
    }

    public final C849740XEz Ig() {
        return (C849740XEz) this.h.getValue();
    }

    public final View Jg() {
        return (View) this.e.getValue();
    }

    public final DouyinLoadingLayout Kg() {
        return (DouyinLoadingLayout) this.d.getValue();
    }

    public final RecyclerView Lg() {
        return (RecyclerView) this.c.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        ALogger.d("ReplayReplayListWidget", "onUnload");
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.unregisterReplayListListener(this);
        }
        this.l.clear();
    }

    public final void uh() {
        if (!this.f6324m) {
            ALogger.d("ReplayListHeaderHelper", "add later done");
            if (C1833306zw.LIZLLL) {
                C1833306zw.LIZJ = null;
            }
            RecyclerView recyclerViewLg = Lg();
            if (recyclerViewLg != null) {
                recyclerViewLg.addItemDecoration(new C18392072d());
            }
        }
        this.f6324m = true;
    }

    @Override // X.InterfaceC18373071k
    public final void onPullDataFailed(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Kg().setVisibility(8);
        ((View) this.f.getValue()).setVisibility(8);
        Jg().setVisibility(0);
        Lg().setVisibility(8);
    }

    public ReplayReplayListWidget(Function0<Unit> function0) {
        this.a = function0;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, BuildConfig.VERSION_CODE));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 189));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 187));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 186));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 185));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(154));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 188));
        this.l = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        Kg().setVisibility(0);
        Jg().setVisibility(8);
        ((View) this.f.getValue()).setVisibility(8);
        Lg().setVisibility(8);
        Lg().setLayoutManager((RecyclerView.LayoutManager) this.i.getValue());
        Lg().setAdapter(Ig());
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null) {
            interfaceC1679906bCLIZ.registerReplayListListener(this, true);
        }
    }

    @Override // X.InterfaceC18373071k
    public final void onListDataChanged(List<? extends EpisodeGroup> list) {
        List<EpisodeGroup> value;
        C18389072a c18389072a;
        Episode episode;
        NextLiveData<List<EpisodeGroup>> moreReplayList;
        Kg().setVisibility(8);
        Jg().setVisibility(8);
        this.b = list;
        InterfaceC1679906bC interfaceC1679906bC = this.j;
        Object obj = null;
        if (interfaceC1679906bC != null && (moreReplayList = interfaceC1679906bC.getMoreReplayList()) != null) {
            value = moreReplayList.getValue();
        } else {
            value = null;
        }
        vh(list, value);
        List<?> list2 = Ig().a;
        Intrinsics.checkNotNullExpressionValue(list2, "getItems(...)");
        List<?> list3 = Ig().a;
        Intrinsics.checkNotNullExpressionValue(list3, "getItems(...)");
        Iterator<T> it = list3.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((next instanceof C18389072a) && (c18389072a = (C18389072a) next) != null && (episode = c18389072a.LIZ) != null) {
                long id = episode.getId();
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                if (id == DataCenterExtensionsKt.LIZ(dataCenter).getId()) {
                    obj = next;
                    break;
                }
            }
        }
        final int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list2, obj);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replay enter episode index is ");
        sb.append(iIndexOf);
        ALogger.e("ReplayReplayListWidget", StringBuilderCache.release(sb));
        if (iIndexOf < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("replay enter episode index invalid is ");
            sb2.append(iIndexOf);
            ALogger.e("ReplayReplayListWidget", StringBuilderCache.release(sb2));
        }
        TimonTransmit.android_view_View_postDelayed(Lg(), new Runnable() { // from class: X.072R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isViewValid()) {
                    return;
                }
                ((LinearLayoutManager) this.a.i.getValue()).scrollToPositionWithOffset(iIndexOf, C18392072d.e);
            }
        }, 500L);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0201  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onInit(java.lang.Object[] r11) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.widget.ReplayReplayListWidget.onInit(java.lang.Object[]):void");
    }

    public final void th(Episode episode, Map map) {
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        C2556109tE c2556109tESubscribeReplayInfo;
        boolean z;
        IMainEpisode iMainEpisode;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null) {
            if (episode != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null) {
                c2556109tESubscribeReplayInfo = iMainEpisode.subscribeReplayInfo();
            } else {
                c2556109tESubscribeReplayInfo = null;
            }
            if (c2556109tESubscribeReplayInfo != null) {
                z = true;
            } else {
                z = false;
            }
            if (interfaceC1819206xfLIZJ.LJJII(null, Boolean.valueOf(z))) {
                InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
                if (interfaceC1819206xfLIZJ2 != null) {
                    interfaceC1819206xfLIZJ2.LJJIFFI(this.dataCenter, interfaceC1819206xfLIZJ2.LJFF(episode), map, episode);
                    return;
                }
                return;
            }
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ == null || (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) == null || (value = interfaceC1702406epEl1.getValue()) == null) {
            return;
        }
        value.LJ(episode, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.util.ArrayList] */
    public final void vh(List<? extends EpisodeGroup> list, List<? extends EpisodeGroup> list2) {
        String strLJJIII;
        ReplayListExtra replayListExtra;
        ReplayListExtra replayListExtra2;
        ?? EmptyList;
        final ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (EpisodeGroup episodeGroup : list) {
                if (episodeGroup.episodes != null && (!r0.isEmpty())) {
                    arrayList.add(episodeGroup);
                    List<Episode> list3 = episodeGroup.episodes;
                    if (list3 != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        for (Episode episode : list3) {
                            Intrinsics.checkNotNull(episode);
                            EmptyList.add(new C18389072a(episode, episodeGroup.groupName, episodeGroup.extra));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList.addAll(EmptyList);
                }
            }
        }
        if (list2 != null && (!list2.isEmpty())) {
            List<Episode> listLIZ = C1679506b8.LIZ(list2);
            if (!listLIZ.isEmpty()) {
                EpisodeGroup episodeGroup2 = (EpisodeGroup) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                if (episodeGroup2 == null || (strLJJIII = episodeGroup2.groupName) == null) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11adbb);
                }
                EpisodeGroup episodeGroup3 = new EpisodeGroup();
                episodeGroup3.groupName = strLJJIII;
                episodeGroup3.episodes = listLIZ;
                EpisodeGroup episodeGroup4 = (EpisodeGroup) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                if (episodeGroup4 != null) {
                    replayListExtra = episodeGroup4.extra;
                } else {
                    replayListExtra = null;
                }
                episodeGroup3.extra = replayListExtra;
                arrayList.add(episodeGroup3);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                for (Episode episode2 : listLIZ) {
                    EpisodeGroup episodeGroup5 = (EpisodeGroup) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                    if (episodeGroup5 != null) {
                        replayListExtra2 = episodeGroup5.extra;
                    } else {
                        replayListExtra2 = null;
                    }
                    arrayList2.add(new C18389072a(episode2, strLJJIII, replayListExtra2));
                }
                arrayList.addAll(arrayList2);
            }
        }
        InterfaceC1679906bC interfaceC1679906bC = this.j;
        if (interfaceC1679906bC == null || !interfaceC1679906bC.hasMoreData()) {
            arrayList.add(C072W.LIZ);
        }
        Kg().setVisibility(8);
        Jg().setVisibility(8);
        if (arrayList.isEmpty()) {
            Lg().setVisibility(8);
            ((View) this.f.getValue()).setVisibility(0);
        } else {
            Lg().setVisibility(0);
            ((View) this.f.getValue()).setVisibility(8);
        }
        final List<?> list4 = Ig().a;
        Intrinsics.checkNotNull(list4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list4, arrayList) { // from class: X.072P
            public final List<Object> a;
            public final List<Object> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(list4, "older");
                Intrinsics.checkNotNullParameter(arrayList, "newer");
                this.a = list4;
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                if ((orNull instanceof C18389072a) && (orNull2 instanceof C18389072a)) {
                    return Intrinsics.areEqual(((C18389072a) orNull).LIZ, ((C18389072a) orNull2).LIZ);
                }
                if ((orNull instanceof EpisodeGroup) && (orNull2 instanceof EpisodeGroup)) {
                    return Intrinsics.areEqual(((EpisodeGroup) orNull).groupName, ((EpisodeGroup) orNull2).groupName);
                }
                if ((orNull instanceof C072W) && (orNull2 instanceof C072W)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.b, i2);
                if ((orNull instanceof C18389072a) && (orNull2 instanceof C18389072a)) {
                    return Intrinsics.areEqual(((C18389072a) orNull).LIZ, ((C18389072a) orNull2).LIZ);
                }
                if ((orNull instanceof EpisodeGroup) && (orNull2 instanceof EpisodeGroup)) {
                    return Intrinsics.areEqual(((EpisodeGroup) orNull).groupName, ((EpisodeGroup) orNull2).groupName);
                }
                if ((orNull instanceof C072W) && (orNull2 instanceof C072W)) {
                    return true;
                }
                return false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        Ig().setItems(arrayList);
        diffResultCalculateDiff.dispatchUpdatesTo(Ig());
    }
}
