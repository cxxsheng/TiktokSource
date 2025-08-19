package X;

import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.abtest.AwemeControlExperiment;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09D4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09D4 extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public C09D6 v;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.w = false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLII() {
        Boolean boolValueOf;
        this.k = true;
        if (this.w) {
            LandscapeFeedItem landscapeFeedItem = this.u;
            C09D6 c09d6 = null;
            if (landscapeFeedItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem = null;
            }
            Aweme aweme = landscapeFeedItem.getAweme();
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(aweme.isLike());
            } else {
                boolValueOf = null;
            }
            if (!C0G0D.LIZLLL(boolValueOf)) {
                C09D6 c09d62 = this.v;
                if (c09d62 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diggHelper");
                } else {
                    c09d6 = c09d62;
                }
                c09d6.LIZ("click_like");
            }
            this.w = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09D4(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.08sD] */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        int i;
        String str;
        long diggCount;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        this.u = landscapeFeedItem;
        C09D6 c09d6 = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        boolean z = true;
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            i = -1;
        } else {
            i = 84;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2266508nc c2266508nc = (C2266508nc) view;
        String str2 = LLJZ().g1;
        String str3 = LLJZ().k4;
        if (str3 == null) {
            str3 = "";
        }
        LandscapeFeedItem landscapeFeedItem2 = this.u;
        if (landscapeFeedItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem2 = null;
        }
        boolean zIsFirst = landscapeFeedItem2.isFirst();
        ?? r6 = new C09D5() { // from class: X.08sD
            @Override // X.C09D5
            public final boolean LIZ() {
                Aweme aweme2;
                LandscapeFeedItem landscapeFeedItem3;
                Aweme aweme3;
                AwemeControl awemeControl;
                ILongVideoPlusService.LIZ.getClass();
                ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
                LandscapeFeedItem landscapeFeedItem4 = this.LIZ.LLJZ().A;
                if (landscapeFeedItem4 != null) {
                    aweme2 = landscapeFeedItem4.getAweme();
                } else {
                    aweme2 = null;
                }
                if (!iLongVideoPlusServiceLIZ.LJJ(aweme2) || !AwemeControlExperiment.LIZ() || (landscapeFeedItem3 = this.LIZ.LLJZ().A) == null || (aweme3 = landscapeFeedItem3.getAweme()) == null || (awemeControl = aweme3.getAwemeControl()) == null || !awemeControl.disableDigg) {
                    return false;
                }
                return true;
            }
        };
        HashMap map = new HashMap();
        if (C09C0.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        HashMap<String, String> map2 = LLJZ().G2;
        if (map2 != null) {
            map.putAll(map2);
        }
        LandscapeFeedItem landscapeFeedItem3 = LLJZ().A;
        if (landscapeFeedItem3 != null && landscapeFeedItem3.isFromMediumChannelPage()) {
            map.putAll(MLVideoCommonMobExtentionsKt.LJFF(landscapeFeedItem3.getAweme(), "homepage_mediumvideo_detail"));
        }
        this.v = new C09D6(context, i, str2, str3, c2266508nc, Integer.valueOf(zIsFirst ? 1 : 0), r6);
        ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(this, 377);
        LandscapeFeedItem landscapeFeedItem4 = this.u;
        if (landscapeFeedItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem4 = null;
        }
        Aweme aweme2 = landscapeFeedItem4.getAweme();
        if (aweme2 != null) {
            C09D6 c09d62 = this.v;
            if (c09d62 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggHelper");
                c09d62 = null;
            }
            LandscapeFeedItem landscapeFeedItem5 = this.u;
            if (landscapeFeedItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem5 = null;
            }
            boolean zIsFromXiGua = landscapeFeedItem5.isFromXiGua();
            LandscapeFeedItem landscapeFeedItem6 = this.u;
            if (landscapeFeedItem6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                landscapeFeedItem6 = null;
            }
            c09d62.getClass();
            c09d62.LJIIIIZZ = aweme2;
            c09d62.LJIIJ = zIsFromXiGua;
            c09d62.LJIIIZ = landscapeFeedItem6;
            C09D7 c09d7 = c09d62.LJI;
            if (c09d7 != null) {
                c09d7.LJFF = aweme2;
                Intrinsics.checkNotNull(aweme2);
                String strLIZIZ = C877450YNo.LIZIZ(aweme2);
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    c09d7.LJII.setText(strLIZIZ);
                }
                Aweme aweme3 = c09d7.LJFF;
                Intrinsics.checkNotNull(aweme3);
                if (aweme3.getStatistics() == null) {
                    diggCount = 0;
                } else {
                    Aweme aweme4 = c09d7.LJFF;
                    Intrinsics.checkNotNull(aweme4);
                    AwemeStatistics statistics = aweme4.getStatistics();
                    Intrinsics.checkNotNull(statistics);
                    diggCount = statistics.getDiggCount();
                }
                c09d7.LIZLLL = diggCount;
                Aweme aweme5 = c09d7.LJFF;
                Intrinsics.checkNotNull(aweme5);
                c09d7.LJ = aweme5.getUserDigg();
                Aweme aweme6 = c09d7.LJFF;
                Intrinsics.checkNotNull(aweme6);
                if (aweme6.getUserDigg() != 1) {
                    z = false;
                }
                c09d7.LIZJ(z, false);
            }
        }
        C09D6 c09d63 = this.v;
        if (c09d63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diggHelper");
        } else {
            c09d6 = c09d63;
        }
        c09d6.getClass();
        c09d6.LJIIJJI = aLambdaS835S0100000_4;
        LLJZIJLIL().U.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 111));
        if (LandscapeLayoutUIOpt.LIZ()) {
            Query query = getQuery();
            int i2 = C2297808sf.LJIIJ;
            query.expandTouchSize(0, i2, 0, i2);
        } else {
            Query query2 = getQuery();
            int i3 = C2297808sf.LJIIIIZZ;
            query2.expandTouchSize(0, i3, 0, i3);
        }
    }
}
