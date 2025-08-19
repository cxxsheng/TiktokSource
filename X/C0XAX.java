package X;

import Y.AObjectS158S0100000_20;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAX extends AbstractC2339708zQ {
    public final String b;
    public final String c;
    public C0XAI d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        super.onUnBind();
        C0XAI c0xai = this.d;
        QModel qModelLk1 = null;
        if (c0xai != null) {
            qModelLk1 = c0xai.Lk1();
        }
        if ((qModelLk1 instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModelLk1) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            C848450XAa.LIZ(c1318760kJT, 8);
        }
    }

    public final void U() {
        String aid;
        C0XAI c0xai = this.d;
        if (c0xai != null && getView().getVisibility() == 0 && c0xai.rK()) {
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(c0xai.getPageType(), c0xai.getAweme()));
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("enter_from", c0xai.getEventType());
            Aweme aweme = c0xai.getAweme();
            String authorUid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            pairArr[1] = TuplesKt.to("group_id", aid);
            pairArr[2] = TuplesKt.to("account_type", c0xai.ha1());
            Aweme aweme2 = c0xai.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            pairArr[3] = TuplesKt.to("author_id", authorUid);
            pairArr[4] = TuplesKt.to("log_pb", strLIZIZ);
            pairArr[5] = TuplesKt.to("danmaku_pub_show_style", this.c);
            pairArr[6] = TuplesKt.to("ad_type", String.valueOf(C848300X9l.LIZ(c0xai.getAweme())));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXVerticalMobShowPresenter", "com.ss.android.ugc.aweme.feed.danmaku.presenter.DanJXVerticalMobShowPresenter", "mobShow", "()V", "0");
        }
    }

    public C0XAX(String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        this.b = configKey;
        this.c = "3";
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        C848010X8i.LIZIZ(this.b).LJIIIZ(fragment, new Observer() { // from class: X.03C5
            @Override // androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
            }
        }, false);
        C0XAI c0xai = this.d;
        if (c0xai != null) {
            c0xai.wA0(fragment, new AObjectS158S0100000_20(this, 23));
        }
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        Intrinsics.checkNotNullParameter(model, "model");
        this.d = model;
        Fragment fragmentLJJLIL = model.LJJLIL();
        String aid = null;
        if (fragmentLJJLIL instanceof C1025120cfr) {
            c1025120cfr = (C1025120cfr) fragmentLJJLIL;
        } else {
            c1025120cfr = null;
        }
        Aweme aweme = model.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C946670adK.LIZIZ(c1025120cfr, aid);
        QModel qModelLk1 = model.Lk1();
        if ((qModelLk1 instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModelLk1) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            C848450XAa.LIZ(c1318760kJT, 0);
        }
        boolean zRK = model.rK();
        this.e = zRK;
        if (zRK) {
            U();
        }
    }
}
