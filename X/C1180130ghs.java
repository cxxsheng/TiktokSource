package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.GSAttachedText;
import com.ss.android.ugc.aweme.discover.model.GsIconStruct;
import com.ss.android.ugc.aweme.discover.model.GsIconStructKt;
import com.ss.android.ugc.aweme.discover.model.GsLabel;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import com.ss.android.ugc.aweme.discover.model.GsTitle;
import com.ss.android.ugc.aweme.discover.model.GsTypeData;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180130ghs extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final DmtTabLayout b;
    public final int c;
    public final C1179850ghQ d;
    public int e;
    public final HashSet<GuideSearchWord> f;
    public final LinkedList<Pair<GuideSearchWord, Integer>> g;
    public List<GsTypeData> h;
    public int i;
    public String j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public GsTab f3000m;
    public boolean n;
    public InterfaceC1179700ghB o;
    public Fragment p;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<GsTypeData> list = this.h;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        GsTypeData gsTypeData;
        List<GsTypeData> list = this.h;
        if (list != null && (gsTypeData = list.get(i)) != null) {
            return gsTypeData.getViewType();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C1180160ghv) {
            C1180160ghv c1180160ghv = (C1180160ghv) holder;
            GuideSearchWord guideSearchWordI2 = c1180160ghv.i2();
            int i = c1180160ghv.q;
            if (this.f.contains(guideSearchWordI2)) {
                return;
            }
            if (this.e == 1) {
                DmtTabLayout dmtTabLayout = this.b;
                if (dmtTabLayout != null) {
                    if (dmtTabLayout.getSelectedTabPosition() == this.i) {
                        LLLLIL(guideSearchWordI2, i);
                        return;
                    } else {
                        this.g.add(new Pair<>(guideSearchWordI2, Integer.valueOf(i)));
                        return;
                    }
                }
                LLLLIL(guideSearchWordI2, i);
                return;
            }
            LLLLIL(guideSearchWordI2, i);
        }
    }

    public final void LLLLIL(final GuideSearchWord word, final int i) {
        Intrinsics.checkNotNullParameter(word, "word");
        if (!this.f.contains(word)) {
            this.f.add(word);
            Runnable runnable = new Runnable() { // from class: X.0gha
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    String id;
                    String name;
                    String strLIZ;
                    GsTitle title;
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    trendingWordsShowMobEvent.LLIIL("guide_search");
                    String str2 = "search_order_center";
                    if (C1178790gfi.LIZ(this.a.a)) {
                        str = "search_order_center";
                    } else {
                        str = "ecommerce";
                    }
                    trendingWordsShowMobEvent.LJZI(str);
                    if (!C1178790gfi.LIZ(this.a.a)) {
                        str2 = "search_ecommerce";
                    }
                    trendingWordsShowMobEvent.LJJIJIIJI(str2);
                    trendingWordsShowMobEvent.LJJIJIL(word.getId());
                    trendingWordsShowMobEvent.LLIIIZ(word.getWord());
                    trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
                    GsTab gsTab = this.a.f3000m;
                    String text = null;
                    if (gsTab != null) {
                        id = gsTab.getId();
                    } else {
                        id = null;
                    }
                    trendingWordsShowMobEvent.LLFFF(id);
                    GsTab gsTab2 = this.a.f3000m;
                    if (gsTab2 != null && (title = gsTab2.getTitle()) != null) {
                        name = title.getName();
                    } else {
                        name = null;
                    }
                    trendingWordsShowMobEvent.LLFF(name);
                    trendingWordsShowMobEvent.LLFII(Integer.valueOf(this.a.i));
                    GsIconStruct icon = word.getIcon();
                    if (icon != null) {
                        strLIZ = GsIconStructKt.LIZ(icon);
                    } else {
                        strLIZ = null;
                    }
                    trendingWordsShowMobEvent.LJJI("label_content", strLIZ);
                    GuideSearchWord guideSearchWord = word;
                    List<GSAttachedText> attachedTextList = guideSearchWord.getAttachedTextList();
                    if (attachedTextList != null && attachedTextList.size() > 0) {
                        try {
                            trendingWordsShowMobEvent.LJJI("sub_content", new Gson().toJson(guideSearchWord.getAttachedTextList()));
                            Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                            Result.m1866constructorimpl(trendingWordsShowMobEvent);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.gui3.ada.CommodityGuideSearchV3RycAdapter$sendShowMobEventByItem$mobShow$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    trendingWordsShowMobEvent.LJLLLLLL(word.getQueryId());
                    trendingWordsShowMobEvent.LJJLL(this.a.j);
                    trendingWordsShowMobEvent.LJJLIIIJ(this.a.j);
                    trendingWordsShowMobEvent.LJJLIIJ(0);
                    trendingWordsShowMobEvent.LJZ(this.a.l);
                    trendingWordsShowMobEvent.LJJLIIIJJI(GsIconStructKt.LIZIZ(word));
                    trendingWordsShowMobEvent.LLIILII(GsIconStructKt.LIZJ(word));
                    GsLabel label = word.getLabel();
                    if (label != null) {
                        text = label.getText();
                    }
                    trendingWordsShowMobEvent.LJJI("attribute", text);
                    C1169910gRO.LIZIZ(new RunnableC884940Ygr(trendingWordsShowMobEvent));
                }
            };
            C1180050ghk c1180050ghkLIZ = C1180040ghj.LIZ(this.p);
            if (c1180050ghkLIZ != null) {
                if (c1180050ghkLIZ.c) {
                    runnable.run();
                } else {
                    ((ArrayList) c1180050ghkLIZ.b).add(runnable);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = null;
        if (i == 2) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                view = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d301d, parent);
            }
            if (view == null) {
                view = new View(this.a);
            }
            return new C1180250gi4(view, this.c);
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ2 != null) {
            view = iSearchBusinessServiceLIZIZ2.LJJJJJ(R.layout.__res_0x7f0d2f57, parent);
        }
        if (view == null) {
            view = new View(this.a);
        }
        return new C1180160ghv(view, this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x073e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r39, int r40) {
        /*
            Method dump skipped, instructions count: 1908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1180130ghs.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C1180130ghs(Context context, DmtTabLayout dmtTabLayout, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = dmtTabLayout;
        this.c = i;
        this.d = new C1179850ghQ();
        this.e = 1;
        this.f = new HashSet<>();
        this.g = new LinkedList<>();
        this.i = -1;
    }
}
