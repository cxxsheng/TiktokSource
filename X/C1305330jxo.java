package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverHelper;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305330jxo extends TeenBaseFragmentComponent implements InterfaceC1303640jv5 {
    public static final /* synthetic */ int f = 0;
    public TeenPopoverHelper b;
    public final Lazy c = LLFZ(C1303610jv2.class);
    public final Lazy d = LLFZ(C1304940jxB.class);
    public final Lazy e = LLFZ(TeenFeedStatusVM.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1303610jv2 c1303610jv2 = (C1303610jv2) this.c.getValue();
        if (c1303610jv2 != null) {
            c1303610jv2.Yk1(this);
        }
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onResume() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onResume();
        View view = getFragment().getView();
        String currentTab = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qdv);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        MainBottomTabView mainBottomTabView = (MainBottomTabView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (mainBottomTabView != null) {
            currentTab = mainBottomTabView.getCurrentTab();
        }
        if (!Intrinsics.areEqual(currentTab, "TEEN_TAB_PROFILE")) {
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 846), AFLambdaS326S0000000_28.get$arr$(605));
        }
    }

    @Override // X.InterfaceC1303640jv5
    public final void K3(String str, String str2) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value;
        ITeenProfileService iTeenProfileService;
        if (Intrinsics.areEqual(str, "TEEN_TAB_PROFILE") && !Intrinsics.areEqual(str2, "TEEN_TAB_PROFILE")) {
            C1304940jxB c1304940jxB = (C1304940jxB) this.d.getValue();
            if (c1304940jxB != null && (mutableLiveData2 = c1304940jxB.b) != null && (value = mutableLiveData2.getValue()) != null && value.intValue() == 0 && (iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class))) != null) {
                iTeenProfileService.LIZIZ(Boolean.TRUE);
            }
            TeenPopoverHelper teenPopoverHelper = TeenPopoverHelper.LJ;
            if (teenPopoverHelper != null && teenPopoverHelper.LIZIZ == 200) {
                C1304940jxB c1304940jxB2 = (C1304940jxB) this.d.getValue();
                if (c1304940jxB2 != null && (mutableLiveData = c1304940jxB2.a) != null) {
                    mutableLiveData.setValue(1);
                }
                if (teenPopoverHelper != null) {
                    TeenPopoverHelper.dismiss$default(teenPopoverHelper, false, 1, null);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "TEEN_TAB_PROFILE")) {
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 846), AFLambdaS326S0000000_28.get$arr$(605));
        }
    }
}
