package com.bytedance.android.live.broadcast.view;

import X.C1442220nWb;
import X.C1442230nWc;
import X.C1442240nWd;
import X.C1621630sBy;
import X.C1752906my;
import X.C1882907Iy;
import X.C197309121o;
import X.C2359291HGy;
import X.C289910BHu;
import X.C933930aIm;
import X.C954330apg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1448270ngM;
import X.InterfaceC1485280oe3;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS67S0100000_30;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.view.PreviewAddPoiSelectDialog;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.common.BottomSheetActionPickerDialog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class PreviewAddPoiSelectDialog extends LiveDialogFragment {
    public static final C1442230nWc Companion = new Object() { // from class: X.0nWc
    };
    public Activity activity;
    public TextView addPoiButton;
    public View detailContainer;
    public View openPermissionContainer;
    public TextView poiDetailTextView;
    public View rootView;
    public StartLiveViewModel startLiveViewModel;
    public LiveSwitchButton switchButton;
    public String anchorId = "";
    public final Lazy isWhitePanel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(178));

    @Override // androidx.fragment.app.Fragment
    public final Activity getActivity() {
        return this.activity;
    }

    public final StartLiveViewModel getStartLiveViewModel() {
        return this.startLiveViewModel;
    }

    private final boolean isWhitePanel() {
        return ((Boolean) this.isWhitePanel$delegate.getValue()).booleanValue();
    }

    public final boolean checkLocationPermissionWithNewMethod() {
        if (C1442220nWb.LIZ.getValue().booleanValue()) {
            return true;
        }
        return C197309121o.LJ(this.activity, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
    }

    public int getLocationShowState() {
        Integer numLIZ = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        return numLIZ.intValue();
    }

    private final void initView() {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveSwitchButton liveSwitchButton;
        TextView textView2;
        View view = this.rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5v_res_0x7f0a054e);
        } else {
            textView = null;
        }
        this.addPoiButton = textView;
        View view2 = this.rootView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._5x_res_0x7f0a0550);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.detailContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.rootView;
        if (view3 != null) {
            liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.p0a);
        } else {
            liveSwitchButton = null;
        }
        this.switchButton = liveSwitchButton;
        View view4 = this.rootView;
        if (view4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._5y_res_0x7f0a0551);
        } else {
            textView2 = null;
        }
        this.poiDetailTextView = textView2;
        View view5 = this.rootView;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.sky);
        }
        this.openPermissionContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        refreshView();
        LiveSwitchButton liveSwitchButton2 = this.switchButton;
        if (liveSwitchButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton2, new ACListenerS67S0100000_30(this, 7));
        }
        TextView textView3 = this.addPoiButton;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS43S0100000_6(this, 76));
        }
    }

    private final void updateWindowSize() {
        Dialog dialog;
        Window window;
        if (getDialog() != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            int iLIZJ = C1752906my.LIZJ(getContext());
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (isVertical()) {
                window.setGravity(80);
                window.setLayout(-1, C1752906my.LIZIZ(getContext()));
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = iLIZJ;
            attributes.height = C1621630sBy.LIZJ(370.0f);
            window.setAttributes(attributes);
        }
    }

    public final void tryShowLocationActionPickerDialog() {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BottomSheetActionPickerDialog(activity, R.string.__res_0x7f11969e, CollectionsKt__CollectionsJVMKt.listOf(new C1882907Iy(R.string.__res_0x7f1193aa, false, R.color.__res_0x7f061c60, 2)), CollectionsKt__CollectionsJVMKt.listOf(new PopupMenu.OnMenuItemClickListener() { // from class: X.0nWp
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                boolean zIsChecked;
                InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl1;
                this.LIZ.setLocationShowState(0);
                StartLiveViewModel startLiveViewModel = this.LIZ.getStartLiveViewModel();
                if (startLiveViewModel != null && (interfaceC1162204ZtHl1 = startLiveViewModel.Hl1()) != null) {
                    interfaceC1162204ZtHl1.setValue(new C1442240nWd());
                }
                this.LIZ.refreshView();
                PreviewAddPoiSelectDialog previewAddPoiSelectDialog = this.LIZ;
                LiveSwitchButton liveSwitchButton = previewAddPoiSelectDialog.switchButton;
                if (liveSwitchButton != null) {
                    zIsChecked = liveSwitchButton.isChecked();
                } else {
                    zIsChecked = false;
                }
                previewAddPoiSelectDialog.logSwitchButtonClick(true, zIsChecked);
                HashMap map = new HashMap();
                map.put("anchor_id", this.LIZ.anchorId);
                map.put("click_op", "close");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_location_off_pop_click", map, new Object[0]);
                return true;
            }
        }), R.string.__res_0x7f11921e, new PopupMenu.OnMenuItemClickListener() { // from class: X.0nWr
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                this.LIZ.logSwitchButtonClick(true, true);
                HashMap map = new HashMap();
                map.put("anchor_id", this.LIZ.anchorId);
                map.put("click_op", "close");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_location_off_pop_click", map, new Object[0]);
                return true;
            }
        }));
        HashMap map = new HashMap();
        map.put("anchor_id", this.anchorId);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_location_off_pop_show", map, new Object[0]);
    }

    public final void poiClickEvent() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String str;
        InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl1;
        C1442240nWd value;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        DialogFragment poiSearchModalDialog = null;
        if (iHostBusiness != null) {
            Activity activity = this.activity;
            C954330apg c954330apg = new C954330apg();
            c954330apg.LIZJ = (int) (C1621630sBy.LJIL() * 0.7d);
            StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
            if (startLiveViewModel == null || (interfaceC1162204ZtHl1 = startLiveViewModel.Hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null || (str = value.LIZJ) == null) {
                str = "";
            }
            c954330apg.LIZ = str;
            c954330apg.LIZIZ = false;
            c954330apg.LIZLLL.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString());
            c954330apg.LIZLLL.put("live_status", "before");
            c954330apg.LIZLLL.put("enter_from", "live_take_poi_set");
            poiSearchModalDialog = iHostBusiness.getPoiSearchModalDialog(activity, c954330apg, new InterfaceC1448270ngM() { // from class: X.0nWq
                @Override // X.InterfaceC1448270ngM
                public final void LIZ(C1442240nWd poiInfo) {
                    InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl12;
                    String str2;
                    InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl13;
                    C1442240nWd value2;
                    Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
                    if (poiInfo.LIZ) {
                        StartLiveViewModel startLiveViewModel2 = this.LIZ.getStartLiveViewModel();
                        if (startLiveViewModel2 != null && (interfaceC1162204ZtHl13 = startLiveViewModel2.Hl1()) != null && (value2 = interfaceC1162204ZtHl13.getValue()) != null) {
                            str2 = value2.LIZJ;
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.equals(str2, poiInfo.LIZJ)) {
                            ToastUtil.centerToast(R.string.__res_0x7f1191c3);
                            return;
                        }
                    }
                    StartLiveViewModel startLiveViewModel3 = this.LIZ.getStartLiveViewModel();
                    if (startLiveViewModel3 != null && (interfaceC1162204ZtHl12 = startLiveViewModel3.Hl1()) != null) {
                        interfaceC1162204ZtHl12.setValue(poiInfo);
                    }
                }
            });
        }
        Activity activity2 = this.activity;
        if ((activity2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && poiSearchModalDialog != null) {
            poiSearchModalDialog.showNow(supportFragmentManager, "PreviewAddPoiSelectDialog");
        }
        dismiss();
    }

    public final void refreshView() {
        String str;
        int i;
        TextView textView;
        int i2;
        TextView textView2;
        String str2;
        InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl1;
        C1442240nWd value;
        InterfaceC1162204Zt<C1442240nWd> interfaceC1162204ZtHl12;
        C1442240nWd value2;
        boolean z = false;
        if (checkLocationPermissionWithNewMethod() && getLocationShowState() == 1) {
            C933930aIm currentLocation = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getCurrentLocation();
            if (currentLocation == null || (str = currentLocation.LIZIZ) == null) {
                str = "";
            }
            View view = this.detailContainer;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.openPermissionContainer;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.detailContainer;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            LiveSwitchButton liveSwitchButton = this.switchButton;
            if (liveSwitchButton != null) {
                liveSwitchButton.setChecked(true);
            }
            StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
            if (startLiveViewModel != null && (interfaceC1162204ZtHl12 = startLiveViewModel.Hl1()) != null && (value2 = interfaceC1162204ZtHl12.getValue()) != null && value2.LIZ) {
                z = true;
            }
            if (z) {
                TextView textView3 = this.poiDetailTextView;
                if (textView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11969f));
                    StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
                    if (startLiveViewModel2 != null && (interfaceC1162204ZtHl1 = startLiveViewModel2.Hl1()) != null && (value = interfaceC1162204ZtHl1.getValue()) != null) {
                        str2 = value.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    textView3.setText(StringBuilderCache.release(sb));
                }
                if (isWhitePanel() && (textView2 = this.addPoiButton) != null) {
                    textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06219a));
                }
                TextView textView4 = this.addPoiButton;
                if (textView4 != null) {
                    textView4.setText(R.string.__res_0x7f11969d);
                }
                TextView textView5 = this.addPoiButton;
                if (textView5 != null) {
                    if (isWhitePanel()) {
                        i2 = R.drawable.__res_0x7f08604f;
                    } else {
                        i2 = R.drawable.__res_0x7f08604e;
                    }
                    textView5.setBackgroundResource(i2);
                    return;
                }
                return;
            }
            TextView textView6 = this.poiDetailTextView;
            if (textView6 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f11969f));
                sb2.append(str);
                textView6.setText(StringBuilderCache.release(sb2));
            }
            if (isWhitePanel() && (textView = this.addPoiButton) != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06219b));
            }
            TextView textView7 = this.addPoiButton;
            if (textView7 != null) {
                textView7.setText(R.string.__res_0x7f11969c);
            }
            TextView textView8 = this.addPoiButton;
            if (textView8 == null) {
                return;
            }
            if (isWhitePanel()) {
                i = R.drawable.__res_0x7f086051;
            } else {
                i = R.drawable.__res_0x7f086050;
            }
            textView8.setBackgroundResource(i);
            return;
        }
        LiveSwitchButton liveSwitchButton2 = this.switchButton;
        if (liveSwitchButton2 != null) {
            liveSwitchButton2.setChecked(false);
        }
        View view4 = this.detailContainer;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.openPermissionContainer;
        if (view5 == null) {
            return;
        }
        view5.setVisibility(0);
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    public final void setStartLiveViewModel(StartLiveViewModel startLiveViewModel) {
        this.startLiveViewModel = startLiveViewModel;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        updateWindowSize();
    }

    public void setLocationShowState(int i) {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
    }

    public final void logSwitchButtonClick(boolean z, boolean z2) {
        Object obj;
        HashMap map = new HashMap();
        map.put("anchor_id", this.anchorId);
        String str = "on";
        if (z) {
            obj = "on";
        } else {
            obj = "off";
        }
        map.put("before_button_status", obj);
        if (!z2) {
            str = "off";
        }
        map.put("after_button_status", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_location_click", map, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        String idString;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (isWhitePanel()) {
            i = R.layout.__res_0x7f0d3a6c;
        } else {
            i = R.layout.__res_0x7f0d3a6b;
        }
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, viewGroup, false);
        initView();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            idString = "";
        }
        this.anchorId = idString;
        return this.rootView;
    }
}
