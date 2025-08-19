package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.InteractAudienceInviteListFragmentV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293270BUs extends C0BSY implements C0BV2 {
    public static final /* synthetic */ int n = 0;
    public View f;
    public DouyinLoadingLayout g;
    public NestedScrollView h;
    public C293290BUu j;
    public InteractAudienceInviteListFragmentV2 k;
    public DataCenter l;

    /* renamed from: m, reason: collision with root package name */
    public int f1405m;

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceListFragmentV2";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceListFragmentV2";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final String getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a292);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // X.C0BV2
    public final void xa() {
        DouyinLoadingLayout douyinLoadingLayout = this.g;
        if (douyinLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            douyinLoadingLayout = null;
        }
        douyinLoadingLayout.setVisibility(8);
    }

    @Override // X.C0BV2
    public final void eD() {
        int i = this.f1405m + 1;
        this.f1405m = i;
        if (i >= 2) {
            DouyinLoadingLayout douyinLoadingLayout = this.g;
            if (douyinLoadingLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                douyinLoadingLayout = null;
            }
            douyinLoadingLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [X.0BUu, X.0BUx, com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2] */
    public final void CV() {
        ALogger.i("InteractAudienceListFragmentV2", "interact audience loadListFragment");
        C293290BUu c293290BUu = this.j;
        C293290BUu c293290BUu2 = c293290BUu;
        if (c293290BUu == null) {
            C0BUS mDialog = this.c;
            Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
            ?? r4 = new BaseTalkApplyListFragmentV2() { // from class: X.0BUu
                public static final /* synthetic */ int M = 0;

                @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2, X.AbstractC293320BUx, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceApplyListFragmentV2";
                }

                @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2, X.AbstractC293320BUx, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "InteractAudienceApplyListFragmentV2";
                }

                @Override // X.C04YA, androidx.fragment.app.Fragment
                public final void onResume() {
                    super.onResume();
                    BV();
                }

                @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2, X.C04YA, androidx.fragment.app.Fragment
                public final void onDestroy() {
                    super.onDestroy();
                    C293300BUv c293300BUv = this.d;
                    if (c293300BUv != null) {
                        c293300BUv.LIZ = null;
                    }
                }

                @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2
                public final void CV() {
                    super.CV();
                    InterfaceC271210AdI interactAudienceService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService();
                    Context context = getContext();
                    interactAudienceService.getClass();
                    if (C0BSG.LIZ() && context != null) {
                        C297320BeJ.LIZIZ(context, "apply_panel");
                    }
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [X.0BUv, X.0By2] */
                @Override // com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2, X.C04YA, androidx.fragment.app.Fragment
                public final void onCreate(Bundle bundle) {
                    super.onCreate(bundle);
                    final IRoom iRoom = this.f5880t;
                    ?? r1 = new BaseTalkApplyListPresenter(iRoom, this) { // from class: X.0BUv
                        public final IRoom LJIIIIZZ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(iRoom, this);
                            Intrinsics.checkNotNullParameter(this, "view");
                            this.LJIIIIZZ = iRoom;
                        }
                    };
                    this.d = r1;
                    r1.LIZ = this;
                }
            };
            r4.c = mDialog;
            r4.j = this;
            r4.C = true;
            this.j = r4;
            c293290BUu2 = r4;
        }
        InteractAudienceInviteListFragmentV2 interactAudienceInviteListFragmentV2 = this.k;
        if (interactAudienceInviteListFragmentV2 == null) {
            C0BUS mDialog2 = this.c;
            Intrinsics.checkNotNullExpressionValue(mDialog2, "mDialog");
            DataCenter dataCenter = this.l;
            interactAudienceInviteListFragmentV2 = new InteractAudienceInviteListFragmentV2();
            interactAudienceInviteListFragmentV2.c = mDialog2;
            interactAudienceInviteListFragmentV2.s = dataCenter;
            interactAudienceInviteListFragmentV2.q = this;
            interactAudienceInviteListFragmentV2.o = true;
            this.k = interactAudienceInviteListFragmentV2;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        if (!c293290BUu2.isAdded()) {
            fragmentTransactionBeginTransaction.add(R.id.l0__res_0x7f0a511b, c293290BUu2, "apply_list");
        }
        if (!interactAudienceInviteListFragmentV2.isAdded()) {
            fragmentTransactionBeginTransaction.add(R.id.l17, interactAudienceInviteListFragmentV2, "invite_list");
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d399f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = douyinLoadingLayout;
        if (douyinLoadingLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            douyinLoadingLayout = null;
        }
        douyinLoadingLayout.setVisibility(0);
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fo0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = (NestedScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null && c0c3eLIZ.LJLJJLL(2)) {
            CV();
        }
        View view2 = this.f;
        if (view2 != null) {
            return view2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        return null;
    }
}
