package com.bytedance.android.livesdk.announcement.time;

import X.C071K;
import X.C1621630sBy;
import X.C182W;
import X.C2359291HGy;
import X.C305300BrB;
import X.C305310BrC;
import X.InterfaceC291200BMt;
import X.InterfaceC305340BrF;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announcement.time.AnnouncementTimeSettingDialog;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AnnouncementTimeSettingDialog extends LiveDialogFragment {
    public static final C305300BrB Companion = new C305300BrB();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC291200BMt actionListener;
    public C182W dateInfo;
    public boolean ignorePeriod;
    public String requestPage;
    public final Lazy themeInfo$delegate;
    public final Lazy timeSelectWidget$delegate;
    public boolean whiteTheme;

    @JvmStatic
    public static final void open(Context context, C182W c182w, InterfaceC291200BMt interfaceC291200BMt, boolean z, String str, boolean z2) {
        Companion.getClass();
        C305300BrB.LIZ(context, c182w, interfaceC291200BMt, z, str, z2);
    }

    public final InterfaceC291200BMt getActionListener() {
        return this.actionListener;
    }

    public final boolean getWhiteTheme() {
        return this.whiteTheme;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final C305310BrC getThemeInfo() {
        return (C305310BrC) this.themeInfo$delegate.getValue();
    }

    public final AnnouncementTimeSelectWidget getTimeSelectWidget() {
        return (AnnouncementTimeSelectWidget) this.timeSelectWidget$delegate.getValue();
    }

    public AnnouncementTimeSettingDialog() {
        setNoTitleAndCancelOutside(true);
        this.themeInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 178));
        this.requestPage = "";
        this.timeSelectWidget$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 179));
        this.ignorePeriod = true;
    }

    private final void initViews() {
        C182W c182w;
        WidgetManager.of(this, getView()).load(R.id._0jt_res_0x7f0aacf1, getTimeSelectWidget());
        if (new SSettingKey<Boolean>() { // from class: X.0BrE
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.gcj);
            if (view_$_findCachedViewById != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view_$_findCachedViewById);
            }
        } else {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.gcj);
            if (view_$_findCachedViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById2);
            }
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.qdm);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS43S0100000_6(this, 229));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.qdn);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS43S0100000_6(this, 230));
        }
        _$_findCachedViewById(R.id.qb1).setBackground(getThemeInfo().LIZ);
        ((TextView) _$_findCachedViewById(R.id.qdo)).setTextColor(getThemeInfo().LIZIZ);
        ((TextView) _$_findCachedViewById(R.id.qdm)).setTextColor(getThemeInfo().LIZJ);
        ((TextView) _$_findCachedViewById(R.id.qdn)).setTextColor(getThemeInfo().LIZLLL);
        _$_findCachedViewById(R.id.qb2).setBackgroundColor(getThemeInfo().LJFF);
        getTimeSelectWidget().h = new InterfaceC305340BrF() { // from class: X.0BrD
            @Override // X.InterfaceC305340BrF
            public final void LIZ() {
                AnnouncementTimeSettingDialog announcementTimeSettingDialog = this.LIZ;
                boolean z = true;
                if (announcementTimeSettingDialog.dateInfo != null) {
                    C182W c182wIg = announcementTimeSettingDialog.getTimeSelectWidget().Ig();
                    C182W c182w2 = this.LIZ.dateInfo;
                    if (c182w2 == null || c182w2.equals(c182wIg)) {
                        z = false;
                    }
                }
                this.LIZ.setSaveBtnStatus(z);
            }
        };
        C182W c182w2 = this.dateInfo;
        if (c182w2 != null && c182w2.LJI() && (c182w = this.dateInfo) != null && !c182w.LJFF()) {
            ALogger.d("announcement", "announce time select widget disable save button");
            setSaveBtnStatus(false);
        } else {
            setSaveBtnStatus(true);
        }
    }

    public final void setActionListener(InterfaceC291200BMt interfaceC291200BMt) {
        this.actionListener = interfaceC291200BMt;
    }

    public final void setWhiteTheme(boolean z) {
        this.whiteTheme = z;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
        setShouldUseNewPanel(true);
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
            window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setDimAmount(0.5f);
        }
    }

    public final void setSaveBtnStatus(boolean z) {
        if (z) {
            ((TextView) _$_findCachedViewById(R.id.qdn)).setEnabled(z);
            ((TextView) _$_findCachedViewById(R.id.qdn)).setTextColor(getThemeInfo().LIZLLL);
        } else {
            ((TextView) _$_findCachedViewById(R.id.qdn)).setTextColor(getThemeInfo().LJ);
            ((TextView) _$_findCachedViewById(R.id.qdn)).setEnabled(z);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ALogger.d("announcement", "announce time select widget view create");
        initViews();
        String requestPage = this.requestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        HashMap map = new HashMap();
        map.put("enter_from", requestPage);
        map.put("author_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_announce_setting_show", map, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d392d, viewGroup, false);
    }
}
