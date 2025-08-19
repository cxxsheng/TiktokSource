package com.bytedance.android.live.broadcast.dialog;

import X.C1448620ngv;
import X.C1448640ngx;
import X.InterfaceC1443390nYU;
import X.InterfaceC1448630ngw;
import X.InterfaceC1448670nh0;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS167S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.viewmodel.ForenoticeEntryViewModel;
import com.bytedance.android.live.broadcast.widget.ForenoticeEntryWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ForenoticeEntryDialog extends LiveDialogFragment {
    public static final C1448640ngx Companion = new Object() { // from class: X.0ngx
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC1448630ngw mCallback;
    public final C1448620ngv mConfigChangeListener;
    public boolean mDataChanged;
    public String mEnterFrom;
    public final Lazy mForenoticeEntryWidget$delegate;
    public ScheduledSettingInfo mInitData;
    public boolean mIsHostEntry;
    public int mPanelTheme;
    public final Lazy mThemeStrategy$delegate;
    public final Lazy mViewModel$delegate;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final ForenoticeEntryWidget getMForenoticeEntryWidget() {
        return (ForenoticeEntryWidget) this.mForenoticeEntryWidget$delegate.getValue();
    }

    private final InterfaceC1448670nh0 getMThemeStrategy() {
        return (InterfaceC1448670nh0) this.mThemeStrategy$delegate.getValue();
    }

    public final ForenoticeEntryViewModel getMViewModel() {
        return (ForenoticeEntryViewModel) this.mViewModel$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mInitData = null;
        this.mDataChanged = false;
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ngv] */
    public ForenoticeEntryDialog() {
        setNoTitleAndCancelOutside(true);
        this.mThemeStrategy$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 120));
        this.mForenoticeEntryWidget$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 119));
        this.mViewModel$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, BuildConfig.VERSION_CODE));
        this.mConfigChangeListener = new InterfaceC1443390nYU() { // from class: X.0ngv
            @Override // X.InterfaceC1443390nYU
            public final void LIZ(ScheduledSettingInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                InterfaceC1448630ngw interfaceC1448630ngw = this.LIZ.mCallback;
                if (interfaceC1448630ngw != null) {
                    interfaceC1448630ngw.LIZ(info);
                }
            }
        };
    }

    private final void initViews() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ht1);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackgroundResource(getMThemeStrategy().LJFF());
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.eny);
        if (textView != null) {
            textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(getMThemeStrategy().LIZ()));
        }
        if (this.mIsHostEntry) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.eny);
            if (view_$_findCachedViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById2);
            }
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.f4l));
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.f1__res_0x7f0a2b21);
            if (view_$_findCachedViewById3 != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById3);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.c_x_res_0x7f0a19ab);
            if (view_$_findCachedViewById4 != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById4);
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.ht1);
            if (view_$_findCachedViewById5 != null) {
                view_$_findCachedViewById5.setPadding(0, 0, 0, 0);
                return;
            }
            return;
        }
        View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.eny);
        if (view_$_findCachedViewById6 != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById6);
        }
        UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.f4l));
        View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.f1__res_0x7f0a2b21);
        if (view_$_findCachedViewById7 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById7);
        }
        View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.c_x_res_0x7f0a19ab);
        if (view_$_findCachedViewById8 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view_$_findCachedViewById8);
        }
        View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.ht1);
        if (view_$_findCachedViewById9 == null) {
            return;
        }
        view_$_findCachedViewById9.setPadding(0, 0, 0, UtilityKotlinExtentionsKt.LJIIJ(20));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
    }

    public final void onDataChanged(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.mDataChanged = true;
        }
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
            if (this.mPanelTheme == 0) {
                window.setDimAmount(0.0f);
            }
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (getMViewModel().e.getValue() == null) {
            InterfaceC1448630ngw interfaceC1448630ngw = this.mCallback;
            if (interfaceC1448630ngw != null) {
                interfaceC1448630ngw.onCancel();
            }
            this.mDataChanged = false;
            return;
        }
        if (this.mDataChanged) {
            InterfaceC1448630ngw interfaceC1448630ngw2 = this.mCallback;
            if (interfaceC1448630ngw2 != null) {
                ScheduledSettingInfo value = getMViewModel().e.getValue();
                Intrinsics.checkNotNull(value);
                interfaceC1448630ngw2.LIZIZ(value);
            }
            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).configForeNoticeResult(true);
        } else {
            InterfaceC1448630ngw interfaceC1448630ngw3 = this.mCallback;
            if (interfaceC1448630ngw3 != null) {
                interfaceC1448630ngw3.onCancel();
            }
            ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).configForeNoticeResult(false);
        }
        this.mDataChanged = false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.c_x_res_0x7f0a19ab);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 192));
        }
        WidgetManager.of(this, view).load(R.id.jm, getMForenoticeEntryWidget());
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ht1);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setBackgroundResource(getMThemeStrategy().LJFF());
        }
        getMViewModel().i = this.mInitData;
        ForenoticeEntryViewModel mViewModel = getMViewModel();
        String str = this.mEnterFrom;
        if (str == null) {
            if (this.mIsHostEntry) {
                str = "personal_homepage";
            } else {
                str = "room_sticker";
            }
        }
        mViewModel.j = str;
        getMViewModel().d.observe(this, new AObjectS167S0100000_30(this, 18));
        getMViewModel().h.observe(this, new AObjectS167S0100000_30(this, 19));
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d397b, viewGroup, false);
    }

    public final void setData(boolean z, int i, ScheduledSettingInfo scheduledSettingInfo, String str, InterfaceC1448630ngw interfaceC1448630ngw) {
        this.mIsHostEntry = z;
        this.mCallback = interfaceC1448630ngw;
        this.mInitData = scheduledSettingInfo;
        this.mEnterFrom = str;
        if (z) {
            i = 1;
        }
        this.mPanelTheme = i;
    }

    @JvmStatic
    public static final void open(Context context, boolean z, int i, ScheduledSettingInfo scheduledSettingInfo, String str, InterfaceC1448630ngw interfaceC1448630ngw) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("ForenoticeEntryDialog") instanceof ForenoticeEntryDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ForenoticeEntryDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.ForenoticeEntryDialog");
                ForenoticeEntryDialog forenoticeEntryDialog = (ForenoticeEntryDialog) fragmentFindFragmentByTag;
                if (!forenoticeEntryDialog.isAdded()) {
                    forenoticeEntryDialog.setData(z, i, scheduledSettingInfo, str, interfaceC1448630ngw);
                    forenoticeEntryDialog.showNow(supportFragmentManager, "ForenoticeEntryDialog");
                    return;
                }
                return;
            }
            ForenoticeEntryDialog forenoticeEntryDialog2 = new ForenoticeEntryDialog();
            forenoticeEntryDialog2.setData(z, i, scheduledSettingInfo, str, interfaceC1448630ngw);
            forenoticeEntryDialog2.showNow(supportFragmentManager, "ForenoticeEntryDialog");
        }
    }
}
