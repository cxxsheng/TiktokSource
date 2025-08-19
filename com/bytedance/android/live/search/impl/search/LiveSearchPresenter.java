package com.bytedance.android.live.search.impl.search;

import X.C0BBM;
import X.C0BBN;
import X.C0BBQ;
import X.C0BBR;
import X.C0BBV;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.search.impl.search.LiveSearchPresenter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSearchPresenter {
    public static final /* synthetic */ int LJIIJ = 0;
    public final C0BBQ<C0BBR> LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public long LJFF;
    public String LJI;
    public C0BBN LJII;
    public Disposable LJIIIIZZ;
    public final C0BBM LJIIIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0BBO] */
    public LiveSearchPresenter(C0BBQ<C0BBR> presenterCallback) {
        Intrinsics.checkNotNullParameter(presenterCallback, "presenterCallback");
        this.LIZ = presenterCallback;
        this.LIZLLL = "";
        this.LJ = true;
        this.LJI = "normal_search";
        this.LJIIIZ = new C0BBM(new C0BBV() { // from class: X.0BBO
            @Override // X.C0BBV
            public final void LIZJ() {
                LiveSearchPresenter liveSearchPresenter = this.LIZ;
                liveSearchPresenter.LIZIZ = false;
                C0BBQ<C0BBR> c0bbq = liveSearchPresenter.LIZ;
                new JsonObject();
                c0bbq.JS();
            }

            @Override // X.C0BBV
            public final void LIZ(Throwable exception, boolean z) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                LiveSearchPresenter liveSearchPresenter = this.LIZ;
                liveSearchPresenter.LIZIZ = false;
                if (z) {
                    liveSearchPresenter.LIZ.showLoadMoreError(new Exception(exception));
                } else {
                    liveSearchPresenter.LIZ.showLoadError(new Exception(exception));
                }
            }

            @Override // X.C0BBV
            public final void LIZIZ(C0BBU response, boolean z, String keyWord) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                LiveSearchPresenter liveSearchPresenter = this.LIZ;
                liveSearchPresenter.LIZIZ = false;
                liveSearchPresenter.LJ = true;
                List<C0BBR> listLJFF = response.LJFF();
                if (listLJFF != null && (!listLJFF.isEmpty())) {
                    LiveSearchPresenter liveSearchPresenter2 = this.LIZ;
                    if (z) {
                        liveSearchPresenter2.LJII = response.LJIIJ(liveSearchPresenter2.LJII);
                        liveSearchPresenter2.LIZ.LN(listLJFF, liveSearchPresenter2.LJ);
                        return;
                    } else {
                        liveSearchPresenter2.LJII = response.LIZ();
                        liveSearchPresenter2.LIZ.GA(listLJFF, liveSearchPresenter2.LJ, keyWord, true);
                        return;
                    }
                }
                LiveSearchPresenter liveSearchPresenter3 = this.LIZ;
                if (z) {
                    return;
                }
                liveSearchPresenter3.LIZ.JS();
            }
        });
    }

    public final void LIZ(String keyWord, String str, boolean z) {
        int i;
        String str2;
        String str3;
        Disposable disposable;
        Disposable disposable2;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (this.LIZIZ && (disposable = this.LJIIIIZZ) != null && !disposable.isDisposed() && (disposable2 = this.LJIIIIZZ) != null) {
            disposable2.dispose();
        }
        if (!TextUtils.isEmpty(str)) {
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            this.LJI = str3;
        }
        String str4 = "normal_search";
        if (Intrinsics.areEqual("default_search_keyword", str)) {
            this.LJI = "normal_search";
        }
        C0BBM c0bbm = this.LJIIIZ;
        if (z) {
            i = 10;
        } else {
            i = 21;
        }
        c0bbm.LIZJ = i;
        if (z) {
            str2 = "homepage_fresh-live_cover";
        } else {
            str2 = "live_merge-live_cover";
        }
        c0bbm.LIZLLL = str2;
        this.LIZIZ = true;
        long j = this.LJFF + 1;
        this.LJFF = j;
        this.LIZJ = 0L;
        this.LIZ.showLoading();
        ILiveSearchApi iLiveSearchApi = (ILiveSearchApi) LiveClient.get().getService(ILiveSearchApi.class);
        long j2 = this.LIZJ;
        if (!TextUtils.isEmpty(this.LJI)) {
            str4 = this.LJI;
        }
        String needPersonalRecommend = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getNeedPersonalRecommend();
        if (needPersonalRecommend == null) {
            needPersonalRecommend = ProfileManager.VERSION;
        }
        Observable<C0BBN> observableSearchLiveList = iLiveSearchApi.searchLiveList("https://search.amemv.com/aweme/v1/live/search/", j2, keyWord, 12, str4, "aweme_live_square", "", needPersonalRecommend, ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).getCurrentBcmChain());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJIIIIZZ = observableSearchLiveList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(j, this, keyWord, 37), 294), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 532), 294));
    }
}
