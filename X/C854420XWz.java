package X;

import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854420XWz extends C1FJ0 {
    public final C0XX0 LIZLLL;
    public final ImageView LJ;
    public final SmartImageView LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C854420XWz(View root, MPFHomePageControllerComponent mPFHomePageControllerComponent) {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        super(1, root);
        Intrinsics.checkNotNullParameter(root, "root");
        HomePageControllerSetting.LIZ.getClass();
        this.LIZLLL = HomePageControllerSetting.LIZ().LIZJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kpr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kps);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(mPFHomePageControllerComponent.getActivity(), new C03F5(new ALambdaS904S0100000_20(this, 229)));
        }
    }
}
