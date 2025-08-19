package X;

import Y.ACListenerS56S0200000_44;
import Y.ASListenerS3S0110000_44;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedHeightConfigAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.related.ChapterListAdapter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.SmoothScrollLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19Tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21587819Tt extends C1225190hsY {
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public ChapterListAdapter f4507t;
    public List<C19UQ> u;
    public C1679790thm v;
    public boolean x;
    public int w = -1;
    public int y = 1;

    public final void LJJJLL() {
        RecyclerView recyclerView;
        int i = this.w;
        if (i >= 0) {
            ChapterListAdapter chapterListAdapter = this.f4507t;
            if (chapterListAdapter != null) {
                chapterListAdapter.LLLLLIL(i);
            }
            RecyclerView recyclerView2 = this.s;
            if (recyclerView2 != null) {
                recyclerView2.scrollToPosition(this.w);
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null || recyclerView3.getChildCount() <= 0 || (recyclerView = this.s) == null) {
            return;
        }
        recyclerView.scrollToPosition(0);
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        int i;
        RecyclerView recyclerView;
        long currentPosition;
        int duration;
        int size;
        int i2;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        Video video;
        List<ChapterInfo> moreChapterList;
        super.LJJJJJL(qModel);
        Lazy lazy = DetailPagePanelC2FeedHeightConfigAB.LIZ;
        float fLIZ = DetailPagePanelC2FeedHeightConfigAB.LIZ(LJJIZ().getAweme());
        if (fLIZ == 0.56f) {
            i = 4;
        } else if (fLIZ == 0.7f) {
            i = 5;
        } else {
            i = 1;
        }
        this.y = i;
        this.v = new C1679790thm(LJJIZ());
        View viewLJJIJL = getQuery().LJJIJL();
        if (viewLJJIJL != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJIJL, R.id.vqc);
        } else {
            recyclerView = null;
        }
        this.s = recyclerView;
        ArrayList arrayList = new ArrayList();
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null) {
            for (ChapterInfo chapterInfo : moreChapterList) {
                String str = chapterInfo.desc;
                if (str != null && str.length() != 0) {
                    C19UQ c19uq = new C19UQ();
                    c19uq.LJ = chapterInfo.desc;
                    c19uq.LJFF = chapterInfo.timestamp;
                    arrayList.add(c19uq);
                }
            }
        }
        this.u = arrayList;
        this.w = -1;
        C1679790thm c1679790thm = this.v;
        if (c1679790thm != null) {
            currentPosition = c1679790thm.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        List<C19UQ> list = this.u;
        if (list != null) {
            Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(list).iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i4 = i3 + 1;
                if (((C19UQ) it.next()).LJFF <= currentPosition) {
                    this.w = (((ArrayList) list).size() - 1) - i3;
                    break;
                }
                i3 = i4;
            }
        }
        Context context = getQContext().context();
        List<C19UQ> list2 = this.u;
        C1679790thm c1679790thm2 = this.v;
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        this.f4507t = new ChapterListAdapter(context, list2, c1679790thm2, duration, new ALambdaS928S0100000_44(this, 108));
        SmoothScrollLayoutManager smoothScrollLayoutManager = new SmoothScrollLayoutManager(getQContext().context());
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(smoothScrollLayoutManager);
        }
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f4507t);
        }
        RecyclerView recyclerView4 = this.s;
        if (recyclerView4 != null) {
            recyclerView4.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView5 = this.s;
        if (recyclerView5 != null) {
            TimonTransmit.android_view_View_post(recyclerView5, new Runnable() { // from class: X.19Tu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJJLL();
                }
            });
        }
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        Aweme aweme3 = LJJIZ().getAweme();
        List<C19UQ> list3 = this.u;
        if (list3 != null) {
            size = ((ArrayList) list3).size();
        } else {
            size = 0;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ.o) != null && Intrinsics.areEqual(qArchLiveData3.getValue(), Boolean.TRUE)) {
            i2 = 6;
        } else {
            i2 = this.y;
        }
        Integer numValueOf = Integer.valueOf(size);
        c21588019Tv.getClass();
        C21588019Tv.LIZLLL("recommend_page", aweme3, numValueOf, false, false, i2, "rec_page_panel", "");
        RecyclerView recyclerView6 = this.s;
        if (recyclerView6 != null) {
            recyclerView6.addOnScrollListener(new ASListenerS3S0110000_44(this, 1));
        }
        C1679790thm c1679790thm3 = this.v;
        if (c1679790thm3 != null) {
            c1679790thm3.LLILLIZIL(getQContext().lifecycleOwner(), new ALambdaS928S0100000_44(this, 109));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ2.o) != null) {
            qArchLiveData2.observe(getQContext().lifecycleOwner(), new C957303hw(new ALambdaS928S0100000_44(this, 110)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ3.b) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C957303hw(new ALambdaS928S0100000_44(this, 111)));
        }
        View viewLJJIJL2 = getQuery().LJIIJ(R.id._1n1_res_0x7f0ab3f4).LJJIJL();
        if (viewLJJIJL2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL2, new ACListenerS56S0200000_44(viewLJJIJL2, this, 3));
        }
        C21588019Tv.LJIIL(null, LJJIZ().getAweme(), "recommend_page", null);
    }
}
