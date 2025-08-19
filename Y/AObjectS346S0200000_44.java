package Y;

import X.AbstractC21596919Xg;
import X.C1080250e6m;
import X.C11B2;
import X.C1318760kJT;
import X.C1672040tVH;
import X.C19ZK;
import X.C1AVY;
import X.C2131108Gk;
import X.C21597019Xh;
import X.C21598619Xx;
import X.C21604219a1;
import X.C21607119aU;
import X.C21607219aV;
import X.C21608919am;
import X.C21628019dr;
import X.InterfaceC21628119ds;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedAnchorState;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AObjectS346S0200000_44 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        DetailFragment detailFragment = (DetailFragment) aObjectS346S0200000_44.l0;
        detailFragment.d.f(detailFragment.n, ((C1672040tVH) aObjectS346S0200000_44.l1).LIZJ);
        return Boolean.TRUE;
    }

    public static final Object invoke$4(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        ImageView imageView = (ImageView) aObjectS346S0200000_44.l0;
        ImageView imageView2 = (ImageView) aObjectS346S0200000_44.l1;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21607219aV c21607219aV = (C21607219aV) aObjectS346S0200000_44.l0;
        View view = (View) aObjectS346S0200000_44.l1;
        if (!c21607219aV.Q) {
            Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
            C21628019dr.LIZ(FeedRightMenu.SHARE, view, c21607219aV.h);
            c21607219aV.Q = true;
            return null;
        }
        return null;
    }

    public static final Object invoke$9(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21607119aU c21607119aU = (C21607119aU) aObjectS346S0200000_44.l0;
        View view = (View) aObjectS346S0200000_44.l1;
        if (!c21607119aU.f4529J) {
            Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
            C21628019dr.LIZ(FeedRightMenu.DIGG, view, c21607119aU.h);
            c21607119aU.f4529J = true;
            return null;
        }
        return null;
    }

    public static final Object invoke$10(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21597019Xh c21597019Xh = (C21597019Xh) aObjectS346S0200000_44.l0;
        FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) aObjectS346S0200000_44.l1;
        c21597019Xh.getClass();
        feedAnchorLayout.LJIILIIL();
        VideoItemParams videoItemParams = c21597019Xh.k;
        QUIModuleBusinessScene businessScene = c21597019Xh.q;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        C1080250e6m.LJFF(videoItemParams, businessScene, "anchor_info");
        return null;
    }

    public static final Object invoke$11(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        int i;
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS346S0200000_44.l0;
        Aweme aweme = (Aweme) aObjectS346S0200000_44.l1;
        c21604219a1.b.LJIIJ(R.id.jbj).LJIILIIL(C21604219a1.LJJJLL());
        AnimationImageView animationImageView = c21604219a1.D;
        if (animationImageView != null) {
            if (!CommonAdDataBaseUtils.LJLJI(aweme) && !aweme.isDelete()) {
                i = 0;
            } else {
                i = 8;
            }
            animationImageView.setVisibility(i);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21607219aV c21607219aV = (C21607219aV) aObjectS346S0200000_44.l0;
        View view = (View) aObjectS346S0200000_44.l1;
        c21607219aV.getClass();
        view.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new C19ZK(view)).start();
        return 0;
    }

    public static final Object invoke$5(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21597019Xh c21597019Xh = (C21597019Xh) aObjectS346S0200000_44.l0;
        FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) aObjectS346S0200000_44.l1;
        AbstractC21596919Xg abstractC21596919Xg = c21597019Xh.f4517t;
        C1318760kJT c1318760kJT = feedAnchorLayout.f8669t;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(abstractC21596919Xg.a), "show_poi_distance");
        }
        if (abstractC21596919Xg == C21598619Xx.c) {
            feedAnchorLayout.setVisibility(8);
            feedAnchorLayout.setPoiTagVisible(false);
            feedAnchorLayout.r = null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21597019Xh c21597019Xh = (C21597019Xh) aObjectS346S0200000_44.l0;
        FeedAnchorLayout feedAnchorLayout = (FeedAnchorLayout) aObjectS346S0200000_44.l1;
        c21597019Xh.getClass();
        RenamedLruCache<String, Long> renamedLruCache = C2131108Gk.LIZ;
        C2131108Gk.LIZ(c21597019Xh.k.getAweme().getAid(), FeedAnchorState.ONBIND);
        feedAnchorLayout.LIZJ(c21597019Xh.k.getAweme(), c21597019Xh.a.activity(), c21597019Xh.r, c21597019Xh.s, c21597019Xh.f4517t);
        return null;
    }

    public static final Object invoke$1(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        String aid;
        C21608919am c21608919am = (C21608919am) aObjectS346S0200000_44.l0;
        Boolean bool = (Boolean) aObjectS346S0200000_44.l1;
        c21608919am.getClass();
        if (bool.booleanValue() && AccountProxyService.userService().isLogin()) {
            C21607119aU c21607119aU = c21608919am.b;
            if (c21607119aU.z) {
                c21607119aU.LJJLL(false, false, false, c21607119aU.h);
                C21607119aU c21607119aU2 = c21608919am.b;
                if (c21607119aU2.h.getAid() == null) {
                    aid = "";
                } else {
                    aid = c21608919am.b.h.getAid();
                }
                c21607119aU2.LJJLIL(aid, c21608919am.b.h, 0);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS346S0200000_44 aObjectS346S0200000_44) {
        C21604219a1 c21604219a1 = (C21604219a1) aObjectS346S0200000_44.l0;
        User user = (User) aObjectS346S0200000_44.l1;
        if (c21604219a1.LJJLIIIJLJLI(user)) {
            ((RelativeLayout.LayoutParams) c21604219a1.y.getLayoutParams()).bottomMargin = (int) UIUtils.dip2Px(c21604219a1.N, 12.5f);
            return null;
        }
        if (C1AVY.b.LIZJ(user, C11B2.LIZ)) {
            c21604219a1.H.getLayoutParams();
            return null;
        }
        ((RelativeLayout.LayoutParams) c21604219a1.x.getLayoutParams()).bottomMargin = (int) UIUtils.dip2Px(c21604219a1.N, 10.0f);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$2(Y.AObjectS346S0200000_44 r13) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS346S0200000_44.invoke$2(Y.AObjectS346S0200000_44):java.lang.Object");
    }

    public AObjectS346S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public AObjectS346S0200000_44(C21608919am c21608919am, FeedItemFragmentVM feedItemFragmentVM, Boolean bool, int i) {
        this.$t = i;
        this.l0 = c21608919am;
        this.l1 = bool;
    }
}
