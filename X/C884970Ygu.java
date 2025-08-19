package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.0Ygu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884970Ygu extends MixBaseViewHolderCard implements ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EventBus eventBus = EventBus.getDefault();
        if (eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void afterPreBind() {
        super.afterPreBind();
        boolean z = C860170Xi0.LIZ;
        if (C860170Xi0.LIZ) {
            RecyclerView.ViewHolder holder = getHolder();
            Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH");
            View view = holder.itemView;
            view.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(view.getContext()), 1073741824), 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard, com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        ComponentActivity componentActivity;
        super.onAttachedToWindow();
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            eventBus.register(this);
        }
        Context context = this.z.getContext();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().addObserver(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        ComponentActivity componentActivity;
        super.onDetachedFromWindow();
        EventBus eventBus = EventBus.getDefault();
        if (eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
        Context context = this.z.getContext();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().removeObserver(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    /* renamed from: LJLL */
    public final void onBindUi(SearchMixFeed searchMixFeed) throws IllegalAccessException, InstantiationException {
        super.onBindUi(searchMixFeed);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindUi(Object obj) throws IllegalAccessException, InstantiationException {
        super.onBindUi((SearchMixFeed) obj);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public final void LJLJJL(SearchMixFeed searchMixFeed) throws JSONException, Resources.NotFoundException {
        RecyclerView.ViewHolder holder = getHolder();
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixRelatedWordsVH");
        Intrinsics.checkNotNull(searchMixFeed);
        ((SearchMixRelatedWordsVH) holder).s2(searchMixFeed, C897930Z4i.LJIIIZ(LJJLJ()));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldFinishEvent(C1166530gLw event) {
        SearchMixRelatedWordsVH searchMixRelatedWordsVH;
        C885030Yh0 c885030Yh0;
        Intrinsics.checkNotNullParameter(event, "event");
        RecyclerView.ViewHolder holder = getHolder();
        if ((holder instanceof SearchMixRelatedWordsVH) && (searchMixRelatedWordsVH = (SearchMixRelatedWordsVH) holder) != null && (c885030Yh0 = searchMixRelatedWordsVH.l) != null) {
            c885030Yh0.notifyDataSetChanged();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSearchGoldChangeEvent(C1166560gLz event) {
        SearchMixRelatedWordsVH searchMixRelatedWordsVH;
        C885030Yh0 c885030Yh0;
        Intrinsics.checkNotNullParameter(event, "event");
        C1166630gM6 c1166630gM6 = event.LIZ;
        if (c1166630gM6 != null && !C1164580gIn.LIZ(c1166630gM6)) {
            return;
        }
        RecyclerView.ViewHolder holder = getHolder();
        if (!(holder instanceof SearchMixRelatedWordsVH) || (searchMixRelatedWordsVH = (SearchMixRelatedWordsVH) holder) == null || (c885030Yh0 = searchMixRelatedWordsVH.l) == null) {
            return;
        }
        c885030Yh0.notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C884970Ygu(ViewGroup parent, CachalotContext cachalotContext) {
        super(cachalotContext, parent, null);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
    public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        int i = SearchMixRelatedWordsVH.C;
        ViewGroup parent = this.z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchMixRelatedWordsVH(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3179, parent));
    }
}
