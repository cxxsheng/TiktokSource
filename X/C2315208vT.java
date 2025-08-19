package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.ColorUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2315208vT extends C2315308vU {
    public LottieAnimationView u;
    public DuxTextView v;
    public DuxImageView w;

    @Override // X.C2315308vU
    public final void LLLIL() {
        LottieAnimationView lottieAnimationView;
        getQuery().gone();
        LottieAnimationView lottieAnimationView2 = this.u;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && (lottieAnimationView = this.u) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // X.C2315308vU
    public final void LLLILZ() {
        LottieAnimationView lottieAnimationView;
        Aweme aweme;
        int i;
        getQuery().visible();
        if (this.b) {
            LottieAnimationView lottieAnimationView2 = this.u;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.playAnimation();
            }
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            String str = LLJZ().g1;
            LandscapeFeedItem landscapeFeedItem = this.l;
            String str2 = null;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            HashMap<String, String> map = LLJZ().G2;
            if (map != null) {
                str2 = map.get("search_params");
            }
            Pair[] pairArr = new Pair[2];
            C2302508tQ value = LLJZIJLIL().v1.getValue();
            if (value != null) {
                i = value.LIZ;
            } else {
                i = 0;
            }
            pairArr[0] = TuplesKt.to("screen_mode_status", C09CE.LJFF(i));
            pairArr[1] = TuplesKt.to("is_landscape_status", ProfileManager.VERSION);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            c21588019Tv.getClass();
            C21588019Tv.LJIIL(mapHashMapOf, aweme, str, str2);
            return;
        }
        LottieAnimationView lottieAnimationView3 = this.u;
        if (lottieAnimationView3 == null || !lottieAnimationView3.isAnimating() || (lottieAnimationView = this.u) == null) {
            return;
        }
        lottieAnimationView.pauseAnimation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315208vT(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        List<ChapterInfo> listLIZIZ = C2315108vS.LIZIZ(aweme);
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.p53).viewNullable();
            this.u = lottieAnimationView;
            if (lottieAnimationView != null) {
                ColorUtilsKt.LIZ(lottieAnimationView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse));
            }
            LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS888S0100000_4((C2315308vU) this, 398)));
            LLJZIJLIL().L.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS888S0100000_4((C2315308vU) this, 399)));
            LLJZIJLIL().M.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS888S0100000_4((C2315308vU) this, 400)));
            LLJZIJLIL().v2.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS888S0100000_4((C2315308vU) this, 401)));
            LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS888S0100000_4((C2315308vU) this, 402)));
            this.v = (DuxTextView) getQuery().find(R.id.p50).viewNullable();
            LLJZIJLIL().V1.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS477S0200000_4(this, (C2315208vT) listLIZIZ, (List<? extends ChapterInfo>) 59)), true);
            this.w = (DuxImageView) getQuery().find(R.id.p51).viewNullable();
            LLJLLL().B.observe(getQContext().lifecycleOwner(), new C1172404bX(new ALambdaS888S0100000_4(this, 394)));
            View viewViewNullable = getQuery().viewNullable();
            if (viewViewNullable != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(viewViewNullable, this, 223));
            }
        }
    }
}
