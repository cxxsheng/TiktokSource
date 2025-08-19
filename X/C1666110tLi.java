package X;

import Y.ACListenerS53S0100000_16;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.Question31SlidesFix;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.QuestionnaireStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666110tLi extends AbstractC1666290tM0 {
    public final QuestionnaireStruct LJIJ;
    public CommonHorizonView LJIJI;
    public HandyViewPager LJIJJ;
    public int LJIJJLI;
    public final CommonHorizonParams LJIL;

    @Override // X.AbstractC1666290tM0
    public final void LJI() {
        ICommonHorizonView iCommonHorizonView;
        if (this.LJIJJ == null && (iCommonHorizonView = C1656590t6M.LIZ) != null) {
            iCommonHorizonView.stopLoop();
        }
        super.LJI();
    }

    @Override // X.AbstractC1666290tM0
    public final void LJFF() {
        HandyViewPager handyViewPager;
        if (this.LIZ.LIZIZ()) {
            if (this.LJIJJ == null) {
                ICommonHorizonView iCommonHorizonView = C1656590t6M.LIZ;
                if (iCommonHorizonView != null) {
                    iCommonHorizonView.startLoop(false);
                }
                ICommonHorizonView iCommonHorizonView2 = C1656590t6M.LIZ;
                if (iCommonHorizonView2 != null) {
                    handyViewPager = iCommonHorizonView2.getHandyViewPager();
                } else {
                    handyViewPager = null;
                }
                this.LJIJJ = handyViewPager;
            }
            CommonHorizonView commonHorizonView = this.LJIJI;
            if (commonHorizonView != null) {
                int currentPosition = commonHorizonView.getCurrentPosition();
                HandyViewPager handyViewPager2 = this.LJIJJ;
                if (handyViewPager2 != null) {
                    handyViewPager2.LJJIIJZLJL(currentPosition, false);
                }
            }
        }
        CommonHorizonParams commonHorizonParams = this.LJIL;
        commonHorizonParams.LJJIIJ = this.LJ;
        commonHorizonParams.LJJIIJZLJL = this.LIZLLL;
    }

    @Override // X.AbstractC1666290tM0
    public final void LJII() {
        View pinchOriginView;
        View pinchOriginView2;
        int height;
        int width;
        CommonHorizonView commonHorizonView = this.LJIJI;
        if (commonHorizonView != null && (pinchOriginView = commonHorizonView.getPinchOriginView()) != null) {
            ICommonHorizonView iCommonHorizonView = C1656590t6M.LIZ;
            if (iCommonHorizonView != null) {
                pinchOriginView2 = iCommonHorizonView.getPinchOriginView();
            } else {
                pinchOriginView2 = null;
            }
            if (pinchOriginView2 != null) {
                height = pinchOriginView2.getHeight();
            } else {
                height = 0;
            }
            this.LJI = height;
            if (pinchOriginView2 != null) {
                width = pinchOriginView2.getWidth();
            } else {
                width = 0;
            }
            this.LJFF = width;
            List<ImageUrlStruct> list = this.LIZIZ.getAweme().images;
            if (list != null && list.get(0) != null) {
                PhotosService photosService = PhotosService.LIZIZ;
                int i = this.LJ;
                int i2 = this.LIZLLL;
                photosService.LJJLJLI(this.LIZ.LJIIJJI.getRadius(), i, i2, i, i2, 0, pinchOriginView, HorizonScaleType.CENTER_CROP);
            }
        }
    }

    @Override // X.AbstractC1666290tM0
    public final void LIZJ(C1666310tM2 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.0tLk
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C1666110tLi c1666110tLi = this.a;
                float f2 = c1666110tLi.LJII;
                float f3 = f2 - c1666110tLi.LJIILLIIL;
                float f4 = c1666110tLi.LJIIIIZZ - c1666110tLi.LJIIZILJ;
                Intrinsics.checkNotNull(C931360aEd.LJFF(Boolean.valueOf(c1666110tLi.LIZ.LIZIZ())));
                float fIntValue = f2 - (f3 * r0.intValue());
                C1666110tLi c1666110tLi2 = this.a;
                float f5 = c1666110tLi2.LJIIIIZZ;
                Intrinsics.checkNotNull(C931360aEd.LJFF(Boolean.valueOf(c1666110tLi2.LIZ.LIZIZ())));
                float fIntValue2 = f5 - (f4 * r0.intValue());
                CommonHorizonView commonHorizonView = this.a.LJIJI;
                View pinchOriginView = null;
                if (commonHorizonView != null && commonHorizonView.getPinchOriginView() != null) {
                    PhotosService photosService = PhotosService.LIZIZ;
                    CommonHorizonView commonHorizonView2 = this.a.LJIJI;
                    if (commonHorizonView2 != null) {
                        pinchOriginView = commonHorizonView2.getPinchOriginView();
                    }
                    Intrinsics.checkNotNull(pinchOriginView, "null cannot be cast to non-null type android.view.View");
                    int i3 = (int) fIntValue2;
                    int i4 = (int) fIntValue;
                    photosService.LJJLJLI(this.a.LIZ.LJIIJJI.getRadius(), i3, i4, i3, i4, 0, pinchOriginView, HorizonScaleType.CENTER_CROP);
                }
            }
        };
        this.LJIJI = new CommonHorizonView(this.LIZ.LJIIJJI, this.LJIL);
        if (!((Boolean) Question31SlidesFix.LIZ.getValue()).booleanValue()) {
            this.LIZIZ.getAweme().setIsInteractQuestionnaire(1);
        }
        CommonHorizonView commonHorizonView = this.LJIJI;
        if (commonHorizonView != null) {
            commonHorizonView.bind(new CommonHorizonModel(this.LIZIZ.getAweme(), null, 6));
        }
        CommonHorizonView commonHorizonView2 = this.LJIJI;
        if (commonHorizonView2 != null) {
            commonHorizonView2.addOnPageChangeListener(onPageChangeListener);
        }
        CommonHorizonView commonHorizonView3 = this.LJIJI;
        if (commonHorizonView3 != null) {
            commonHorizonView3.startLoop(false);
        }
        CommonHorizonView commonHorizonView4 = this.LJIJI;
        if (commonHorizonView4 != null) {
            commonHorizonView4.D.LJIIJJI = new ACListenerS53S0100000_16(this, 64);
        }
    }

    @Override // X.InterfaceC1398780mOX
    public final void LIZ(float f, float f2, float f3) {
        int i = (int) (this.LJII - (f * f3));
        int i2 = this.LJFF;
        if (i >= i2) {
            i = i2;
        }
        this.LIZLLL = i;
        int i3 = (int) (this.LJIIIIZZ - (f2 * f3));
        int i4 = this.LJI;
        if (i3 >= i4) {
            i3 = i4;
        }
        this.LJ = i3;
    }

    @Override // X.InterfaceC1398780mOX
    public final void LIZIZ(Integer num, Integer num2, Float f) {
        List<ImageUrlStruct> list;
        Integer numValueOf;
        if (this.LIZIZ.getAweme() != null && num != null) {
            num.intValue();
            if (this.LIZIZ.getAweme().getAwemeType() == 68 && (list = this.LIZIZ.getAweme().images) != null && (numValueOf = Integer.valueOf(list.size())) != null && numValueOf.intValue() != 0) {
                int iIntValue = ((num.intValue() + 1) * 100) / numValueOf.intValue();
                Map<String, Boolean> map = C1667130tNM.LJJIIJ;
                String aid = this.LIZIZ.getAweme().getAid();
                if (aid == null) {
                    aid = "";
                }
                if (Intrinsics.areEqual(((LinkedHashMap) map).get(aid), Boolean.TRUE)) {
                    C1667130tNM c1667130tNM = this.LIZ;
                    c1667130tNM.LJII(c1667130tNM.LJIILLIIL | 8);
                    return;
                }
                QuestionnaireStruct questionnaireStruct = this.LJIJ;
                if (iIntValue >= questionnaireStruct.popUpMinProgress && iIntValue <= questionnaireStruct.popUpMaxProgress) {
                    C1667130tNM c1667130tNM2 = this.LIZ;
                    c1667130tNM2.LJII(c1667130tNM2.LJIILLIIL | 8);
                } else {
                    C1667130tNM c1667130tNM3 = this.LIZ;
                    c1667130tNM3.LJII(c1667130tNM3.LJIILLIIL & (-9));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1666110tLi(FrameLayout root, VideoItemParams videoItemParams, C1667130tNM panel, QuestionnaireStruct questionInfo) {
        super(panel, videoItemParams, root);
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(questionInfo, "questionInfo");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LJIJ = questionInfo;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.scaleType(HorizonScaleType.CENTER_CROP);
        builder.autoPlay(true);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        commonHorizonParams.setEventType("homepage_hot");
        commonHorizonParams.setLifecycleOwner(videoItemParams.feedItemFragment);
        commonHorizonParams.setFragment(videoItemParams.fragment);
        commonHorizonParams.LJIJI = videoItemParams.feedItemFragment;
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(126));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        this.LJIL = commonHorizonParams;
    }
}
