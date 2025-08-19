package X;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.INewMomentMobModel;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.CloseUtils;
import com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentFloorScrollViewV3;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.TouchableLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.external.ISocialExpressService;
import com.ss.android.ugc.aweme.services.social.closefriends.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraActivityViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403440mW3 extends AbstractC1403370mVw {
    public TopNavigationBarView e;
    public MomentFloorScrollViewV3 f;
    public TouchableLayout g;
    public FrameLayout h;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        ((LinkedHashMap) C0CZM.LIZ).clear();
    }

    public final void LLIFFJFJJ() {
        boolean zBooleanValue;
        boolean z;
        C983003m5<Boolean> c983003m5;
        Boolean value;
        C1400630mRW c1400630mRWLJII = LJIIIIZZ().LIZIZ().LJII();
        if (c1400630mRWLJII != null && (c983003m5 = c1400630mRWLJII.a) != null && (value = c983003m5.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zLJFF = LJIILJJIL().LIZIZ().LJFF(this.c);
        IMomentCameraActivityViewModel iMomentCameraActivityViewModelLIZLLL = LJIIIIZZ().LIZJ().LIZLLL();
        if (iMomentCameraActivityViewModelLIZLLL != null) {
            if (zLJFF && !zBooleanValue) {
                z = false;
            } else {
                z = true;
            }
            IMomentCameraActivityViewModel.DefaultImpls.disableCamera$default(iMomentCameraActivityViewModelLIZLLL, z, false, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403440mW3(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    public final boolean LLII(boolean z) {
        if (LJIILIIL().d41().getValue() != MomentPageFloorFloorType.CAMERA) {
            return false;
        }
        return z;
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        INewMomentMobModel iNewMomentMobModelLIZ = LJIIIIZZ().LIZJ().LIZ();
        if (iNewMomentMobModelLIZ != null) {
            iNewMomentMobModelLIZ.LIZIZ(LJIIJ().getEnterType());
        }
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        C983003m5<Boolean> c983003m5;
        C983003m5<Boolean> c983003m52;
        IMomentCameraActivityViewModel iMomentCameraActivityViewModelLIZLLL;
        IMomentCameraStageViewModel iMomentCameraStageViewModelLJ;
        IMomentCameraStageViewModel iMomentCameraStageViewModelLJ2;
        MutableLiveData<MomentStageChangeEvent> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1403030mVO c1403030mVOLIZIZ = LJIIIIZZ().LIZJ().LIZIZ();
        if (c1403030mVOLIZIZ != null && (mutableLiveData = c1403030mVOLIZIZ.a) != null) {
            mutableLiveData.observe(lifecycleOwner(), new C508270Jpm(new ALambdaS913S0100000_29(this, 217)));
        }
        LJIILIIL().P30().observe(lifecycleOwner, new C508270Jpm(new ALambdaS913S0100000_29(this, 223)));
        LJIILIIL().d41().observe(lifecycleOwner, new C508270Jpm(new ALambdaS913S0100000_29(this, 221)), true);
        LJIILIIL().P30().observe(lifecycleOwner, new C508270Jpm(new ALambdaS913S0100000_29(this, 222)));
        if (!CloseUtils.LJFF(LJIIJ().getEnterType()) && (iMomentCameraStageViewModelLJ2 = LJIIIIZZ().LIZJ().LJ()) != null) {
            ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ2).setInitStage(MomentPageStage.CONSUME);
        }
        if (!(!Intrinsics.areEqual(Boolean.valueOf(LJIIJ().getLandingToNotesTab()), Boolean.TRUE)) && (iMomentCameraStageViewModelLJ = LJIIIIZZ().LIZJ().LJ()) != null) {
            ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ).setInitStage(MomentPageStage.NOTES_PUBLISH);
        }
        if (C1404240mXL.LIZ() && (iMomentCameraActivityViewModelLIZLLL = LJIIIIZZ().LIZJ().LIZLLL()) != null) {
            IMomentCameraActivityViewModel.DefaultImpls.disableCamera$default(iMomentCameraActivityViewModelLIZLLL, false, false, 3, null);
        }
        C1400630mRW c1400630mRWLJII = LJIIIIZZ().LIZIZ().LJII();
        if (c1400630mRWLJII != null && (c983003m52 = c1400630mRWLJII.a) != null) {
            c983003m52.observe(lifecycleOwner, new C508270Jpm(new ALambdaS913S0100000_29(this, 218)));
        }
        C1400630mRW c1400630mRWLJII2 = LJIIIIZZ().LIZIZ().LJII();
        if (c1400630mRWLJII2 != null && (c983003m5 = c1400630mRWLJII2.l) != null) {
            c983003m5.observe(lifecycleOwner, new C508270Jpm(new ALambdaS913S0100000_29(this, 219)));
        }
        LJJLI().LJI().observe(lifecycleOwner, new C508270Jpm(new ALambdaS913S0100000_29(this, 220)));
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        ISocialExpressService iSocialExpressServiceSocialExpressService;
        INowCameraComponentService nowComponentService;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (TopNavigationBarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4s9_res_0x7f0ac7af);
        this.f = (MomentFloorScrollViewV3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zkp);
        this.g = (TouchableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.od2);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_o_res_0x7f0a5fb4);
        this.h = frameLayout;
        if (frameLayout != null) {
            frameLayout.setFocusableInTouchMode(true);
        }
        if (!Intrinsics.areEqual(LJIIJ().getEnterType(), "feed") && !Intrinsics.areEqual(LJIIJ().getEnterType(), "list")) {
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 != null) {
                frameLayout2.setFocusable(true);
            }
            CrashlyticsWrapper.log("MomentFeedScrollView", "init content view and request focus");
            FrameLayout frameLayout3 = this.h;
            if (frameLayout3 != null) {
                frameLayout3.setImportantForAccessibility(2);
            }
            FrameLayout frameLayout4 = this.h;
            if (frameLayout4 != null) {
                frameLayout4.requestFocus();
            }
        }
        ICloseFriendsExternalService iCloseFriendsExternalServiceLIZJ = LJIIIIZZ().LIZJ().LIZJ();
        if (iCloseFriendsExternalServiceLIZJ != null && (nowComponentService = iCloseFriendsExternalServiceLIZJ.getNowComponentService()) != null) {
            nowComponentService.LIZJ(LLFII());
        }
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iSocialExpressServiceSocialExpressService = iExternalService.socialExpressService()) != null) {
            long clickEntryTimeStamp = LJIIJ().getClickEntryTimeStamp();
            String enterFrom = LJIIJ().getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            iSocialExpressServiceSocialExpressService.mobOnCloseFriendsEntryClicked(new CloseFriendsMobParams(clickEntryTimeStamp, enterFrom));
        }
    }
}
