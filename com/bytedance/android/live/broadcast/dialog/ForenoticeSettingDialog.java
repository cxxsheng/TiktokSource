package com.bytedance.android.live.broadcast.dialog;

import X.C1413090mlc;
import X.C1422750n1C;
import X.C2359291HGy;
import X.InterfaceC1448630ngw;
import X.InterfaceC1448670nh0;
import X.InterfaceC1448680nh1;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.presenter.ForenoticeSettingPresenter;
import com.bytedance.android.live.broadcast.widget.ForenoticeEntrySwitchWidget;
import com.bytedance.android.live.broadcast.widget.ForenoticeTimeSelectWidget;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ForenoticeSettingDialog extends LiveDialogFragment implements InterfaceC1448680nh1 {
    public static final C1413090mlc Companion = new C1413090mlc();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC1448630ngw mCallback;
    public String mEnterFrom;
    public final Lazy mEntrySwitchWidget$delegate;
    public int mPanelTheme;
    public final Lazy mPresenter$delegate;
    public ScheduledSettingInfo mScheduledInfo;
    public final Lazy mThemeStrategy$delegate;
    public final Lazy mTimeSelectWidget$delegate;

    @JvmStatic
    public static final void open(Context context, int i, ScheduledSettingInfo scheduledSettingInfo, String str, InterfaceC1448630ngw interfaceC1448630ngw) {
        Companion.getClass();
        C1413090mlc.LIZ(context, i, scheduledSettingInfo, str, interfaceC1448630ngw);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final ForenoticeEntrySwitchWidget getMEntrySwitchWidget() {
        return (ForenoticeEntrySwitchWidget) this.mEntrySwitchWidget$delegate.getValue();
    }

    private final InterfaceC1448670nh0 getMThemeStrategy() {
        return (InterfaceC1448670nh0) this.mThemeStrategy$delegate.getValue();
    }

    private final ForenoticeTimeSelectWidget getMTimeSelectWidget() {
        return (ForenoticeTimeSelectWidget) this.mTimeSelectWidget$delegate.getValue();
    }

    public final ForenoticeSettingPresenter getMPresenter() {
        return (ForenoticeSettingPresenter) this.mPresenter$delegate.getValue();
    }

    @Override // X.InterfaceC1448680nh1
    public void hideLoading() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.loading);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getMPresenter().detachView();
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC1448680nh1
    public void onSuccess() {
        C1422750n1C.LIZ(R.string.__res_0x7f119748, getContext());
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC1448680nh1
    public void showLoading() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.loading);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
        }
    }

    private final void logSettingShow() {
        HashMap map = new HashMap();
        String str = this.mEnterFrom;
        if (str != null) {
            map.put("enter_from", str);
        }
        C2359291HGy.LIZLLL().sendLog("live_announce_setting_show", map, new Object[0]);
    }

    public ForenoticeSettingDialog() {
        setNoTitleAndCancelOutside(true);
        this.mPresenter$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(129));
        this.mTimeSelectWidget$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 124));
        this.mEntrySwitchWidget$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 122));
        this.mThemeStrategy$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 123));
    }

    private final void initViews() {
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.load(R.id._0jt_res_0x7f0aacf1, getMTimeSelectWidget());
        widgetManagerOf.load(R.id.ht5, getMEntrySwitchWidget());
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.emv);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackgroundResource(getMThemeStrategy().LJFF());
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.cancel_btn);
        if (textView != null) {
            textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(getMThemeStrategy().LIZ()));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.v0__res_0x7f0a901a);
        if (textView2 != null) {
            textView2.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(getMThemeStrategy().LJIIJ()));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.wsi);
        if (textView3 != null) {
            getMThemeStrategy().LIZJ();
            textView3.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(R.color.__res_0x7f061f42));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.vw6);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setBackgroundColor(UtilityKotlinExtentionsKt.LJIILIIL(getMThemeStrategy().LJII()));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.zop);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setBackgroundColor(UtilityKotlinExtentionsKt.LJIILIIL(getMThemeStrategy().LJII()));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.gcj);
        if (view_$_findCachedViewById4 != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id._5ep_res_0x7f0acbb7);
        if (view_$_findCachedViewById5 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById5);
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.cancel_btn);
        if (view_$_findCachedViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById6, new ACListenerS40S0100000_2(this, 193));
        }
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.wsi);
        if (view_$_findCachedViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById7, new ACListenerS40S0100000_2(this, 194));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
    }

    @Override // X.InterfaceC1448680nh1
    public void onFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ExceptionUtils.handleException(getContext(), throwable);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._5ep_res_0x7f0acbb7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.clearAnimation();
        }
        if (getMPresenter().o == null) {
            InterfaceC1448630ngw interfaceC1448630ngw = this.mCallback;
            if (interfaceC1448630ngw != null) {
                interfaceC1448630ngw.onCancel();
            }
            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).configForeNoticeResult(false);
            return;
        }
        if (getMPresenter().d) {
            InterfaceC1448630ngw interfaceC1448630ngw2 = this.mCallback;
            if (interfaceC1448630ngw2 != null) {
                ScheduledSettingInfo scheduledSettingInfo = getMPresenter().o;
                Intrinsics.checkNotNull(scheduledSettingInfo);
                interfaceC1448630ngw2.LIZIZ(scheduledSettingInfo);
            }
            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).configForeNoticeResult(true);
            return;
        }
        InterfaceC1448630ngw interfaceC1448630ngw3 = this.mCallback;
        if (interfaceC1448630ngw3 != null) {
            interfaceC1448630ngw3.onCancel();
        }
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).configForeNoticeResult(false);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getMPresenter().attachView(this);
        ForenoticeSettingPresenter mPresenter = getMPresenter();
        ScheduledSettingInfo scheduledSettingInfo = this.mScheduledInfo;
        mPresenter.LJJJJL();
        mPresenter.o = scheduledSettingInfo;
        Boolean boolLIZ = LivePluginProperties.SHOW_LIVE_FORNOTICE_DECORATION.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        mPresenter.f5610m = boolLIZ.booleanValue();
        if (scheduledSettingInfo != null) {
            mPresenter.h = scheduledSettingInfo.getAnchorScheduledTime();
            mPresenter.i = scheduledSettingInfo.getAnchorScheduledDays();
            mPresenter.j = scheduledSettingInfo.getScheduledTimeWords();
            mPresenter.k = scheduledSettingInfo.getMasterSwitch();
            mPresenter.l = scheduledSettingInfo.getProfileSwitch();
            if (scheduledSettingInfo.getPushSwitch() == 1) {
                z = true;
            } else {
                z = false;
            }
            mPresenter.n = z;
        }
        if (TextUtils.isEmpty(mPresenter.j)) {
            mPresenter.l = true;
        }
        int i = mPresenter.i;
        if (i > 0) {
            String strValueOf = String.valueOf(i);
            int length = mPresenter.g.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                int i4 = i3 + 1;
                if (mPresenter.g.length - i3 > strValueOf.length()) {
                    mPresenter.g[i3] = 0;
                } else {
                    int length2 = strValueOf.length() + i3;
                    int[] iArr = mPresenter.g;
                    int length3 = length2 - iArr.length;
                    String strSubstring = strValueOf.substring(length3, length3 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    iArr[i3] = Integer.parseInt(strSubstring);
                }
                i2++;
                i3 = i4;
            }
        }
        initViews();
        logSettingShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d397c, viewGroup, false);
    }

    public final void setData(ScheduledSettingInfo scheduledSettingInfo, int i, String str, InterfaceC1448630ngw interfaceC1448630ngw) {
        this.mPanelTheme = i;
        this.mScheduledInfo = scheduledSettingInfo;
        this.mCallback = interfaceC1448630ngw;
        this.mEnterFrom = str;
        getMPresenter().c = str;
    }
}
