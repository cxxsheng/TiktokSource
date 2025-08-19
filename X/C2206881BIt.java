package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2DirectSwitch2HotExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.1BIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206881BIt extends AbstractC2208801BQd {
    public final /* synthetic */ MFPreviewObserveComponent LIZIZ;

    public C2206881BIt() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2206881BIt(MFPreviewObserveComponent mFPreviewObserveComponent) {
        super("home_page_operate_setting");
        this.LIZIZ = mFPreviewObserveComponent;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZ(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        Aweme currentItem = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab2 = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab2 = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot_container")) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII != null && c2PreviewViewModelLLIIII.bl1()) {
            return false;
        }
        String setting = C2PreviewSettingImpl.LJ().getSetting();
        int iHashCode = setting.hashCode();
        if (iHashCode != -1362875462) {
            if (iHashCode != 561087556) {
                if (iHashCode == 1085444827 && setting.equals("refresh")) {
                    return true;
                }
            } else if (setting.equals("direct_switch_c2")) {
                C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
                FragmentActivity activity = this.LIZIZ.getActivity();
                c2MoveAnimHelper.getClass();
                InterfaceC1665400tKZ interfaceC1665400tKZLJIILIIL = C2MoveAnimHelper.LJIILIIL(activity);
                if (interfaceC1665400tKZLJIILIIL != null) {
                    currentItem = interfaceC1665400tKZLJIILIIL.getCurrentItem();
                }
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 == null || (strCurrentShowTab3 = topTabAbility2.currentShowTab(true)) == null) {
                    strCurrentShowTab3 = "";
                }
                C2MoveAnimHelper.LJIL(currentItem, "double_click_icon", strCurrentShowTab3, true);
                return true;
            }
            return false;
        }
        setting.equals("preview_mode");
        return false;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZIZ(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        boolean zJg0;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C098S.LIZ(Boolean.valueOf(C2HomePageLongPressExp.LIZIZ()))) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentShowTab3 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab2 = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab2 = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot_container")) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII != null && c2PreviewViewModelLLIIII.bl1()) {
            return false;
        }
        XTabContainerCustomViewPager xTabContainerCustomViewPagerLLILII = this.LIZIZ.LLILII();
        if (xTabContainerCustomViewPagerLLILII != null) {
            xTabContainerCustomViewPagerLLILII.performHapticFeedback(0, 1);
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            zJg0 = bottomTabAbility2.jg0();
        } else {
            zJg0 = true;
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            C855740Xar c855740Xar = C855740Xar.LIZ;
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                strCurrentShowTab3 = topTabAbility2.currentShowTab(true);
            }
            boolean zAreEqual = Intrinsics.areEqual(strCurrentShowTab3, "homepage_square");
            c855740Xar.getClass();
            C855740Xar.LIZLLL(activity, "press_bottom_homepage_tab", zJg0, zAreEqual);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, java.lang.Object] */
    @Override // X.AbstractC2208801BQd
    public final boolean LIZJ(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        String strCurrentShowTab3;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String strCurrentShowTab4 = null;
        Aweme currentItem = null;
        String strCurrentShowTab5 = null;
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab2 = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab2 = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot_container")) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII != null && c2PreviewViewModelLLIIII.bl1()) {
            return false;
        }
        String setting = C2PreviewSettingImpl.LJ().getSetting();
        int iHashCode = setting.hashCode();
        if (iHashCode != -1362875462) {
            if (iHashCode != 561087556) {
                if (iHashCode != 1085444827 || !setting.equals("refresh")) {
                    return false;
                }
                C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
                FragmentActivity activity = this.LIZIZ.getActivity();
                c2MoveAnimHelper.getClass();
                InterfaceC1665400tKZ interfaceC1665400tKZLJIILIIL = C2MoveAnimHelper.LJIILIIL(activity);
                if (interfaceC1665400tKZLJIILIIL != null) {
                    currentItem = interfaceC1665400tKZLJIILIIL.getCurrentItem();
                }
                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                if (topTabAbility2 == null || (strCurrentShowTab3 = topTabAbility2.currentShowTab(true)) == null) {
                    strCurrentShowTab3 = "";
                }
                C2MoveAnimHelper.LJIL(currentItem, "click_button_icon", strCurrentShowTab3, true);
            } else {
                if (!setting.equals("direct_switch_c2")) {
                    return false;
                }
                C2206941BIz c2206941BIz = C1BJI.LIZ;
                c2206941BIz.LIZIZ = Long.valueOf(System.currentTimeMillis());
                ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                if (topTabAbility3 != null) {
                    strCurrentShowTab5 = topTabAbility3.currentShowTab(true);
                }
                if (Intrinsics.areEqual(strCurrentShowTab5, "homepage_hot")) {
                    c2206941BIz.LJIIIZ = true;
                }
                C1BJV c1bjv = C1BJV.LIZ;
                String method = EnterMethod.CLICK_BOTTOM_HOMEPAGE_TAB.getMethod();
                InterfaceC1665400tKZ interfaceC1665400tKZ = (InterfaceC1665400tKZ) this.LIZIZ.v.getValue();
                C2AcViewModel c2AcViewModel = (C2AcViewModel) this.LIZIZ.u.getValue();
                C1BJE c1bje = this.LIZIZ.w;
                KProperty<Object> property = MFPreviewObserveComponent.T[0];
                c1bje.getClass();
                Intrinsics.checkNotNullParameter(property, "property");
                Function0<? extends T> function0 = c1bje.LIZ;
                Intrinsics.checkNotNull(function0);
                ?? Invoke = function0.invoke();
                c1bje.LIZIZ = Invoke;
                c1bjv.LIZJ(method, interfaceC1665400tKZ, c2AcViewModel, (C1BJW) Invoke, (C2OtherEntranceViewModel) this.LIZIZ.x.getValue(), this.LIZIZ.LLILII(), context, this.LIZIZ.getActivity());
            }
        } else {
            if (!setting.equals("preview_mode") || !((Boolean) C2DirectSwitch2HotExp.LIZ.getValue()).booleanValue()) {
                return false;
            }
            ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
            if (topTabAbility4 != null) {
                strCurrentShowTab4 = topTabAbility4.currentShowTab(true);
            }
            if (!Intrinsics.areEqual(strCurrentShowTab4, "homepage_square")) {
                return false;
            }
            C1BJV c1bjv2 = C1BJV.LIZ;
            String method2 = EnterMethod.CLICK_BOTTOM_HOMEPAGE_TAB.getMethod();
            InterfaceC1665400tKZ interfaceC1665400tKZ2 = (InterfaceC1665400tKZ) this.LIZIZ.v.getValue();
            C2AcViewModel c2AcViewModel2 = (C2AcViewModel) this.LIZIZ.u.getValue();
            C1BJE c1bje2 = this.LIZIZ.w;
            KProperty<Object> property2 = MFPreviewObserveComponent.T[0];
            c1bje2.getClass();
            Intrinsics.checkNotNullParameter(property2, "property");
            Function0<? extends T> function02 = c1bje2.LIZ;
            Intrinsics.checkNotNull(function02);
            ?? Invoke2 = function02.invoke();
            c1bje2.LIZIZ = Invoke2;
            c1bjv2.LIZJ(method2, interfaceC1665400tKZ2, c2AcViewModel2, (C1BJW) Invoke2, (C2OtherEntranceViewModel) this.LIZIZ.x.getValue(), this.LIZIZ.LLILII(), context, this.LIZIZ.getActivity());
        }
        return true;
    }
}
