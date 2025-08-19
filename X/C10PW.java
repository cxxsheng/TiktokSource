package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuserbiz.profile.RecommendUserParams;
import com.ss.android.ugc.aweme.recuserbiz.profile.container.BelowHeaderRecCardView;
import com.ss.android.ugc.aweme.service.RelationService;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10PW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10PW extends AbstractC19287710Rc implements C10S1 {
    public InterfaceC19288210Rh l;

    /* renamed from: m, reason: collision with root package name */
    public RecommendUserParams f3913m;
    public User n;
    public C10PX o;
    public BelowHeaderRecCardView p;
    public View q;

    @Override // X.C10S1
    public final InterfaceC1324000kRv Ki() {
        return this;
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.C10S1
    public final void NB() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/recuserbiz/profile/container/RecommendUserNewFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RecommendUserNewFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.q;
    }

    @Override // X.C10S1
    public final View vT() {
        return this.q;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void vz(FollowStatus status, User user) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!this.g && isViewValid() && status.getFollowStatus() != 0 && user != null && user.isBlock()) {
            clearData();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        RecommendUserParams recommendUserParams;
        String userId;
        String secUserId;
        C10Q6 c10q6LJIIJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_);
        this.p = (BelowHeaderRecCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bvn);
        Bundle arguments = getArguments();
        String previousPage = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("recommend_user_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof RecommendUserParams) {
            recommendUserParams = (RecommendUserParams) serializable;
        } else {
            recommendUserParams = null;
        }
        this.f3913m = recommendUserParams;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getBoolean("with_tab_layout");
        }
        BelowHeaderRecCardView belowHeaderRecCardView = this.p;
        if (belowHeaderRecCardView != null) {
            belowHeaderRecCardView.LIZ(2, this.n);
        }
        BelowHeaderRecCardView belowHeaderRecCardView2 = this.p;
        if (belowHeaderRecCardView2 != null) {
            belowHeaderRecCardView2.setVisibility(0);
        }
        RecommendUserParams recommendUserParams2 = this.f3913m;
        if (recommendUserParams2 != null) {
            userId = recommendUserParams2.getUserId();
        } else {
            userId = null;
        }
        RecommendUserParams recommendUserParams3 = this.f3913m;
        if (recommendUserParams3 != null) {
            secUserId = recommendUserParams3.getSecUserId();
        } else {
            secUserId = null;
        }
        RecommendUserParams recommendUserParams4 = this.f3913m;
        if (recommendUserParams4 != null) {
            previousPage = recommendUserParams4.getPreviousPage();
        }
        HV(null, userId, secUserId, null, previousPage);
        BelowHeaderRecCardView belowHeaderRecCardView3 = this.p;
        if (belowHeaderRecCardView3 != null) {
            InterfaceC192309105g interfaceC192309105gRecUserService = RelationService.INSTANCE.recUserService();
            Context context = getContext();
            if (context != null && (c10q6LJIIJ = interfaceC192309105gRecUserService.LJIIJ(context, this.o, belowHeaderRecCardView3)) != null) {
                c10q6LJIIJ.LJIIIZ(this.n);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C19512111Fk.LIZIZ.profileOutExpService().LIZ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ac4, viewGroup, false);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String previousPage;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        if (!data.LIZ) {
            User user = data.LIZIZ;
            this.n = user;
            if (user != null) {
                String uid = user.getUid();
                String secUid = user.getSecUid();
                Aweme aweme = data.LIZJ;
                String str = data.LJIILIIL;
                RecommendUserParams recommendUserParams = this.f3913m;
                if (recommendUserParams == null || (previousPage = recommendUserParams.getPreviousPage()) == null) {
                    previousPage = "";
                }
                HV(aweme, uid, secUid, str, previousPage);
                C10PX c10px = this.o;
                if (c10px != null) {
                    c10px.LJIIIIZZ = Integer.valueOf(data.LJIJJLI);
                }
            }
            if (z) {
                Bundle bundle = new Bundle();
                bundle.putSerializable("recommend_user_params", data.LJIILLIIL);
                bundle.putBoolean("with_tab_layout", data.LJIILL);
                setArguments(bundle);
                this.l = data.LJIJI;
                this.d = data.LIZLLL;
            }
        }
    }

    public final void HV(Aweme aweme, String str, String str2, String str3, String str4) {
        if (this.o == null) {
            C10PX c10px = new C10PX(0);
            this.o = c10px;
            c10px.LJII = 15;
            c10px.LJI = "others_homepage_no_publish";
        }
        C10PX c10px2 = this.o;
        if (c10px2 != null) {
            c10px2.LIZ = str;
            c10px2.LIZIZ = str2;
            c10px2.LIZJ = aweme;
            c10px2.LIZLLL = str3;
            c10px2.LJFF = str4;
        }
    }
}
