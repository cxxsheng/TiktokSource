package com.bytedance.alligator.tools.now.camera.shoot.topright;

import X.C1770140w3V;
import X.C1771650w5w;
import X.C394900FTp;
import X.C505970Jm4;
import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.alligator.tools.now.camera.shoot.BaseFeatureComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraStageViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NewMomentTopRightComponent extends BaseFeatureComponent {
    public final LifecycleOwner LIZJ;
    public final IMomentCameraStageViewModel LIZLLL;
    public final ITopNavigationBarViewModel LJ;
    public final NowShootViewModel LJFF;
    public ImageView LJI;
    public boolean LJII;

    public final void LIZJ() {
        LiveData<TabIndexChangeEvent> tabIndexChanged;
        NowCameraStageViewModel nowCameraStageViewModel;
        MutableLiveData<MomentPageStage> mutableLiveData;
        if (this.LJI == null || this.LJII) {
            return;
        }
        this.LJII = true;
        IMomentCameraStageViewModel iMomentCameraStageViewModel = this.LIZLLL;
        if ((iMomentCameraStageViewModel instanceof NowCameraStageViewModel) && (nowCameraStageViewModel = (NowCameraStageViewModel) iMomentCameraStageViewModel) != null && (mutableLiveData = nowCameraStageViewModel.h) != null) {
            mutableLiveData.observe(this.LIZJ, new C505970Jm4(new ALambdaS919S0100000_35(this, 79)));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel = this.LJ;
        if (iTopNavigationBarViewModel != null) {
            iTopNavigationBarViewModel.setOnCameraTopRightBtnClick(new ALambdaS919S0100000_35(this, 80));
        }
        IMomentCameraStageViewModel iMomentCameraStageViewModel2 = this.LIZLLL;
        if (iMomentCameraStageViewModel2 != null && (tabIndexChanged = iMomentCameraStageViewModel2.getTabIndexChanged()) != null) {
            tabIndexChanged.observe(this.LIZJ, new C505970Jm4(new ALambdaS919S0100000_35(this, 81)));
        }
    }

    public final void LIZIZ(NowCameraRatio currRatio) {
        MomentTabState curTab;
        int i;
        int i2;
        LiveData<TabIndexChangeEvent> tabIndexChanged;
        TabIndexChangeEvent value;
        Intrinsics.checkNotNullParameter(currRatio, "currRatio");
        IMomentCameraStageViewModel iMomentCameraStageViewModel = this.LIZLLL;
        if (iMomentCameraStageViewModel != null && (tabIndexChanged = iMomentCameraStageViewModel.getTabIndexChanged()) != null && (value = tabIndexChanged.getValue()) != null) {
            curTab = value.getCurTab();
        } else {
            curTab = null;
        }
        if (curTab != MomentTabState.NEW_MOMENT) {
            return;
        }
        int i3 = C1770140w3V.LIZ[currRatio.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                ImageView imageView = this.LJI;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f081de7);
                }
                ITopNavigationBarViewModel iTopNavigationBarViewModel = this.LJ;
                if (iTopNavigationBarViewModel != null) {
                    iTopNavigationBarViewModel.setTopRightIcon(Integer.valueOf(R.drawable.__res_0x7f081de7));
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ImageView imageView2 = this.LJI;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f081de8);
            }
            ITopNavigationBarViewModel iTopNavigationBarViewModel2 = this.LJ;
            if (iTopNavigationBarViewModel2 != null) {
                iTopNavigationBarViewModel2.setTopRightIcon(Integer.valueOf(R.drawable.__res_0x7f081de8));
            }
        }
        ImageView imageView3 = this.LJI;
        if (imageView3 != null) {
            Context context = this.LIZ;
            if (currRatio == NowCameraRatio.One2One) {
                i2 = R.string.__res_0x7f112354;
            } else {
                i2 = R.string.__res_0x7f112356;
            }
            imageView3.setContentDescription(context.getString(i2));
        }
        ImageView imageView4 = this.LJI;
        if (imageView4 != null) {
            imageView4.setImportantForAccessibility(1);
        }
        if (LIZ()) {
            ImageView imageView5 = this.LJI;
            if (imageView5 != null) {
                Context context2 = this.LIZ;
                if (currRatio == NowCameraRatio.One2One) {
                    i = R.string.__res_0x7f11237f;
                } else {
                    i = R.string.__res_0x7f11237c;
                }
                String string = context2.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C394900FTp.LIZ(imageView5, string);
            }
            ThreadExtensionKt.LIZLLL(100L, new ALambdaS866S0100000_35(this, 66));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMomentTopRightComponent(Context context, NowCameraShootView lifecycleOwner, NowCameraStageViewModel nowCameraStageViewModel, C1771650w5w c1771650w5w, NowShootViewModel shootViewModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = nowCameraStageViewModel;
        this.LJ = c1771650w5w;
        this.LJFF = shootViewModel;
    }
}
