package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.RecommendDoubleCardEventHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.widget.BorderLayout;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0YkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887080YkJ extends AbsSearchViewHolder implements C0YHP {
    public static final /* synthetic */ int B = 0;
    public final C1178740gfd A;
    public final C0ZHL h;
    public SearchMixFeed i;
    public PopularRecommendData j;
    public RecomWordData k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public List<Word> f2633m;
    public List<Word> n;
    public final C887190YkU o;
    public final RecommendDoubleCardEventHelper p;
    public AbstractC887100YkL q;
    public final C886770Yjo r;
    public final LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final LinearLayout f2634t;
    public final DmtTextView u;
    public final LinearLayout v;
    public final RecyclerView w;
    public final RelativeLayout x;
    public Observer<C1I11> y;
    public final C887140YkP z;

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onConfigurationChanged(Configuration configuration) {
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    public final void v2() {
        int iIntValue;
        FeedStructModel feedStructModel;
        Map<String, String> layoutInfo;
        String str;
        Integer intOrNull;
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel2;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup viewGroupLIZ = C2146908Mm.LIZ(itemView);
        if (viewGroupLIZ != null && (viewGroupLIZ instanceof C887370Ykm)) {
            int childCount = viewGroupLIZ.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroupLIZ, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BorderLayout) {
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    int childCount2 = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount2; i2++) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2).setVisibility(8);
                    }
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
            }
            C0ZHL c0zhl = this.h;
            C0Z1I parent = null;
            if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof CachalotMixRepoModule) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof CachalotMixRepoModule)) {
                    next = null;
                }
                AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) next;
                if (abstractC887860YlZ != null && (c898510Z6oH = abstractC887860YlZ.h()) != null && (flatList = c898510Z6oH.getFlatList()) != null && (feedStructModel2 = flatList.get(LJJJIL().LJIIZILJ)) != null) {
                    parent = feedStructModel2.getParent();
                }
            }
            if ((parent instanceof FeedStructModel) && (feedStructModel = (FeedStructModel) parent) != null && (layoutInfo = feedStructModel.getLayoutInfo()) != null && (str = layoutInfo.get("item_gap")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 4;
            }
            C864730XpM.LJII((int) C850710XIs.LIZIZ(-iIntValue), viewGroupLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        if (C1211300hW9.LIZLLL()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<C1I11> observer = this.y;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
        }
    }

    public final void s2(int i) {
        AbstractC887100YkL abstractC887100YkL = this.q;
        if (abstractC887100YkL != null) {
            abstractC887100YkL.LIZIZ = null;
        }
        IMExtKt.setHeight(this.itemView, t2(u2(Integer.valueOf(i))));
        AbstractC887100YkL abstractC887100YkL2 = this.q;
        if (abstractC887100YkL2 != null) {
            abstractC887100YkL2.LIZ(i);
        }
    }

    public final float u2(Integer num) {
        C886760Yjn c886760Yjn = C886760Yjn.LIZ;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c886760Yjn.getClass();
        return C886760Yjn.LIZIZ(context, num);
    }

    public final void w2(int i) {
        C864730XpM.LJIIJ(i, this.f2634t);
        this.s.setBackground(new ColorDrawable(0));
    }

    public final int t2(float f) {
        int size;
        C886760Yjn c886760Yjn = C886760Yjn.LIZ;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean z = this.l;
        List<Word> list = this.A.LIZ.f2633m;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        c886760Yjn.getClass();
        return C886760Yjn.LIZ(f, size, context, z);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Integer num;
        Window window;
        Integer numValueOf;
        List<Word> listLIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        if (!C885990YiY.LIZIZ(this.j)) {
            return;
        }
        if (!C885990YiY.LIZ(this.j)) {
            RecommendDoubleCardEventHelper recommendDoubleCardEventHelper = this.p;
            List<Word> list = this.f2633m;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            recommendDoubleCardEventHelper.getClass();
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            recommendDoubleCardEventHelper.LIZLLL(trendingShowMobEvent);
            trendingShowMobEvent.LLIIJI(numValueOf);
            trendingShowMobEvent.post();
            RecommendDoubleCardEventHelper recommendDoubleCardEventHelper2 = this.p;
            InterfaceC886810Yjs interfaceC886810Yjs = recommendDoubleCardEventHelper2.LIZJ;
            if (interfaceC886810Yjs != null && (listLIZ = interfaceC886810Yjs.LIZ()) != null) {
                int i = 0;
                for (Object obj : listLIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    recommendDoubleCardEventHelper2.LJ(trendingWordsShowMobEvent, (Word) obj, i);
                    trendingWordsShowMobEvent.post();
                    i = i2;
                }
            }
        }
        if (C1211300hW9.LIZLLL()) {
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0YkS
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.s2(windowSizeUpdate.LIZIZ.LIZJ);
                }
            };
            Activity activity = ViewUtils.getActivity(v);
            if ((activity instanceof FragmentActivity) && activity != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            Observer<C1I11> observer = this.y;
            if (observer != null) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                DuxWindowAdaptManager.LJIJJ(observer);
            }
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            duxWindowAdaptManager.getClass();
            this.y = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
            AbstractC887100YkL abstractC887100YkL = this.q;
            if (abstractC887100YkL != null && (num = abstractC887100YkL.LIZIZ) != null) {
                if (num.intValue() != t2(u2(null))) {
                    s2(C06SV.LIZJ(this.itemView.getContext()));
                }
            }
        }
        C864730XpM.LJI(this.itemView, 0, 0, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0YkP] */
    public C887080YkJ(View itemView, C0ZHL c0zhl) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = c0zhl;
        this.o = new C887190YkU(this);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.p = new RecommendDoubleCardEventHelper(context, this);
        this.r = new C886770Yjo();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xe6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f2634t = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xe7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.u = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xex);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.v = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xew);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.w = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lgd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.x = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.z = new InterfaceC886810Yjs() { // from class: X.0YkP
            @Override // X.InterfaceC886810Yjs
            public final List<Word> LIZ() {
                return this.LIZ.f2633m;
            }

            @Override // X.InterfaceC886810Yjs
            public final RecomWordData LIZIZ() {
                return this.LIZ.k;
            }

            @Override // X.InterfaceC886810Yjs
            public final List<Word> LIZJ() {
                return this.LIZ.n;
            }

            @Override // X.InterfaceC886810Yjs
            public final boolean LIZLLL() {
                return this.LIZ.l;
            }

            @Override // X.InterfaceC886810Yjs
            public final PopularRecommendData getPopularRecommendData() {
                return this.LIZ.j;
            }
        };
        this.A = new C1178740gfd(this, itemView);
    }
}
