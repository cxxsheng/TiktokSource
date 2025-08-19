package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854450XXc extends C0XXH {
    public boolean f;

    @Override // X.AbstractC854350XWs
    public final void LIZIZ() {
    }

    @Override // X.AbstractC854350XWs
    public final boolean LIZ() {
        return C1683230tnK.LIZIZ.LJIJJ();
    }

    @Override // X.AbstractC854350XWs
    public final void LJ() {
        String strCurrentShowTab;
        String str;
        C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
        if (c1683230tnK.LIZ()) {
            C854460XXd.LIZIZ.LIZLLL(this.e, true, "");
        } else {
            C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
        eventMapBuilderNewBuilder.appendParam("enter_method", "homepage_control");
        if (c1683230tnK.LIZ()) {
            str = "open";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("show_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_mode_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PIPHomePageControllerBtnComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PIPHomePageControllerBtnComponent", "onOpen", "()V", "0");
    }

    @Override // X.AbstractC854350XWs, com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIJ() {
        String strCurrentShowTab;
        if (C1683230tnK.LIZIZ.LIZ()) {
            if (this.f) {
                this.f = false;
                if (BgPIPPlayOptConfig.LIZ()) {
                    showToast("已开启：退出抖音时开启后台小窗");
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentShowTab(true);
                    } else {
                        strCurrentShowTab = null;
                    }
                    LJIIIIZZ("switch_on_success", strCurrentShowTab);
                } else {
                    showToast("已开启：退出抖音时自动开启画中画");
                }
            }
            C854460XXd.LIZIZ.LIZLLL(this.e, true, "");
            return;
        }
        C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C854450XXc(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    public final void showToast(String str) {
        DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(str);
        DuxToastTopLocation duxToastTopLocation = new DuxToastTopLocation(0, C1BMF.LIZ);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this.a.LIZ.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        duxToastV2.LJFF(fragmentActivityRequireActivity, duxToastTextContent, null, duxToastTopLocation, 3000, true, true, false);
    }

    @Override // X.C0XXH
    public final void LJI(View view) {
        String strCurrentShowTab;
        IMFPageAbility iMFPageAbility;
        String strCurrentShowTab2;
        String enterMethod;
        Intrinsics.checkNotNullParameter(view, "view");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentShowTab3 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.HE(false)) {
            C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab2 = topTabAbility.currentShowTab(true);
            } else {
                strCurrentShowTab2 = null;
            }
            c1683230tnK.LJIILLIIL("homepage_control", strCurrentShowTab2, null);
            if (C1669160tQd.LIZIZ()) {
                if (c1683230tnK.LIZ()) {
                    if (BgPIPPlayOptConfig.LIZ()) {
                        showToast("已开启：退出抖音时开启后台小窗");
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 != null) {
                            strCurrentShowTab3 = topTabAbility2.currentShowTab(true);
                        }
                        LJIIIIZZ("switch_on_success", strCurrentShowTab3);
                    } else {
                        showToast("已开启：退出抖音时自动开启画中画");
                    }
                    C854460XXd.LIZIZ.LIZLLL(this.e, true, "");
                } else {
                    if (BgPIPPlayOptConfig.LIZ()) {
                        showToast("已关闭：退出抖音时开启后台小窗");
                        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                        if (topTabAbility3 != null) {
                            strCurrentShowTab3 = topTabAbility3.currentShowTab(true);
                        }
                        LJIIIIZZ("switch_off", strCurrentShowTab3);
                    } else {
                        showToast("已关闭：退出抖音时自动开启画中画");
                    }
                    C854460XXd.LIZIZ.LIZLLL(this.e, false, "");
                }
            } else {
                this.f = true;
            }
            C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility != null) {
                mPFHomePageControllerAbility.ck1(this.a.LIZJ);
            }
            C0XXT mPFHomePageControllerAbility2 = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility2 == null || (enterMethod = mPFHomePageControllerAbility2.getEnterMethod()) == null) {
                enterMethod = "click";
            }
            C0XFU.LIZ(enterMethod, "small_window", "");
            return;
        }
        C0XXT mPFHomePageControllerAbility3 = EzHomePage.getMPFHomePageControllerAbility();
        if (mPFHomePageControllerAbility3 == null) {
            return;
        }
        mPFHomePageControllerAbility3.ie("empty");
    }

    public static void LJIIIIZZ(String toastStatus, String str) {
        Intrinsics.checkNotNullParameter(toastStatus, "toastStatus");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", "homepage_control");
        eventMapBuilder.appendParam("toast_status", toastStatus);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("small_window_status_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PIPHomePageControllerBtnComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.component.PIPHomePageControllerBtnComponent", "mobPiPToastStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
