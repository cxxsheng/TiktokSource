package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.ui.XTabContainerCustomViewPager;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewClickOptimizeExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2SwitchPreviewPreventDuration;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.component.MFPreviewObserveComponent;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206891BIu extends AbstractC2208801BQd {
    public final /* synthetic */ MFPreviewObserveComponent LIZIZ;

    public C2206891BIu() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2206891BIu(MFPreviewObserveComponent mFPreviewObserveComponent) {
        super("home_page_preview_mode");
        this.LIZIZ = mFPreviewObserveComponent;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZ(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        Boolean boolValueOf = null;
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
        if (c2PreviewViewModelLLIIII != null && c2PreviewViewModelLLIIII.fl1() && !C2PreviewSettingImpl.LJ().isOpen()) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII2 = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII2 != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII2.bl1());
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C2PreviewViewModel c2PreviewViewModelLLIIII3 = this.LIZIZ.LLIIII();
            if (c2PreviewViewModelLLIIII3 != null && (mutableLiveData2 = c2PreviewViewModelLLIIII3.n) != null) {
                mutableLiveData2.setValue(PreviewModeGesture.CLICK_HOME_TAB.INSTANCE);
            }
            return true;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII4 = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII4 != null && (mutableLiveData = c2PreviewViewModelLLIIII4.n) != null) {
            mutableLiveData.setValue(PreviewModeGesture.CLICK_HOME_TAB_ONLY_REFRESH_DOUBLE_CLICK.INSTANCE);
        }
        return true;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZIZ(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        Boolean boolValueOf = null;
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
        if (c2PreviewViewModelLLIIII != null && c2PreviewViewModelLLIIII.fl1() && !C2PreviewSettingImpl.LJ().isOpen()) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII2 = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII2 != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLLIIII2.bl1());
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C2PreviewViewModel c2PreviewViewModelLLIIII3 = this.LIZIZ.LLIIII();
            if (c2PreviewViewModelLLIIII3 != null && (mutableLiveData2 = c2PreviewViewModelLLIIII3.n) != null) {
                mutableLiveData2.setValue(PreviewModeGesture.CLICK_HOME_TAB.INSTANCE);
            }
            return true;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII4 = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII4 != null && (mutableLiveData = c2PreviewViewModelLLIIII4.n) != null) {
            mutableLiveData.setValue(PreviewModeGesture.CLICK_HOME_TAB_ONLY_REFRESH_LONG_PRESS.INSTANCE);
        }
        return true;
    }

    @Override // X.AbstractC2208801BQd
    public final boolean LIZJ(Context context) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        Boolean boolValueOf;
        MutableLiveData<PreviewModeGesture> mutableLiveData;
        MutableLiveData<PreviewModeGesture> mutableLiveData2;
        int iLIZLLL;
        MutableLiveData<PreviewModeGesture> mutableLiveData3;
        MutableLiveData<PreviewModeGesture> mutableLiveData4;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        Boolean boolValueOf3 = null;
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
        View viewFindViewById = this.LIZIZ.getActivity().findViewById(R.id._4t4_res_0x7f0ac7d3);
        if (!(viewFindViewById instanceof XTabContainerCustomViewPager) || viewFindViewById == null) {
            return false;
        }
        ICleanModeService iCleanModeService = (ICleanModeService) this.LIZIZ.A.getValue();
        if (iCleanModeService != null) {
            boolValueOf = Boolean.valueOf(iCleanModeService.isCleanModeOn(this.LIZIZ.getFragment(), "homepage_hot"));
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C2PreviewViewModel c2PreviewViewModelLLIIII = this.LIZIZ.LLIIII();
            if (c2PreviewViewModelLLIIII != null) {
                boolValueOf2 = Boolean.valueOf(c2PreviewViewModelLLIIII.fl1());
            } else {
                boolValueOf2 = null;
            }
            if (C098S.LIZIZ(boolValueOf2)) {
                return false;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - C2PreviewViewModel.w < 650) {
            return false;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII2 = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII2 != null && c2PreviewViewModelLLIIII2.fl1() && !C2PreviewSettingImpl.LJ().isOpen()) {
            return false;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(this.LIZIZ.getActivity())) {
            iPadMultiScreenDelegate.LIZJ(this.LIZIZ.getActivity(), true, null, null);
            return true;
        }
        if (C2SwitchPreviewClickOptimizeExp.LIZ()) {
            if (!C2SwitchPreviewClickOptimizeExp.LIZIZ()) {
                if (this.LIZIZ.L < jCurrentTimeMillis - ((Number) C2SwitchPreviewPreventDuration.LIZ.getValue()).doubleValue()) {
                    MFPreviewObserveComponent mFPreviewObserveComponent = this.LIZIZ;
                    if (mFPreviewObserveComponent.K) {
                        QmiHandler.removeCallbacks2(mFPreviewObserveComponent.F, mFPreviewObserveComponent.M);
                        C2PreviewViewModel c2PreviewViewModelLLIIII3 = this.LIZIZ.LLIIII();
                        if (c2PreviewViewModelLLIIII3 != null) {
                            boolValueOf3 = Boolean.valueOf(c2PreviewViewModelLLIIII3.bl1());
                        }
                        if (C098S.LIZIZ(boolValueOf3)) {
                            C2PreviewViewModel c2PreviewViewModelLLIIII4 = this.LIZIZ.LLIIII();
                            if (c2PreviewViewModelLLIIII4 != null && (mutableLiveData4 = c2PreviewViewModelLLIIII4.n) != null) {
                                mutableLiveData4.setValue(PreviewModeGesture.CLICK_HOME_TAB.INSTANCE);
                            }
                            this.LIZIZ.L = jCurrentTimeMillis;
                        } else {
                            C2PreviewViewModel c2PreviewViewModelLLIIII5 = this.LIZIZ.LLIIII();
                            if (c2PreviewViewModelLLIIII5 != null && (mutableLiveData3 = c2PreviewViewModelLLIIII5.n) != null) {
                                mutableLiveData3.setValue(PreviewModeGesture.CLICK_HOME_TAB_ONLY_REFRESH_DOUBLE_CLICK.INSTANCE);
                            }
                            this.LIZIZ.L = jCurrentTimeMillis;
                        }
                        this.LIZIZ.K = false;
                    } else {
                        TransmitHandler transmitHandler = mFPreviewObserveComponent.F;
                        C1BJ4 c1bj4 = mFPreviewObserveComponent.M;
                        if (C2SwitchPreviewClickOptimizeExp.LIZ()) {
                            iLIZLLL = ((C959000axD) C2SwitchPreviewClickOptimizeExp.LIZIZ.getValue()).LIZLLL();
                        } else {
                            iLIZLLL = 300;
                        }
                        transmitHandler.postDelayed(c1bj4, iLIZLLL);
                        this.LIZIZ.K = true;
                        return true;
                    }
                }
            } else {
                C2PreviewViewModel c2PreviewViewModelLLIIII6 = this.LIZIZ.LLIIII();
                if (c2PreviewViewModelLLIIII6 != null && (mutableLiveData2 = c2PreviewViewModelLLIIII6.n) != null) {
                    mutableLiveData2.setValue(PreviewModeGesture.CLICK_HOME_TAB.INSTANCE);
                    return true;
                }
            }
            return true;
        }
        C2PreviewViewModel c2PreviewViewModelLLIIII7 = this.LIZIZ.LLIIII();
        if (c2PreviewViewModelLLIIII7 != null && (mutableLiveData = c2PreviewViewModelLLIIII7.n) != null) {
            mutableLiveData.setValue(PreviewModeGesture.CLICK_HOME_TAB.INSTANCE);
        }
        return true;
    }
}
