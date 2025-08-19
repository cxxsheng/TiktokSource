package X;

import Y.ACListenerS43S0100000_6;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdLabelPosition;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SingleColumnLabelPosition;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdTagView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YO4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YO4 extends C877570YOa {
    public SearchAdTagView LJ;

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZJ() {
        LJIJJ();
    }

    @Override // X.C877570YOa, X.InterfaceC867580Xtx
    public final void LIZLLL() {
        LJIJJ();
    }

    public final void LJIJJ() {
        if (LJIILLIIL() == null) {
            return;
        }
        this.LIZ.LIZJ.LIZ(r0.getShowLabelSeconds() * 1000, new Runnable() { // from class: X.0YO5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchAdTagView searchAdTagView = this.a.LJ;
                if (searchAdTagView != null) {
                    SearchAdTagView.LIZIZ(searchAdTagView);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YO4(C0YOX searchAdElementParam) {
        super(searchAdElementParam);
        Intrinsics.checkNotNullParameter(searchAdElementParam, "searchAdElementParam");
    }

    @Override // X.C877570YOa
    public final void LJIILL(Aweme aweme) {
        SearchData searchAdData;
        AdLabelPosition adLabelPosition;
        SingleColumnLabelPosition single;
        Integer outflow;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZJ = aweme;
        SearchAdTagView searchAdTagView = this.LJ;
        if (searchAdTagView != null) {
            searchAdTagView.setVisibility(8);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (adLabelPosition = searchAdData.getAdLabelPosition()) != null && (single = adLabelPosition.getSingle()) != null && (outflow = single.getOutflow()) != null && outflow.intValue() == 2) {
            return;
        }
        if (this.LJ == null) {
            this.LJ = (SearchAdTagView) C0YNY.LIZ(R.id.y_e_res_0x7f0aa4d7, R.layout.__res_0x7f0d119e, this.LIZLLL);
        }
        SearchAdTagView searchAdTagView2 = this.LJ;
        if (searchAdTagView2 != null) {
            searchAdTagView2.LIZ(LJIILLIIL());
        }
        SearchAdTagView searchAdTagView3 = this.LJ;
        if (searchAdTagView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdTagView3, new ACListenerS43S0100000_6(this, 432));
        }
    }
}
