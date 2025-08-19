package X;

import Y.ACListenerS43S0100000_6;
import Y.ACListenerS66S0100000_29;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0mVL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403000mVL extends AbstractC1403370mVw {
    public static final float g = FunctoolsKt.LIZJ(100);
    public TopNavigationBarView e;
    public ITopNavigationBarViewModel f;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLIFFJFJJ() {
        int iIntValue;
        InterfaceC1403590mWI interfaceC1403590mWISL0 = LJIILIIL().sL0();
        if (interfaceC1403590mWISL0 != null) {
            interfaceC1403590mWISL0.LIZIZ();
        }
        MomentPageFloorFloorType momentPageFloorFloorType = MomentPageFloorFloorType.CAMERA;
        Integer num = (Integer) LJIILIIL().N8().getValue();
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = (Integer) LJIILIIL().P30().getValue();
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        float f = iIntValue2;
        float f2 = g;
        if (f > f2) {
            Math.min(Math.max(iIntValue - (f * 1.0f), 0.0f), f2);
        }
    }

    public final void LLIIII() {
        MomentPageStage momentPageStage;
        MomentPageStage momentPageStage2;
        TopNavigationBarView topNavigationBarView;
        ImageView imageView;
        if (LJIILIIL().ds().getValue() == IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR) {
            TopNavigationBarView topNavigationBarView2 = this.e;
            if (topNavigationBarView2 != null) {
                TopNavigationBarView.LIZ(topNavigationBarView2, true);
                topNavigationBarView2.setFoundationViewVisible(false);
            }
            if (CloseFriendsRelationService.LIZIZ.LIZLLL() && (topNavigationBarView = this.e) != null && (imageView = topNavigationBarView.b) != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        IMomentCameraStageViewModel iMomentCameraStageViewModelLJ = LJIIIIZZ().LIZJ().LJ();
        MomentPageStage momentPageStage3 = null;
        if (iMomentCameraStageViewModelLJ != null) {
            momentPageStage = ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ).d;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.NOTES_PUBLISH) {
            TopNavigationBarView topNavigationBarView3 = this.e;
            if (topNavigationBarView3 == null) {
                return;
            }
            TopNavigationBarView.LIZ(topNavigationBarView3, false);
            return;
        }
        TopNavigationBarView topNavigationBarView4 = this.e;
        if (topNavigationBarView4 != null) {
            TopNavigationBarView.LIZ(topNavigationBarView4, false);
            topNavigationBarView4.setFoundationViewVisible(true);
        }
        IMomentCameraStageViewModel iMomentCameraStageViewModelLJ2 = LJIIIIZZ().LIZJ().LJ();
        if (iMomentCameraStageViewModelLJ2 != null) {
            momentPageStage2 = ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ2).d;
        } else {
            momentPageStage2 = null;
        }
        if (momentPageStage2 == MomentPageStage.CONSUME) {
            return;
        }
        IMomentCameraStageViewModel iMomentCameraStageViewModelLJ3 = LJIIIIZZ().LIZJ().LJ();
        if (iMomentCameraStageViewModelLJ3 != null) {
            momentPageStage3 = ((NowCameraStageViewModel) iMomentCameraStageViewModelLJ3).d;
        }
        LLII(momentPageStage3);
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403000mVL(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReciveWidgetInstallSuccessEvent(C1119740f8T event) {
        TopNavigationBarView topNavigationBarView;
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C8389039k.LIZ() && (topNavigationBarView = this.e) != null && (view = topNavigationBarView.e) != null) {
            view.setVisibility(8);
        }
    }

    public final void LLII(MomentPageStage momentPageStage) {
        boolean z;
        boolean z2;
        boolean z3;
        int backIcon;
        if (momentPageStage == null) {
            return;
        }
        TopNavigationBarView topNavigationBarView = this.e;
        if (topNavigationBarView != null) {
            if (momentPageStage == MomentPageStage.SHOOT) {
                z = true;
            } else {
                z = false;
            }
            if (momentPageStage == MomentPageStage.NOTES_PUBLISH) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (momentPageStage == MomentPageStage.ALBUM) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z && !z3 && !z2) {
                backIcon = R.drawable.__res_0x7f081e4a;
            } else {
                backIcon = topNavigationBarView.getBackIcon();
            }
            topNavigationBarView.setLeftIcon(backIcon);
        }
        TopNavigationBarView topNavigationBarView2 = this.e;
        if (topNavigationBarView2 != null) {
            int i = C1403010mVM.LIZ[momentPageStage.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    View textStickerIcon = topNavigationBarView2.getTextStickerIcon();
                    if (textStickerIcon != null) {
                        textStickerIcon.setVisibility(8);
                    }
                    View publishRatioIcon = topNavigationBarView2.getPublishRatioIcon();
                    if (publishRatioIcon != null) {
                        publishRatioIcon.setVisibility(8);
                    }
                    topNavigationBarView2.setVisibility(0);
                    ImageView imageView = topNavigationBarView2.a;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    ImageView imageView2 = topNavigationBarView2.b;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    topNavigationBarView2.setFoundationViewVisible(true);
                    return;
                }
                topNavigationBarView2.setVisibility(0);
                ImageView imageView3 = topNavigationBarView2.b;
                if (imageView3 != null) {
                    imageView3.setVisibility(4);
                }
                topNavigationBarView2.setFoundationViewVisible(false);
                return;
            }
            topNavigationBarView2.setVisibility(0);
            topNavigationBarView2.setFoundationViewVisible(false);
        }
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        ITopNavigationBarViewModel iTopNavigationBarViewModelLJIIIIZZ;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<MomentStageChangeEvent> mutableLiveData2;
        LiveData<Boolean> topNavigationBarViewVisible;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        AppCompatActivity appCompatActivityActivity = activity();
        if (appCompatActivityActivity != null) {
            iTopNavigationBarViewModelLJIIIIZZ = LJIIIIZZ().LIZJ().LJIIIIZZ(appCompatActivityActivity);
        } else {
            iTopNavigationBarViewModelLJIIIIZZ = null;
        }
        this.f = iTopNavigationBarViewModelLJIIIIZZ;
        if (iTopNavigationBarViewModelLJIIIIZZ != null) {
            ((C1771650w5w) iTopNavigationBarViewModelLJIIIIZZ).d = Integer.valueOf(R.id.nq7);
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel = this.f;
        if (iTopNavigationBarViewModel != null) {
            iTopNavigationBarViewModel.setBtnPublishRatioViewId(Integer.valueOf(R.id.nq0));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel2 = this.f;
        if (iTopNavigationBarViewModel2 != null) {
            iTopNavigationBarViewModel2.setBtnFlashViewId(Integer.valueOf(R.id.nqs));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel3 = this.f;
        if (iTopNavigationBarViewModel3 != null) {
            iTopNavigationBarViewModel3.setBtnBeautyViewId(Integer.valueOf(R.id.nqp));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel4 = this.f;
        if (iTopNavigationBarViewModel4 != null) {
            iTopNavigationBarViewModel4.setBtnRightViewId(Integer.valueOf(R.id.nq2));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel5 = this.f;
        if (iTopNavigationBarViewModel5 != null) {
            iTopNavigationBarViewModel5.setBtnUpperLeftTriple(new Triple<>(Integer.valueOf(R.id.nqt), Integer.valueOf(R.drawable.__res_0x7f081d72), Integer.valueOf(R.drawable.__res_0x7f081e4a)));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel6 = this.f;
        if (iTopNavigationBarViewModel6 != null && (topNavigationBarViewVisible = iTopNavigationBarViewModel6.getTopNavigationBarViewVisible()) != null) {
            topNavigationBarViewVisible.observe(lifecycleOwner, new C0B7G(new ALambdaS913S0100000_29(this, 241)));
        }
        C1403030mVO c1403030mVOLIZIZ = LJIIIIZZ().LIZJ().LIZIZ();
        if (c1403030mVOLIZIZ != null && (mutableLiveData2 = c1403030mVOLIZIZ.a) != null) {
            mutableLiveData2.observe(lifecycleOwner(), new C0B7G(new ALambdaS913S0100000_29(this, 243)));
        }
        LJIILIIL().P30().observe(LIZLLL().lifecycleOwner(), new C0B7G(new ALambdaS913S0100000_29(this, 245)));
        LJIILIIL().ds().observe(lifecycleOwner(), new C0B7G(new ALambdaS913S0100000_29(this, 246)));
        LJIILIIL().d41().observe(lifecycleOwner(), new C0B7G(new ALambdaS913S0100000_29(this, 247)));
        C1403030mVO c1403030mVOLIZIZ2 = LJIIIIZZ().LIZJ().LIZIZ();
        if (c1403030mVOLIZIZ2 != null && (mutableLiveData = c1403030mVOLIZIZ2.b) != null) {
            mutableLiveData.observe(lifecycleOwner(), new C0B7G(new ALambdaS913S0100000_29(this, 242)));
        }
        LJJLI().mb0().observe(lifecycleOwner(), new C0B7G(new ALambdaS913S0100000_29(this, 244)));
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        TopNavigationBarView topNavigationBarView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TopNavigationBarView topNavigationBarView2 = (TopNavigationBarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4s9_res_0x7f0ac7af);
        this.e = topNavigationBarView2;
        if (topNavigationBarView2 != null) {
            topNavigationBarView2.setEnterFrom(LJIIJ().getEnterFrom());
        }
        TopNavigationBarView topNavigationBarView3 = this.e;
        if (topNavigationBarView3 != null) {
            topNavigationBarView3.setLeftClickListener(new ACListenerS43S0100000_6(this, 417));
        }
        if (C8389039k.LIZ() && (topNavigationBarView = this.e) != null) {
            topNavigationBarView.setOnClickFeedWidgetGuideListener(new ACListenerS66S0100000_29(this, 14));
        }
        TopNavigationBarView topNavigationBarView4 = this.e;
        if (topNavigationBarView4 != null) {
            topNavigationBarView4.setRightClickListener(new ACListenerS66S0100000_29(this, 13));
        }
    }
}
