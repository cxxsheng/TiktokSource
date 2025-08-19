package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.settings.CmtManagerSelectCmtLimit;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035250cwC extends AbstractC1037950d0Y {
    public C1035260cwD LJII;
    public DuxCheckBox LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public CmtModel LJIIJ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        C1035260cwD c1035260cwD;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        int size;
        Set<Comment> set;
        Set<Comment> set2;
        boolean z;
        Set<Comment> set3;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        if (commentItemViewState != null && (comment = commentItemViewState.getComment()) != null && (c1035260cwD = this.LJII) != null) {
            CmtModel cmtModel = c1035260cwD.LIZJ;
            boolean z2 = true;
            if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (mutableLiveData = c1046170dDo.LIZIZ) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
                DuxCheckBox duxCheckBox = c1035260cwD.LIZIZ;
                if (duxCheckBox != null) {
                    CmtModel cmtModel2 = c1035260cwD.LIZJ;
                    if (cmtModel2 != null && (set3 = cmtModel2.n) != null && set3.contains(comment)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    duxCheckBox.setChecked(z);
                }
                DuxCheckBox duxCheckBox2 = c1035260cwD.LIZIZ;
                CmtModel cmtModel3 = c1035260cwD.LIZJ;
                if (cmtModel3 != null && (set2 = cmtModel3.n) != null) {
                    size = set2.size();
                } else {
                    size = 0;
                }
                if (size >= CmtManagerSelectCmtLimit.LIZ()) {
                    if (duxCheckBox2 != null) {
                        CmtModel cmtModel4 = c1035260cwD.LIZJ;
                        if (cmtModel4 == null || (set = cmtModel4.n) == null || !set.contains(comment)) {
                            z2 = false;
                        }
                        duxCheckBox2.setEnabled(z2);
                    }
                } else if (duxCheckBox2 != null) {
                    duxCheckBox2.setEnabled(true);
                }
                View view = c1035260cwD.LIZ;
                if (view != null) {
                    view.setVisibility(0);
                }
                DuxCheckBox duxCheckBox3 = c1035260cwD.LIZIZ;
                if (duxCheckBox3 != null) {
                    duxCheckBox3.setVisibility(0);
                }
                View view2 = c1035260cwD.LIZ;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(c1035260cwD, comment, 362));
                    return;
                }
                return;
            }
            View view3 = c1035260cwD.LIZ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            DuxCheckBox duxCheckBox4 = c1035260cwD.LIZIZ;
            if (duxCheckBox4 == null) {
                return;
            }
            duxCheckBox4.setVisibility(8);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        Activity activity = ViewUtils.getActivity(itemView);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJIIJ = C0BMF.LIZ((FragmentActivity) activity);
        this.LJIIIIZZ = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xn_);
        if (CommentLargeFontFitPhaseThreeExp.LIZ()) {
            DuxCheckBox duxCheckBox = this.LJIIIIZZ;
            if (duxCheckBox != null) {
                duxCheckBox.setAdaptLargeFont(Boolean.TRUE);
            }
            DuxCheckBox duxCheckBox2 = this.LJIIIIZZ;
            if (duxCheckBox2 != null) {
                duxCheckBox2.LJ();
            }
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xn2);
        this.LJIIIZ = viewGroup;
        this.LJII = new C1035260cwD(viewGroup, this.LJIIIIZZ, this.LJIIJ);
    }
}
