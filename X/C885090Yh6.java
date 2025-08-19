package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalViewHolderLynx;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C885090Yh6 extends SearchMultiVideoViewHolder {
    public static final /* synthetic */ int s = 0;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public List<C885200YhH> f2625m;
    public ReadableMap n;
    public C617840O5b o;
    public C885120Yh9 p;
    public final SearchHorizontalViewHolderLynx q;
    public final SearchHorizontalSubHolder r;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder
    public final C0Y8U s2() {
        return this.q;
    }

    public final void v2() {
        if (C885150YhC.LIZ) {
            this.r.LJIIZILJ().setAdapter(this.r.LJIIZILJ().getAdapter());
        }
        this.r.LJIIZILJ().getRecycledViewPool().clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.r.LJIIZILJ());
    }

    public final void u2() {
        C0YD0 c0yd0;
        InterfaceC873680Y9b interfaceC873680Y9b;
        C885120Yh9 c885120Yh9 = this.p;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null) {
            WeakReference<InterfaceC873680Y9b> weakReference = c0yd0.LJIILIIL;
            if (weakReference != null) {
                interfaceC873680Y9b = weakReference.get();
            } else {
                interfaceC873680Y9b = null;
            }
            if (!Intrinsics.areEqual(interfaceC873680Y9b, this.q)) {
                c0yd0.LJIIIZ(new WeakReference<>(this.q));
            }
            C885120Yh9 c885120Yh92 = this.p;
            if (c885120Yh92 == null) {
                return;
            }
            c885120Yh92.LIZJ = this.o;
            List<C885200YhH> list = this.f2625m;
            if (list == null) {
                return;
            }
            for (C885200YhH c885200YhH : list) {
                List<Aweme> awemeList = c0yd0.LIZ.getAwemeList();
                if (awemeList == null) {
                    awemeList = CollectionsKt__CollectionsKt.emptyList();
                }
                c885200YhH.getClass();
                Intrinsics.checkNotNullParameter(awemeList, "<set-?>");
                c885200YhH.LIZJ = awemeList;
                c885200YhH.LIZLLL = Integer.valueOf(getRank());
                c885200YhH.LJ = this.n;
                List<C885200YhH> list2 = this.f2625m;
                if (list2 != null) {
                    list2.size();
                }
            }
            c885120Yh92.LIZIZ = list;
            this.f2625m = list;
            this.p = c885120Yh92;
            this.r.LJJI(c885120Yh92);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        C2(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (getActive()) {
            int i = C1220080hkJ.LIZ;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C2(C1220080hkJ.LIZ(itemView));
        }
        super.onViewAttachedToWindow(v);
    }

    public final void w2(int i) {
        C885120Yh9 c885120Yh9 = new C885120Yh9(C876030YIc.LIZ.LIZIZ(i));
        this.p = c885120Yh9;
        this.r.LJJI(c885120Yh9);
        u2();
    }

    public final void A2(C617840O5b c617840O5b) {
        C885310YhS c885310YhS;
        C881520YbL c881520YbL;
        this.o = c617840O5b;
        u2();
        InterfaceC873500Y8j interfaceC873500Y8jRQ = RQ();
        if (interfaceC873500Y8jRQ instanceof SearchHorizontalSubHolder) {
            SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = ((SearchMultiVideoAladdinCard) interfaceC873500Y8jRQ).LJIJ();
            if ((searchMultiVideoSubHolderLJIJ instanceof C885310YhS) && (c885310YhS = (C885310YhS) searchMultiVideoSubHolderLJIJ) != null && (c881520YbL = c885310YhS.o) != null) {
                c881520YbL.k = this.o;
            }
        }
    }

    public final void C2(C0YSS c0yss) {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        C0Y11 c0y11;
        InterfaceC872300Y3t interfaceC872300Y3t2;
        C0Y11 c0y112;
        LJIIIZ();
        a0 a0Var2 = null;
        if (c0yss != null) {
            a0Var = c0yss.LIZ;
        } else {
            a0Var = null;
        }
        this.i = a0Var;
        if (c0yss != null) {
            interfaceC872300Y3t = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t = null;
        }
        this.h = interfaceC872300Y3t;
        SearchHorizontalSubHolder searchHorizontalSubHolder = this.r;
        if (c0yss != null) {
            c0y11 = c0yss.LIZJ;
        } else {
            c0y11 = null;
        }
        searchHorizontalSubHolder.e = c0y11;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = searchHorizontalSubHolder.LJIJ();
        if (c0yss != null) {
            interfaceC872300Y3t2 = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t2 = null;
        }
        searchMultiVideoSubHolderLJIJ.d = interfaceC872300Y3t2;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ2 = this.r.LJIJ();
        if (c0yss != null) {
            c0y112 = c0yss.LIZJ;
        } else {
            c0y112 = null;
        }
        searchMultiVideoSubHolderLJIJ2.c = c0y112;
        SearchHorizontalViewHolderLynx searchHorizontalViewHolderLynx = this.q;
        Intrinsics.checkNotNull(searchHorizontalViewHolderLynx, "null cannot be cast to non-null type com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalViewHolderLynx");
        if (c0yss != null) {
            a0Var2 = c0yss.LIZ;
        }
        if (searchHorizontalViewHolderLynx.h && a0Var2 != null) {
            a0Var2.LJIJI(searchHorizontalViewHolderLynx.LIZ());
        }
        searchHorizontalViewHolderLynx.c = a0Var2;
    }

    public final void z2(Map<String, ? extends Object> logMap) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        HashMap map = new HashMap();
        for (Map.Entry entry : ((LinkedHashMap) logMap).entrySet()) {
            Object key = entry.getKey();
            if (entry.getValue() instanceof Map) {
                strValueOf = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue());
            } else {
                strValueOf = String.valueOf(entry.getValue());
            }
            map.put(key, strValueOf);
            if (Intrinsics.areEqual("enter_from", entry.getKey())) {
                ItemMobParam itemMobParamLJJJIL = LJJJIL();
                String enterFrom = String.valueOf(map.get("enter_from"));
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                itemMobParamLJJJIL.LJII = enterFrom;
                map.remove("enter_from");
            }
        }
        LJJJIL().LJJIIJZLJL = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t2(java.util.List<X.C885200YhH> r13) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C885090Yh6.t2(java.util.List):void");
    }

    public SearchHorizontalSubHolder x2(Context context, C0Y11 c0y11) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup parent = (ViewGroup) view;
        InterfaceC872300Y3t interfaceC872300Y3t = this.h;
        C885120Yh9 c885120Yh9 = this.p;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C885400Yhb c885400Yhb = new C885400Yhb(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d324b, parent));
        TextView textView = c885400Yhb.a;
        if (textView != null) {
            textView.setVisibility(8);
        }
        SearchHorizontalSubHolder searchHorizontalSubHolder = new SearchHorizontalSubHolder(context, c885400Yhb, interfaceC872300Y3t, c0y11);
        searchHorizontalSubHolder.LJJI(c885120Yh9);
        return searchHorizontalSubHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885090Yh6(Context lynxContext, View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11) {
        C0YD0 c0yd0;
        super(itemView, interfaceC872300Y3t, a0Var, true);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w37);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.l = viewGroup;
        SearchHorizontalViewHolderLynx searchHorizontalViewHolderLynx = new SearchHorizontalViewHolderLynx(itemView, a0Var, this.j);
        C885120Yh9 c885120Yh9 = this.p;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null) {
            c0yd0.LJIIIZ(new WeakReference<>(searchHorizontalViewHolderLynx));
        }
        this.q = searchHorizontalViewHolderLynx;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        SearchHorizontalSubHolder searchHorizontalSubHolderX2 = x2(lynxContext, c0y11);
        viewGroup.addView(searchHorizontalSubHolderX2.LJIILL());
        Qf(searchHorizontalSubHolderX2);
        searchHorizontalSubHolderX2.LJIJ().k = this;
        this.r = searchHorizontalSubHolderX2;
    }
}
