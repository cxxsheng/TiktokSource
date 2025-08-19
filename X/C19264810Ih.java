package X;

import Y.ACListenerS75S0100000_38;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19264810Ih extends AmeBaseFragment implements InterfaceC19265010Ij {
    public AwemeListPanelParams c;
    public C10KT d;
    public InterfaceC1256904pA e;
    public View f;
    public View g;

    @Override // X.InterfaceC19265010Ij
    public final void dw() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsAwemeListRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsAwemeListRecommendFragment";
    }

    @Override // X.InterfaceC19265010Ij
    public final void zw() {
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        AwemeListPanelParams.ShareFeedStatus shareFeedStatus;
        super.setUserVisibleHint(z);
        if (z) {
            AwemeListPanelParams awemeListPanelParams = this.c;
            AwemeListPanelParams.ShareFeedStatus shareFeedStatus2 = null;
            if (awemeListPanelParams != null) {
                shareFeedStatus = awemeListPanelParams.LIZLLL;
            } else {
                shareFeedStatus = null;
            }
            if (shareFeedStatus != AwemeListPanelParams.ShareFeedStatus.SHARING_RECOMMEND) {
                if (awemeListPanelParams != null) {
                    shareFeedStatus2 = awemeListPanelParams.LIZLLL;
                }
                if (shareFeedStatus2 != AwemeListPanelParams.ShareFeedStatus.WATCHING) {
                    return;
                }
            }
            C19273010Ll.LJI(awemeListPanelParams, FlsFragmentTab.Recommend);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        TextView textView;
        String string;
        Resources resources;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vm8)).inflate();
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vl__res_0x7f0a8db8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vmt);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AwemeListPanelParams.ShareFeedStatus shareFeedStatus = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof DmtTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            Context context = getContext();
            if (context != null && (resources = context.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f113130);
            } else {
                string = null;
            }
            textView.setText(string);
        }
        AwemeListPanelParams awemeListPanelParams = this.c;
        if (awemeListPanelParams != null) {
            shareFeedStatus = awemeListPanelParams.LIZLLL;
        }
        if (shareFeedStatus == AwemeListPanelParams.ShareFeedStatus.SHARING_RECOMMEND) {
            View view2 = this.g;
            if (view2 != null) {
                C2193408bp.LIZ(view2);
            }
            View view3 = this.f;
            if (view3 != null) {
                C2193408bp.LIZIZ(view3);
            }
        } else {
            View view4 = this.g;
            if (view4 != null) {
                C2193408bp.LIZIZ(view4);
            }
            View view5 = this.f;
            if (view5 != null) {
                C2193408bp.LIZ(view5);
            }
        }
        View view6 = this.g;
        if (view6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view6, new View.OnTouchListener() { // from class: X.042C
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view7, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1 || action == 3) {
                            view7.animate().scaleX(1.0f).scaleY(1.0f).setDuration(240L).start();
                        }
                    } else {
                        view7.animate().scaleX(0.92f).scaleY(0.92f).setDuration(240L).start();
                    }
                    return view7.onTouchEvent(motionEvent);
                }
            });
        }
        View view7 = this.g;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, new ACListenerS75S0100000_38(this, 15));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d11bc, (ViewGroup) null);
    }
}
