package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.model.BrandCooperationConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.search.viewmodel.SearchAdEggViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877640YOh extends C877570YOa {
    public SearchAdEggViewModel LJ;
    public final TransmitHandler LJFF;
    public long LJI;

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZJ() {
        LJIJJ(false);
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZLLL() {
        LJIJJ(false);
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void onPlayCompleted() {
        LJIJJ(true);
    }

    @Override // X.C877570YOa, X.InterfaceC867880XuR
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C877640YOh(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchAdEggViewElement_<init>_handler");
        this.LJFF = transmitHandler;
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        SearchAdEggData searchAdEggData;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (searchAdEggData = awemeRawAdLIZIZ.getSearchAdEggData()) != null) {
            Context contextLJIIZILJ = LJIIZILJ();
            SearchAdEggViewModel searchAdEggViewModel = null;
            if ((contextLJIIZILJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) contextLJIIZILJ) != null) {
                if (this.LJ == null) {
                    ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragmentActivity, null, true);
                    if (viewModelProviderLIZIZ != null) {
                        searchAdEggViewModel = (SearchAdEggViewModel) viewModelProviderLIZIZ.get(SearchAdEggViewModel.class);
                    }
                    this.LJ = searchAdEggViewModel;
                }
                SearchAdEggViewModel searchAdEggViewModel2 = this.LJ;
                if (searchAdEggViewModel2 != null) {
                    searchAdEggViewModel2.Yk1(searchAdEggData, false);
                }
            }
        }
    }

    public final void LJIJJ(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAdEggData searchAdEggData;
        BrandCooperationConfig brandCooperationConfig;
        long j;
        if (this.LJ != null && Intrinsics.areEqual((Object) null, (Object) null)) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
        Aweme aweme = this.LIZJ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAdEggData = awemeRawAdLIZIZ.getSearchAdEggData()) != null && (brandCooperationConfig = searchAdEggData.getBrandCooperationConfig()) != null) {
            if (z) {
                j = 0;
            } else {
                j = this.LJI;
            }
            Integer brandVideoPlaySeconds = brandCooperationConfig.getBrandVideoPlaySeconds();
            if (brandVideoPlaySeconds != null) {
                long jIntValue = brandVideoPlaySeconds.intValue() * 1000;
                Runnable runnable = new Runnable() { // from class: X.0YOj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final C877640YOh c877640YOh;
                        SearchAdEggViewModel searchAdEggViewModel;
                        if ((this.a.LJ != null && Intrinsics.areEqual((Object) null, (Object) null)) || (searchAdEggViewModel = (c877640YOh = this.a).LJ) == null) {
                            return;
                        }
                        searchAdEggViewModel.b = new Runnable() { // from class: X.0YOk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C877640YOh c877640YOh2 = c877640YOh;
                                Aweme aweme2 = c877640YOh2.LIZJ;
                                if (aweme2 != null) {
                                    c877640YOh2.LIZ.LIZLLL.LIZ(aweme2);
                                }
                            }
                        };
                        C0YXN c0yxn = searchAdEggViewModel.a;
                        if (c0yxn == null) {
                            return;
                        }
                        c0yxn.show();
                    }
                };
                if (jIntValue >= j) {
                    this.LJFF.postDelayed(runnable, jIntValue - j);
                }
            }
            Integer videoFrozenSeconds = brandCooperationConfig.getVideoFrozenSeconds();
            if (videoFrozenSeconds != null) {
                long jIntValue2 = videoFrozenSeconds.intValue() * 1000;
                Runnable runnable2 = new Runnable() { // from class: X.0YOi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchAdEggViewModel searchAdEggViewModel = this.a.LJ;
                        if (searchAdEggViewModel != null && searchAdEggViewModel.isShowing()) {
                            this.a.LIZ.LIZLLL.pauseVideo();
                        }
                    }
                };
                if (jIntValue2 >= j) {
                    this.LJFF.postDelayed(runnable2, jIntValue2 - j);
                }
            }
        }
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void onPlayProgressChange(String str, long j, long j2) {
        this.LJI = j;
    }
}
