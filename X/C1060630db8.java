package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentFragment$initViewModel$2;
import com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0db8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060630db8 extends BaseAdCommentFragment {
    public C1066080djv x;

    @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/comment/fragment/AdCommentFragment";
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AdCommentFragment";
    }

    @Override // X.AbstractC1060640db9
    public final void refresh() {
        HV(1);
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment
    public final void doLoadMore() {
        C1066080djv c1066080djv = this.x;
        if (c1066080djv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djv = null;
        }
        if (c1066080djv.g) {
            HV(2);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.d = (VideoCommentPageParam) arguments.getSerializable("comment_params");
        }
    }

    public final void HV(int i) {
        boolean zLIZIZ;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId2;
        AwemeRawAd awemeRawAdLIZIZ2;
        C1066080djv c1066080djv = this.x;
        String aid = null;
        if (c1066080djv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djv = null;
        }
        Aweme aweme = this.c;
        if (aweme != null) {
            zLIZIZ = AwemeAdRankUtilsKt.LIZIZ(aweme);
        } else {
            zLIZIZ = false;
        }
        if (i == 1) {
            c1066080djv.i = 1;
            GV(true);
            Aweme aweme2 = this.c;
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                creativeId2 = awemeRawAdLIZIZ2.getCreativeId();
            } else {
                creativeId2 = null;
            }
            int i2 = c1066080djv.i;
            int i3 = this.q;
            Aweme aweme3 = this.c;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            c1066080djv.Zk1(new C1066120djz(creativeId2, i2, i3, null, null, null, zLIZIZ, aid, 56));
            return;
        }
        xV().LLLLLILLIL(true);
        Aweme aweme4 = this.c;
        if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        int i4 = c1066080djv.i;
        int i5 = this.q;
        Aweme aweme5 = this.c;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        }
        C1066120djz c1066120djz = new C1066120djz(creativeId, i4, i5, null, null, null, zLIZIZ, aid, 56);
        if (c1066080djv.f) {
            return;
        }
        c1066080djv.h = 2;
        c1066080djv.Yk1(c1066120djz);
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment
    public final void CV(CommentStruct it, List<C1060600db5> newList) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(newList, "newList");
        JSONObject jSONObjectLJI = CommonAdUtilsKt.LJI(AwemeService.LJIJI().getAwemeById(it.getAwemeId()), "1270");
        if (jSONObjectLJI != null && (numValueOf = Integer.valueOf(jSONObjectLJI.optInt("top_link_status"))) != null && numValueOf.intValue() == 1) {
            return;
        }
        C1060600db5 c1060600db5 = new C1060600db5();
        c1060600db5.LIZ = 2;
        c1060600db5.LIZJ = it;
        c1060600db5.LIZLLL = this.c;
        ((ArrayList) newList).add(c1060600db5);
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        C1066080djv c1066080djvLIZ = C1064590dhW.LIZ(viewModelProviderOf);
        this.x = c1066080djvLIZ;
        if (c1066080djvLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1066080djvLIZ = null;
        }
        c1066080djvLIZ.a.observe(getViewLifecycleOwner(), new C507420JoP(new ALambdaS497S0200000_24(this, c1066080djvLIZ, 8)));
        c1066080djvLIZ.b.observe(getViewLifecycleOwner(), new C507420JoP(new ALambdaS497S0200000_24(c1066080djvLIZ, this, 9)));
        c1066080djvLIZ.e.observe(getViewLifecycleOwner(), new C507420JoP(new ALambdaS908S0100000_24(this, 101)));
        xV().o = new AdCommentFragment$initViewModel$2(this);
        xV().p = new ALambdaS908S0100000_24(this, 102);
    }
}
