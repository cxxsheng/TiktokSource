package X;

import Y.ACListenerS61S0100000_24;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035240cwB extends AbstractC1037950d0Y {
    public View LJII;
    public CmtModel LJIIIIZZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        CmtModel cmtModel = this.LJIIIIZZ;
        if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (mutableLiveData = c1046170dDo.LIZIZ) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
            View viewLJIIL = LJIIL();
            if ((viewLJIIL instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJIIL) != null) {
                if (this.LJII == null) {
                    View view = new View(LJIIIZ());
                    this.LJII = view;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS61S0100000_24(this, 30));
                }
                if (viewGroup.indexOfChild(this.LJII) == -1 && (viewGroup instanceof FrameLayout)) {
                    viewGroup.addView(this.LJII, new FrameLayout.LayoutParams(-1, -1));
                }
                View view2 = this.LJII;
                if (view2 != null) {
                    view2.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.LJII;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        Activity activity = ViewUtils.getActivity(itemView);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJIIIIZZ = C0BMF.LIZ((FragmentActivity) activity);
    }
}
