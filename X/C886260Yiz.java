package X;

import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.recom.EcomRecomWordsViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.ISearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Yiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886260Yiz implements InterfaceC859950Xhe {
    public final View LIZ;
    public final ISearchRecomWordModel LIZIZ;
    public final InterfaceC886250Yiy LIZJ;
    public EcomRecomWordsViewHolder LIZLLL;
    public final TransmitHandler LJ;
    public final RunnableC886280Yj1 LJFF;
    public final long LJI;
    public boolean LJII;

    @Override // X.InterfaceC859950Xhe
    public final void LIZJ() {
        LJ(this);
    }

    @Override // X.InterfaceC859950Xhe
    public final void onRenderFirstFrame() {
        LJ(this);
    }

    @Override // X.InterfaceC859950Xhe
    public final void LIZIZ() {
        this.LIZIZ.uR0();
    }

    @Override // X.InterfaceC859950Xhe
    public final void hide() {
        EcomRecomWordsViewHolder ecomRecomWordsViewHolder = this.LIZLLL;
        if (ecomRecomWordsViewHolder != null) {
            ecomRecomWordsViewHolder.LIZ();
        }
    }

    @Override // X.InterfaceC859950Xhe
    public final void onPlayCompleted() {
        this.LIZIZ.wj(new ALambdaS905S0100000_21(this, 41));
    }

    @Override // X.InterfaceC859950Xhe
    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
        this.LIZIZ.f70(this.LIZJ.LJIIZILJ());
    }

    public static void LJ(C886260Yiz c886260Yiz) {
        Boolean bool = Boolean.FALSE;
        EcomRecomWordsViewHolder ecomRecomWordsViewHolder = c886260Yiz.LIZLLL;
        if (ecomRecomWordsViewHolder != null) {
            Intrinsics.checkNotNull(ecomRecomWordsViewHolder);
            if (ecomRecomWordsViewHolder.LIZ.getVisibility() == 0) {
                return;
            }
        }
        c886260Yiz.LIZIZ.eU0(new ALambdaS494S0200000_21(c886260Yiz, bool, 17));
    }

    public final void LIZLLL(TrendingSource trendingSource) {
        boolean z;
        if (this.LJII) {
            return;
        }
        SearchResultParam searchResultParamLJJ = this.LIZJ.LJJ();
        Aweme awemeInfo = this.LIZJ.getAwemeInfo();
        if (awemeInfo == null) {
            awemeInfo = new Aweme();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ecom_recom_video_flag", 1);
        if (C013G.LIZ == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            linkedHashMap.put("has_recom_image", 1);
        } else {
            linkedHashMap.put("has_recom_image", 0);
        }
        linkedHashMap.put("need_personalized", Integer.valueOf(C176800fL.LIZ));
        if (searchResultParamLJJ != null) {
            EcomRecomWordsViewHolder ecomRecomWordsViewHolder = this.LIZLLL;
            if (ecomRecomWordsViewHolder != null) {
                Intrinsics.checkNotNull(ecomRecomWordsViewHolder);
                if (ecomRecomWordsViewHolder.LIZ.getVisibility() == 0) {
                    return;
                }
            }
            QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
            this.LIZIZ.f70(this.LIZJ.LJIIZILJ());
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.za8);
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d30f0);
                View viewInflate = viewStub.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                this.LIZLLL = new EcomRecomWordsViewHolder(viewInflate, new C886270Yj0(), new StaggeredGridLayoutManager(1, 0));
            }
            ISearchRecomWordModel.DefaultImpls.fetchData$default(this.LIZIZ, awemeInfo, searchResultParamLJJ, this.LIZJ.LJIIZILJ(), trendingSource, 1, 1, null, linkedHashMap, true, null, null, null, 3584, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Yj1] */
    public C886260Yiz(View itemView, SearchRecomWordModel searchRecomWordModel, InterfaceC886250Yiy videoViewHolder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
        this.LIZ = itemView;
        this.LIZIZ = searchRecomWordModel;
        this.LIZJ = videoViewHolder;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchEcomVideoRecommendWordsBlock_<init>_playTimer");
        this.LJ = transmitHandler;
        this.LJFF = new Runnable() { // from class: X.0Yj1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL(TrendingSource.VIDEO_AUTOPLAY);
            }
        };
        this.LJI = 5000L;
        final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 292);
        if (C882040YcB.LIZ.getEnableAsyncCreate()) {
            TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.0JbL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS852S0100000_21.invoke();
                }
            });
        } else {
            aLambdaS852S0100000_21.invoke();
        }
    }
}
