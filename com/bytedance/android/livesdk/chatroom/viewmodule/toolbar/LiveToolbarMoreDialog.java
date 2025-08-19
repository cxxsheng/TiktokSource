package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.AbstractC18532077n;
import X.AnonymousClass0799;
import X.C04YG;
import X.C06QJ;
import X.C06RT;
import X.C071K;
import X.C077Q;
import X.C078V;
import X.C078W;
import X.C07B0;
import X.C07BA;
import X.C07C6;
import X.C07F3;
import X.C07NN;
import X.C1254790ieI;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C1649606Rf;
import X.C1673506aA;
import X.C1673606aB;
import X.C1768406pT;
import X.C1768506pU;
import X.C1770106pk;
import X.C1771906q2;
import X.C1783106rq;
import X.C1783506ru;
import X.C1783606rv;
import X.C1803106v4;
import X.C1804006vD;
import X.C1806106vY;
import X.C1807406vl;
import X.C18507076o;
import X.C18528077j;
import X.C1860007Ad;
import X.C1865307Ce;
import X.C1867007Cv;
import X.C1929207aJ;
import X.C1929307aK;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2320511Fle;
import X.C263350ADq;
import X.C289910BHu;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702206en;
import X.InterfaceC2320531Flg;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS102S0000000_3;
import Y.AObjectS296S0100000_3;
import Y.AObjectS324S0200000_3;
import Y.AObjectS486S0100000_3;
import Y.ARunnableS145S0200000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.IGameManagerService$OpenPlatformAppState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudioCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.RedDotHelper;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.config.ENABLE_DYNAMIC_TOOLBAR_BUTTON;
import com.bytedance.android.livesdk.config.LIVE_KTV_LIVE_THEME_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_PLUGIN_GUARD;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.utils.IDataCenterInject;
import com.bytedance.android.livesdk.vipim.VipIMManager;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Maybe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class LiveToolbarMoreDialog extends CommonStandardBottomDialog implements View.OnClickListener, IDataCenterInject, Observer<KVData> {
    public final TreeSet<RedDotDelegate> allRedDotDelegate;
    public boolean dimAmountZero;
    public boolean giftIconisShowing;
    public List<String> highLightList;
    public boolean isBeautyPanelUI;
    public final AbstractC18532077n layoutStrategy;
    public C06QJ littlePluginToolbarBehavior;
    public boolean mClickDismiss;
    public List<ToolbarButton> mConfigList;
    public ViewGroup mContainer;
    public DataCenter mDataCenter;
    public final CompositeDisposable mDialogTasks;
    public GridLayout mGridLayout;
    public List<ToolbarButton> mInteractConfigList;
    public GridLayout mInteractGridLayout;
    public boolean mIsAnchor;
    public boolean mIsLandscape;
    public final List<ExtendedToolbarButton.NetworkIcon> mNetworkIconConfigList;
    public Room mRoom;
    public final String mTitle;
    public TextView mTitleView;
    public C078V mToolbarManager;
    public final Map<ExtendedToolbarButton, View> mViewMap;
    public long releaseId;
    public final ToolbarDisableController toolbarDisableController;

    public void setDimAmountZero() {
        this.dimAmountZero = true;
    }

    private void initBeautyPanelUI() {
        DialogUIHelper.INSTANCE.updateUI(this.isBeautyPanelUI, new AObjectS486S0100000_3(this, 25));
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return this.layoutStrategy.LIZ(this.mDataCenter);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() throws Throwable {
        super.onAttachedToWindow();
        recalculateButtonsShouldShow();
        loadAllToolbarButton();
        C1860007Ad.LIZJ(this.mDataCenter, true);
    }

    private boolean isBroadcastPaused() {
        BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) this.mDataCenter.get("data_broadcast_pause_state");
        if (broadcastPauseEvent != null) {
            int i = broadcastPauseEvent.LIZ;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initBeautyPanelUI$0() {
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
            viewFindViewById.setImportantForAccessibility(2);
        }
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setTextSize(0, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b41));
            this.mTitleView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (C07C6.LIZIZ(this.mIsAnchor)) {
            PluginProperty<Long> pluginProperty = C07B0.LIZ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, -1L);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        C07F3.LIZLLL().LJI("MORE");
    }

    public int getItemWidth() {
        if (!PadConfigUtils.LIZJ() && !this.mIsLandscape) {
            return C1621630sBy.LJJI() / 4;
        }
        return (int) (UIUtils.dip2Px(getContext(), 375.0f) / 4.0f);
    }

    public void loadAllToolbarButton() throws Throwable {
        final int itemWidth = getItemWidth();
        final LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        adaptiveToolbarsDisable(mergeAllToolbarButtonForDisable());
        if (!this.layoutStrategy.LIZJ(this.mConfigList, this.mContainer, new Function2() { // from class: X.07C7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.a.lambda$loadAllToolbarButton$1(itemWidth, layoutInflaterFrom, (ToolbarButton) obj, (GridLayout) obj2);
            }
        })) {
            loadStableAreaToolbarButton(itemWidth, layoutInflaterFrom);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mDialogTasks.clear();
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        this.mToolbarManager.LJJIIZI(false);
        this.highLightList = null;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        super.onDetachedFromWindow();
    }

    public List<ExtendedToolbarButton> mergeAllToolbarButtonForDisable() {
        List<ToolbarButton> list = this.mConfigList;
        List<ToolbarButton> list2 = this.mInteractConfigList;
        if (list == null) {
            if (list2 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ToolbarButton) it.next()).extended());
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (list2 == null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ToolbarButton) it2.next()).extended());
            }
            return arrayList2;
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) list2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it3 = listPlus.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((ToolbarButton) it3.next()).extended());
        }
        return arrayList3;
    }

    private void recalculateButtonsShouldShow() {
        if (this.mIsAnchor && C1770106pk.LIZ.getValue().booleanValue() && LiveFlavorUtils.isDouyin) {
            final ArrayList arrayList = new ArrayList();
            for (ToolbarButton toolbarButton : this.mConfigList) {
                if (toolbarButton == ToolbarButton.ROOM_INTRO || toolbarButton == ToolbarButton.HASH_TAG || toolbarButton == ToolbarButton.LIVE_CONTENT) {
                    arrayList.add(toolbarButton);
                }
            }
            Iterator<ToolbarButton> it = this.mConfigList.iterator();
            while (it.hasNext()) {
                ToolbarButton next = it.next();
                if (next == ToolbarButton.REN_QI_BAO && ((Boolean) this.mDataCenter.get("data_ren_qi_bao_button_dismiss", (String) Boolean.FALSE)).booleanValue()) {
                    it.remove();
                }
                if (next == ToolbarButton.DOU_PLUS_PROMOTE && ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).shouldBlockEcpLiveEntry() && ((Boolean) this.mDataCenter.get("is_type_up_cart", (String) Boolean.FALSE)).booleanValue()) {
                    it.remove();
                }
            }
            if (arrayList.size() > 1 && !this.mConfigList.contains(ToolbarButton.BROADCAST_INFO)) {
                LivePluginSPIManager.LJFF.getClass();
                C2320511Fle c2320511Fle = (C2320511Fle) LivePluginSPIManager.LIZ();
                c2320511Fle.LJ(new InterfaceC2320531Flg() { // from class: X.078t
                    @Override // X.InterfaceC2320531Flg
                    public final void onSuccess(String str) {
                        this.LIZIZ.mConfigList.removeAll(arrayList);
                        List<ToolbarButton> list = this.LIZIZ.mConfigList;
                        ToolbarButton toolbarButton2 = ToolbarButton.BROADCAST_INFO;
                        list.add(toolbarButton2);
                        C1673506aA.LIZJ().LIZIZ(toolbarButton2.extended(), C1800806uh.LIZIZ(toolbarButton2, Collections.singletonList(arrayList)));
                    }
                });
                c2320511Fle.LIZ();
                c2320511Fle.LIZIZ();
                c2320511Fle.LIZJ();
            }
            List<ToolbarButton> list = this.mConfigList;
            ToolbarButton toolbarButton2 = ToolbarButton.BROADCAST_ADMIN;
            if (list.contains(toolbarButton2)) {
                C1673506aA.LIZJ().LIZIZ(toolbarButton2.extended(), new C1804006vD());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() throws JSONException {
        String str;
        String str2;
        if (getWindow() != null) {
            Window window = getWindow();
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ViewCompat.MEASURED_STATE_MASK);
        }
        C1860007Ad.LIZ(this.mDataCenter, getWindow());
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZIZ(this, "MORE");
        String str3 = "tool_panel";
        if (this.mConfigList.contains(ToolbarButton.DOU_PLUS_PROMOTE)) {
            C078W c078wLJIILIIL = this.mToolbarManager.LJIILIIL(ToolbarButton.DOU_PLUS_PROMOTE);
            if (c078wLJIILIIL instanceof C1867007Cv) {
                ((C1867007Cv) c078wLJIILIIL).onShow();
                douPlusMonitor(1, "tool_panel");
            }
        } else if (this.mConfigList.contains(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE)) {
            C078W c078wLJIILIIL2 = this.mToolbarManager.LJIILIIL(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE);
            if (c078wLJIILIIL2 instanceof C1867007Cv) {
                ((C1867007Cv) c078wLJIILIIL2).onShow();
                douPlusMonitor(1, "share_panel");
            }
        }
        if (this.mConfigList.contains(ToolbarButton.REN_QI_BAO)) {
            C078W c078wLJIILIIL3 = this.mToolbarManager.LJIILIIL(ToolbarButton.REN_QI_BAO);
            if (c078wLJIILIIL3 instanceof C1803106v4) {
                ((C1803106v4) c078wLJIILIIL3).onShow();
                if (((Boolean) this.mDataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                    str2 = "tool_panel";
                } else {
                    str2 = "share_panel";
                }
                renQiBaoMonitor(1, str2, "", "");
            }
        }
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_live_toolbarmore_dialog_dismiss", this);
            dataCenter.observe("data_little_plugin", this);
            dataCenter.observe("live_cast_screen_connect_status_bg_change", this);
        }
        if (!this.mConfigList.contains(ToolbarButton.DOU_PLUS_PROMOTE) && !this.mConfigList.contains(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            if (this.mIsAnchor) {
                str = "tool_panel";
            } else {
                str = "share_panel";
            }
            douPlusMonitor(0, str, "10001", "未知原因");
        }
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            douPlusMonitor(0, "share_panel", "10000", "用户未登录");
        }
        if (!this.mConfigList.contains(ToolbarButton.REN_QI_BAO) && C077Q.LIZJ(this.mDataCenter) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            if (!this.mIsAnchor) {
                str3 = "share_panel";
            }
            renQiBaoMonitor(0, str3, "10001", "未知原因");
        }
        if (C077Q.LIZJ(this.mDataCenter) && !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            renQiBaoMonitor(0, "share_panel", "10000", "用户未登录");
        }
    }

    public void setClickDismiss(boolean z) {
        this.mClickDismiss = z;
    }

    public void setHighLight(List<String> list) {
        this.highLightList = list;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    private void forceHideRedDotForMedia(View view) {
        if (DataCenterExtensionsKt.isBroadcastMedia(this.mDataCenter)) {
            view.setVisibility(8);
        }
    }

    public static /* synthetic */ Boolean lambda$adaptiveToolbarsDisable$2(ExtendedToolbarButton extendedToolbarButton) {
        boolean z;
        if (extendedToolbarButton != ToolbarButton.STAR_GRAPH.extended()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Unit lambda$renderIconRedDot$11(View view) {
        view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086b39));
        return null;
    }

    public static /* synthetic */ void lambda$renderNetworkIcon$7(Throwable th) {
        ALogger.d("LiveToolbarMoreDialog", th.toString());
    }

    public static /* synthetic */ void lambda$renderNetworkIconWithSwitch$9(Throwable th) {
        ALogger.d("LiveToolbarMoreDialog", th.toString());
    }

    private void revertGiftIconImage(View view) {
        if (view instanceof HSImageView) {
            ((SimpleDraweeView) view).setImageResource(R.drawable.__res_0x7f0869af);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    private void checkHighLightConfig(ExtendedToolbarButton extendedToolbarButton) {
        List<String> list = this.highLightList;
        if (list != null) {
            if (list.contains(extendedToolbarButton.LJI())) {
                ExtendedToolbarButton.HighLightMode highLightMode = ExtendedToolbarButton.HighLightMode.TRUE;
                Intrinsics.checkNotNullParameter(highLightMode, "<set-?>");
                extendedToolbarButton.b = highLightMode;
                this.highLightList.remove(extendedToolbarButton.LJI());
                return;
            }
            ExtendedToolbarButton.HighLightMode highLightMode2 = ExtendedToolbarButton.HighLightMode.FALSE;
            Intrinsics.checkNotNullParameter(highLightMode2, "<set-?>");
            extendedToolbarButton.b = highLightMode2;
            return;
        }
        ExtendedToolbarButton.HighLightMode highLightMode3 = ExtendedToolbarButton.HighLightMode.DISABLE;
        extendedToolbarButton.getClass();
        Intrinsics.checkNotNullParameter(highLightMode3, "<set-?>");
        extendedToolbarButton.b = highLightMode3;
    }

    private int getItemLayoutId(ExtendedToolbarButton extendedToolbarButton) {
        if (!DataCenterExtensionsKt.isBroadcastVideo(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastScreenRecord(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastThirdParty(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastMedia(this.mDataCenter)) {
            return R.layout.__res_0x7f0d4218;
        }
        return R.layout.__res_0x7f0d4211;
    }

    private void initGiftRedDot(View view) {
        if (C07C6.LIZIZ(this.mIsAnchor) && (view instanceof RedDotView)) {
            ((RedDotView) view).LJIIIIZZ(new RedDot("more_gift", -1, 2, 4, -1), null, null, Boolean.valueOf(this.mIsAnchor));
        }
    }

    private void onUpdateCastScreen(KVData kVData) {
        if (kVData.getData() instanceof Integer) {
            Map<ExtendedToolbarButton, View> map = this.mViewMap;
            ToolbarButton toolbarButton = ToolbarButton.CAST_SCREEN;
            View view = map.get(ExtendedToolbarButton.LIZ(toolbarButton));
            if (view != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && textView != null) {
                    updateCastScreen(toolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView);
                }
            }
        }
    }

    public void adaptiveToolbarsDisable(List<ExtendedToolbarButton> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPaused:");
        sb.append(isBroadcastPaused());
        ALogger.i("LiveToolbarMoreDialog", StringBuilderCache.release(sb));
        if (isBroadcastPaused()) {
            this.toolbarDisableController.LIZ(this.mToolbarManager, list, new AObjectS102S0000000_3(2));
        } else {
            this.toolbarDisableController.LIZIZ(this.mToolbarManager);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null) {
            if (TextUtils.equals(kVData.getKey(), "cmd_live_toolbarmore_dialog_dismiss")) {
                dismiss();
                return;
            }
            if (TextUtils.equals(kVData.getKey(), "data_little_plugin") && isShowing() && this.mGridLayout != null) {
                updateLittlePluginState(kVData);
            }
            if (TextUtils.equals(kVData.getKey(), "live_cast_screen_connect_status_bg_change")) {
                onUpdateCastScreen(kVData);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_LiveToolbarMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setVisibilityForOpenInteractToolbar(boolean z) throws Throwable {
        Object value;
        if (this.mRoom == null) {
            return;
        }
        C1929207aJ.w.getClass();
        C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
        if (c1929207aJLIZ != null) {
            C951570alE c951570alE = c1929207aJLIZ.f1271t;
            KProperty<?>[] kPropertyArr = C1929207aJ.x;
            if (c951570alE.LIZ(c1929207aJLIZ, kPropertyArr[3]) != null && (value = ((InterfaceC1162304Zu) c1929207aJLIZ.f1271t.LIZ(c1929207aJLIZ, kPropertyArr[3])).getValue()) != null) {
                if (z) {
                    ALogger.d("LiveToolbarMoreDialog", "插件玩法显示在第一个icon");
                    this.mNetworkIconConfigList.add(0, value);
                } else {
                    ALogger.d("LiveToolbarMoreDialog", "插件玩法消失");
                    this.mNetworkIconConfigList.remove(value);
                }
                if (isViewValid()) {
                    loadAllToolbarButton();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.releaseId = C07B0.LIZ.LIZ().longValue();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.container);
        this.mContainer = viewGroup;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        }
        this.mGridLayout = (GridLayout) findViewById(R.id.j8y);
        findViewById(R.id.divider);
        this.mInteractGridLayout = (GridLayout) findViewById(R.id.l11);
        this.mTitleView = (TextView) findViewById(R.id.rjr);
        Window window = getWindow();
        if (window != null && this.dimAmountZero) {
            window.setDimAmount(0.0f);
        }
        initBeautyPanelUI();
    }

    @Override // com.bytedance.android.livesdk.utils.IDataCenterInject
    public void setDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
        this.mRoom = (Room) dataCenter.get("data_room", (String) null);
        if (!AnonymousClass0799.LIZ.getValue().booleanValue()) {
            C1929207aJ.w.getClass();
            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
            if (c1929207aJLIZ != null) {
                c1929207aJLIZ.ml1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 385));
            }
        }
    }

    private void updateLittlePluginState(KVData kVData) {
        Pair pair;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        try {
            pair = (Pair) kVData.getData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.liv74", "ulit1plusta1", "java/lang/Exception", ProfileManager.VERSION);
            pair = null;
        }
        boolean z = true;
        int childCount = this.mGridLayout.getChildCount() - 1;
        while (true) {
            if (childCount >= 0) {
                if (this.mGridLayout.getChildAt(childCount) != null && (this.mGridLayout.getChildAt(childCount).getTag() instanceof C1807406vl)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mGridLayout.getChildAt(childCount), R.id.k1v);
                    break;
                }
                childCount--;
            } else {
                break;
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) {
            if (pair == null) {
                if (this.mGridLayout != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent() != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mGridLayout, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent());
                        return;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.to.liv74", "ulit1plusta1", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
            if (pair.getSecond() == IGameManagerService$OpenPlatformAppState.OpenPlatformAppStateRunning) {
                i = R.drawable.__res_0x7f086bf6;
            } else {
                z = false;
                i = R.drawable.__res_0x7f086bf5;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
            getOrUpdateLittlePluginToolbarBehavior(z, (C263350ADq) pair.getFirst());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dynamicIntercept(ToolbarButton toolbarButton) {
        if (toolbarButton == ToolbarButton.COMMENT && !DataCenterExtensionsKt.isBroadcastMedia(this.mDataCenter)) {
            return !((Boolean) this.mDataCenter.get("data_room_audio_comment_anchor_show", (String) Boolean.FALSE)).booleanValue();
        }
        if (toolbarButton == ToolbarButton.AUDIO_COMMENT) {
            return !((Boolean) this.mDataCenter.get("data_room_audio_comment_anchor_show", (String) Boolean.FALSE)).booleanValue();
        }
        ToolbarButton toolbarButton2 = ToolbarButton.AUDIENCE_RESOLUTION;
        if (toolbarButton == toolbarButton2) {
            return !AudienceVideoResolutionManager.LJIL();
        }
        if (toolbarButton == ToolbarButton.PLAY_SETTING && !C07NN.LIZLLL(this.mDataCenter).Dg(PaidSceneEnum.PAID_ROOM, null)) {
            return true;
        }
        if (toolbarButton == ToolbarButton.VOICE_LIVE_THEME) {
            int currentUiLayout = ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentUiLayout();
            if (7 != currentUiLayout && 25 != currentUiLayout) {
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.mDataCenter;
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                if (roomContextLIZ != null && roomContextLIZ.in1().getValue() != null) {
                    if (roomContextLIZ.in1().getValue().LJJIII().LIZ != 10 && (roomContextLIZ.in1().getValue().LJJIII().LIZ != 9 || LIVE_KTV_LIVE_THEME_CONFIG.INSTANCE.getValue().LIZ())) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        if (toolbarButton == ToolbarButton.TASK_CENTER) {
            return !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin();
        }
        if (toolbarButton == ToolbarButton.REN_QI_BAO) {
            return ((Boolean) this.mDataCenter.get("data_ren_qi_bao_button_dismiss", (String) Boolean.FALSE)).booleanValue();
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && currentClient.extraRenderController().LJIJJ() && (toolbarButton == toolbarButton2 || toolbarButton == ToolbarButton.RECORD || toolbarButton == ToolbarButton.RECORD_COMBINE)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ExtendedToolbarButton extendedToolbarButton;
        ToolbarButton toolbarButton;
        ViewEventTracker.onViewClick(view);
        if (view.getTag() instanceof ExtendedToolbarButton.NetworkIcon) {
            extendedToolbarButton = (ExtendedToolbarButton.NetworkIcon) view.getTag();
        } else if (view.getTag() instanceof C1673606aB) {
            extendedToolbarButton = (C1673606aB) view.getTag();
        } else if (view.getTag() instanceof C1807406vl) {
            extendedToolbarButton = (C1807406vl) view.getTag();
        } else {
            return;
        }
        if (extendedToolbarButton != null) {
            if (isBroadcastPaused() && this.mToolbarManager.LJIJ(extendedToolbarButton)) {
                ToastUtil.centerToast(R.string.__res_0x7f1191fe);
                return;
            }
            C078W c078wLJIIL = this.mToolbarManager.LJIIL(extendedToolbarButton);
            if (this.mToolbarManager.LJIJ(extendedToolbarButton)) {
                String strLJIILJJIL = this.mToolbarManager.LJIILJJIL(extendedToolbarButton);
                if (!TextUtils.isEmpty(strLJIILJJIL)) {
                    ToastUtil.centerToast(strLJIILJJIL);
                    return;
                }
                return;
            }
            if (c078wLJIIL != null) {
                if (C07C6.LIZ(this.mIsAnchor)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RedDotView) {
                        ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LJ();
                    }
                }
                if (C07C6.LIZIZ(this.mIsAnchor) && extendedToolbarButton.LJFF().equals(ToolbarButton.BROADCAST_GIFT.name()) && this.releaseId > 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RedDotView) {
                        ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).LJ();
                    }
                }
                c078wLJIIL.onClick(view);
                C1806106vY.LIZ.LIZIZ(extendedToolbarButton.LJFF());
                renderIconRedDot(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot), extendedToolbarButton, null);
                if (extendedToolbarButton instanceof C1807406vl) {
                    dismiss();
                    return;
                }
                if (c078wLJIIL instanceof C1768406pT) {
                    if (!((C1768406pT) c078wLJIIL).d) {
                        return;
                    }
                    dismiss();
                    return;
                }
                if (c078wLJIIL instanceof C1768506pU) {
                    if (!((C1768506pU) c078wLJIIL).e) {
                        return;
                    }
                    dismiss();
                } else {
                    if (c078wLJIIL instanceof C1771906q2) {
                        return;
                    }
                    if ((!(extendedToolbarButton instanceof C1673606aB) || (toolbarButton = ((C1673606aB) extendedToolbarButton).i) == ToolbarButton.REVERSE_CAMERA || toolbarButton == ToolbarButton.REVERSE_MIRROR || toolbarButton == ToolbarButton.AUDIO_TOGGLE || (((c078wLJIIL instanceof ToolbarAudioCommentBehavior) && !((ToolbarAudioCommentBehavior) c078wLJIIL).e) || !this.mClickDismiss)) && !(extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon)) {
                        return;
                    }
                    dismiss();
                }
            }
        }
    }

    private void douPlusMonitor(int i, String str) throws JSONException {
        douPlusMonitor(i, str, "", "");
    }

    private C06QJ getOrUpdateLittlePluginToolbarBehavior(boolean z, C263350ADq c263350ADq) {
        if (this.littlePluginToolbarBehavior == null) {
            this.littlePluginToolbarBehavior = new C06QJ(z, getContext(), c263350ADq, this.mDataCenter, this);
        }
        C06QJ c06qj = this.littlePluginToolbarBehavior;
        c06qj.e = z;
        return c06qj;
    }

    public static /* synthetic */ void lambda$loadToolbarButton$3(View view, PorterDuffColorFilter porterDuffColorFilter) {
        if (view instanceof ImageView) {
            ((ImageView) view).getDrawable().setColorFilter(porterDuffColorFilter);
        } else {
            view.getBackground().setColorFilter(porterDuffColorFilter);
        }
    }

    public static /* synthetic */ void lambda$loadToolbarButton$4(int i, View view) {
        TimonTransmit.android_view_View_post(view, new ARunnableS145S0200000_3(view, new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP), 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$renderNetworkIcon$8(View view, Bitmap bitmap) {
        view.setBackgroundDrawable(new BitmapDrawable(getContext().getResources(), bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$renderNetworkIconWithSwitch$10(View view, Bitmap bitmap) {
        view.setBackgroundDrawable(new BitmapDrawable(getContext().getResources(), bitmap));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit lambda$loadToolbarButton$6(View view, TextView textView) {
        int iLJ = C1621630sBy.LJ(R.color.__res_0x7f061e87);
        T t2 = Optional.LIZJ(view).LIZ;
        if (t2 != 0) {
            lambda$loadToolbarButton$4(iLJ, (View) t2);
        }
        T t3 = Optional.LIZJ(textView).LIZ;
        if (t3 != 0) {
            ((TextView) t3).setTextColor(iLJ);
            return null;
        }
        return null;
    }

    private void configLittlePlugin(int i, LayoutInflater layoutInflater) throws Throwable {
        DataCenter dataCenter;
        C263350ADq c263350ADq;
        Object second;
        boolean z;
        if (LIVE_PLUGIN_GUARD.INSTANCE.getValue().intValue() != 0 && (dataCenter = this.mDataCenter) != null) {
            RoomContext.R9.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null && roomContextLIZ.qm1().getValue() != null && roomContextLIZ.qm1().getValue().al1().getValue().booleanValue()) {
                C1783606rv c1783606rv = C1783506ru.d;
                LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJIILL;
                c1783606rv.getClass();
                if (C1783606rv.LIZIZ(liveRoomPermission)) {
                    DataCenter dataCenter2 = this.mDataCenter;
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("cmd_fetch_little_plugin", Boolean.TRUE);
                    }
                    try {
                        Pair pair = (Pair) this.mDataCenter.get("data_little_plugin", (String) null);
                        if (pair != null && (c263350ADq = (C263350ADq) pair.getFirst()) != null && !TextUtils.isEmpty(c263350ADq.LIZIZ) && !CollectionUtils.isEmpty(c263350ADq.LIZJ) && (second = pair.getSecond()) != null) {
                            if (second == IGameManagerService$OpenPlatformAppState.OpenPlatformAppStateRunning) {
                                z = true;
                            } else {
                                z = false;
                            }
                            C1807406vl c1807406vl = new C1807406vl(c263350ADq.LIZIZ, String.valueOf(c263350ADq.LIZ), c263350ADq.LIZJ, z);
                            C1673506aA.LIZJ().LIZIZ(c1807406vl, getOrUpdateLittlePluginToolbarBehavior(z, c263350ADq));
                            loadToolbarButton(i, layoutInflater, c1807406vl, this.mGridLayout);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.liv74", "conlit1plu", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public void loadStableAreaToolbarButton(int i, LayoutInflater layoutInflater) throws Throwable {
        if (this.mTitleView != null && !TextUtils.isEmpty(this.mTitle)) {
            this.mTitleView.setText(this.mTitle);
        } else {
            TextView textView = this.mTitleView;
            if (textView != null) {
                textView.setVisibility(8);
            }
            UIUtils.setTopMargin(this.mGridLayout, 24.0f);
        }
        GridLayout gridLayout = this.mGridLayout;
        if (gridLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(gridLayout);
        }
        if (C07C6.LIZ(this.mIsAnchor)) {
            this.allRedDotDelegate.clear();
            RedDotHelper.LIZIZ(this.mNetworkIconConfigList, this.mToolbarManager, this.allRedDotDelegate);
            RedDotHelper.LIZJ(this.mConfigList, this.mToolbarManager, this.allRedDotDelegate, new AObjectS296S0100000_3(this, 7));
            List<ToolbarButton> list = this.mInteractConfigList;
            C078V c078v = this.mToolbarManager;
            TreeSet<RedDotDelegate> dotSet = this.allRedDotDelegate;
            Intrinsics.checkNotNullParameter(dotSet, "dotSet");
            RedDotHelper.LIZJ(list, c078v, dotSet, null);
        }
        Iterator<ExtendedToolbarButton.NetworkIcon> it = this.mNetworkIconConfigList.iterator();
        while (it.hasNext()) {
            loadToolbarButton(i, layoutInflater, it.next(), this.mGridLayout);
        }
        for (ToolbarButton toolbarButton : this.mConfigList) {
            if (!dynamicIntercept(toolbarButton)) {
                loadToolbarButton(i, layoutInflater, ExtendedToolbarButton.LIZ(toolbarButton), this.mGridLayout);
            }
        }
        if (!CollectionUtils.isEmpty(this.mInteractConfigList)) {
            Iterator<ToolbarButton> it2 = this.mInteractConfigList.iterator();
            while (it2.hasNext()) {
                loadToolbarButton(i, layoutInflater, ExtendedToolbarButton.LIZ(it2.next()), this.mInteractGridLayout);
            }
        }
        configLittlePlugin(i, layoutInflater);
    }

    private void updateCastScreen(ToolbarButton toolbarButton, View view, TextView textView) {
        if (!this.mIsAnchor) {
            ToolbarButton toolbarButton2 = ToolbarButton.CAST_SCREEN;
            if (toolbarButton.equals(toolbarButton2)) {
                int iIntValue = ((Integer) this.mDataCenter.get("live_cast_screen_connect_status_bg_change", (String) 0)).intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            if (iIntValue == 3) {
                                view.setBackgroundResource(R.drawable.__res_0x7f08664c);
                                textView.setText(R.string.__res_0x7f1192bd);
                                return;
                            }
                            return;
                        }
                        view.setBackgroundResource(R.drawable.__res_0x7f08664e);
                        textView.setText(R.string.__res_0x7f1192be);
                        return;
                    }
                    view.setBackgroundResource(R.drawable.__res_0x7f08664d);
                    textView.setText(R.string.__res_0x7f1192bf);
                    return;
                }
                view.setBackgroundResource(toolbarButton2.getDrawableFolded());
                textView.setText(toolbarButton2.getTitleId());
            }
        }
    }

    private void renderLocalIcon(ToolbarButton toolbarButton, View view, TextView textView) {
        if (!DataCenterExtensionsKt.isBroadcastVideo(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastScreenRecord(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastThirdParty(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastMedia(this.mDataCenter)) {
            if (!this.mIsAnchor || !toolbarButton.name().equals(ToolbarButton.BROADCAST_GIFT.name())) {
                view.setBackgroundResource(toolbarButton.getDrawableFolded());
            }
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            String strLJJIII = C1621630sBy.LJJIII(toolbarButton.getTitleId());
            if (iMiddlewareHostApp != null) {
                strLJJIII = iMiddlewareHostApp.replaceBrand(toolbarButton.getTitleId());
            }
            textView.setText(strLJJIII);
            if (!TextUtils.isEmpty(toolbarButton.getTitleStr())) {
                textView.setText(toolbarButton.getTitleStr());
            }
        } else {
            if (!this.mIsAnchor || !toolbarButton.name().equals(ToolbarButton.BROADCAST_GIFT.name())) {
                view.setBackgroundResource(toolbarButton.getBroadcastDrawableFolded());
            }
            textView.setText(toolbarButton.getBroadcastTitleId());
        }
        if (this.mIsAnchor && toolbarButton.equals(ToolbarButton.TRANSFORM_WIDGET_MORE) && LiveFlavorUtils.isDouyin) {
            view.setBackgroundResource(toolbarButton.getBroadcastDrawableFolded());
        }
        if (this.mIsAnchor && toolbarButton.equals(ToolbarButton.GROUP_PURCHASE_MORE) && LiveFlavorUtils.isDouyin) {
            view.setBackgroundResource(toolbarButton.getBroadcastDrawableFolded());
        }
        updateCastScreen(toolbarButton, view, textView);
        if (ToolbarButton.VIP_IM.equals(toolbarButton)) {
            Lazy<VipIMManager> lazy = VipIMManager.LJFF;
            String str = C1783106rq.LIZ().LIZIZ;
            if (!TextUtils.isEmpty(str)) {
                textView.setText(str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013e A[PHI: r7
      0x013e: PHI (r7v3 boolean) = (r7v2 boolean), (r7v5 boolean), (r7v5 boolean), (r7v5 boolean), (r7v5 boolean) binds: [B:65:0x013d, B:21:0x006e, B:23:0x0076, B:25:0x0086, B:27:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void renderIconRedDot(android.view.View r11, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog.renderIconRedDot(android.view.View, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton, android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$loadAllToolbarButton$1(int i, LayoutInflater layoutInflater, ToolbarButton toolbarButton, GridLayout gridLayout) throws Throwable {
        loadToolbarButton(i, layoutInflater, toolbarButton.extended(), gridLayout);
        return null;
    }

    public LiveToolbarMoreDialog(Context context, List<ToolbarButton> list, AbstractC18532077n abstractC18532077n, boolean z) {
        this(context, list, (List<ToolbarButton>) null, abstractC18532077n, z);
    }

    private void douPlusMonitor(int i, String str, String str2, String str3) throws JSONException {
        if (LiveFlavorUtils.isDouyin) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("entrance_type", str);
                if (i == 0) {
                    jSONObject.put("error_status", str2);
                    jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.liv74", "douplu1mo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).douPlusMonitor("douplus_live_entry", i, jSONObject);
        }
    }

    private void renQiBaoMonitor(int i, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("entrance_type", str);
            if (i == 0) {
                jSONObject.put("error_status", str2);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.liv74", "ren2qibaomo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((ILiveRenQiBaoService) ServiceManager.getService(ILiveRenQiBaoService.class)).renQiBaoMonitor("renqibao_live_entry", i, jSONObject);
    }

    private void renderNetworkIcon(ExtendedToolbarButton.NetworkIcon networkIcon, View view, TextView textView, TextView textView2) {
        view.setBackgroundResource(networkIcon.f6380m);
        ViewOutlineProviderUtils.roundCorner(view, C1621630sBy.LIZJ(8.0f));
        this.mDialogTasks.add(C18507076o.LIZ(networkIcon.i.get(0)).toMaybe().observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS174S0000000_3(18)).LJIIIZ().subscribe(new AConsumerS269S0200000_3(this, view, 9)));
        textView.setText(networkIcon.j);
        if (textView2 != null) {
            if (!networkIcon.p.isEmpty()) {
                textView2.setVisibility(0);
                textView2.setText(networkIcon.p);
            } else {
                textView2.setVisibility(8);
            }
        }
    }

    private void renderNetworkIconWithSwitch(C1807406vl c1807406vl, View view, TextView textView, View view2) {
        int i;
        if (c1807406vl != null && !CollectionUtils.isEmpty(c1807406vl.i) && !TextUtils.isEmpty(c1807406vl.j) && view != null && (view2 instanceof RelativeLayout)) {
            view.setBackgroundResource(c1807406vl.f6380m);
            this.mDialogTasks.add(C18507076o.LIZ(c1807406vl.i.get(0)).toMaybe().observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS174S0000000_3(19)).LJIIIZ().subscribe(new AConsumerS269S0200000_3(this, view, 8)));
            textView.setText(c1807406vl.j);
            ImageView imageView = new ImageView(view.getContext());
            if (c1807406vl.f1226t) {
                i = R.drawable.__res_0x7f086bf6;
            } else {
                i = R.drawable.__res_0x7f086bf5;
            }
            imageView.setBackgroundResource(i);
            LiveViewStub liveViewStub = (LiveViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k1v);
            if (liveViewStub != null) {
                liveViewStub.inflateWithView(imageView);
            }
        }
    }

    public void loadToolbarButton(int i, LayoutInflater layoutInflater, ExtendedToolbarButton extendedToolbarButton, GridLayout gridLayout) throws Throwable {
        RedDotDelegate redDotDelegate;
        RedDotDelegate redDotDelegate2;
        C078W c078wLJIIL = this.mToolbarManager.LJIIL(extendedToolbarButton);
        if (c078wLJIIL == null) {
            return;
        }
        if ((c078wLJIIL instanceof C1649606Rf) && this.mRoom.getOwner().isFollowing()) {
            return;
        }
        checkHighLightConfig(extendedToolbarButton);
        int itemLayoutId = getItemLayoutId(extendedToolbarButton);
        if ((extendedToolbarButton.LJFF().equals(ToolbarButton.ANCHOR_BACKTRACK.name()) || extendedToolbarButton.LJFF().equals(ToolbarButton.RECORD_COMBINE.name())) && this.mIsAnchor) {
            itemLayoutId = R.layout.__res_0x7f0d4210;
        }
        if (C07C6.LIZIZ(this.mIsAnchor) && extendedToolbarButton.LJFF().equals(ToolbarButton.BROADCAST_GIFT.name())) {
            itemLayoutId = R.layout.__res_0x7f0d4212;
        }
        if (extendedToolbarButton.LJFF().equals(ToolbarButton.LIVE_IM_ENTRANCE_MORE.name())) {
            itemLayoutId = R.layout.__res_0x7f0d42fb;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, itemLayoutId, gridLayout, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ob2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.red_dot);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dj);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kz1);
        DialogUIHelper.INSTANCE.updateUI(this.isBeautyPanelUI, new AObjectS324S0200000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView, 0));
        if (C07C6.LIZIZ(this.mIsAnchor) && extendedToolbarButton.LJFF().equals(ToolbarButton.BROADCAST_GIFT.name())) {
            initGiftRedDot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (C07C6.LIZ(this.mIsAnchor) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RedDotView) && (redDotDelegate2 = extendedToolbarButton.e) != null) {
            ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).LJIIJ(redDotDelegate2, Boolean.FALSE);
        }
        if (C07C6.LIZIZ(this.mIsAnchor) && extendedToolbarButton.LJFF().equals(ToolbarButton.BROADCAST_GIFT.name()) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RedDotView) && (redDotDelegate = extendedToolbarButton.e) != null) {
            ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).LJIIJ(redDotDelegate, Boolean.valueOf(this.mIsAnchor));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(1.0f);
            if (extendedToolbarButton.b == ExtendedToolbarButton.HighLightMode.FALSE) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(0.5f);
            }
        }
        if (extendedToolbarButton instanceof C1673606aB) {
            renderLocalIcon(((C1673606aB) extendedToolbarButton).i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView);
        } else if (extendedToolbarButton instanceof C1807406vl) {
            renderNetworkIconWithSwitch((C1807406vl) extendedToolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        } else if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
            renderNetworkIcon((ExtendedToolbarButton.NetworkIcon) extendedToolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView, textView2);
        }
        if (ENABLE_DYNAMIC_TOOLBAR_BUTTON.INSTANCE.getValue().booleanValue() && (c078wLJIIL instanceof InterfaceC1702206en)) {
            InterfaceC1702206en interfaceC1702206en = (InterfaceC1702206en) c078wLJIIL;
            Maybe<String> title = interfaceC1702206en.getTitle();
            CompositeDisposable compositeDisposable = this.mDialogTasks;
            Objects.requireNonNull(textView);
            compositeDisposable.add(title.subscribe(new AConsumerS91S0100000_3((Object) textView, 395)));
            Maybe<Drawable> icon = interfaceC1702206en.getIcon();
            CompositeDisposable compositeDisposable2 = this.mDialogTasks;
            Maybe<Drawable> maybeObserveOn = icon.observeOn(AndroidSchedulers.mainThread());
            Objects.requireNonNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            compositeDisposable2.add(maybeObserveOn.subscribe(new AConsumerS91S0100000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 396)));
        }
        renderIconRedDot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, extendedToolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        if (this.mToolbarManager.LJIJ(extendedToolbarButton)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.64f);
            textView.setAlpha(0.64f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(extendedToolbarButton);
        gridLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mViewMap.put(extendedToolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mToolbarManager.LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, extendedToolbarButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    public LiveToolbarMoreDialog(Context context, List<ToolbarButton> list, AbstractC18532077n abstractC18532077n, boolean z, boolean z2) {
        this(context, list, null, abstractC18532077n, z, z2);
    }

    public LiveToolbarMoreDialog(Context context, List<ToolbarButton> list, List<ToolbarButton> list2, AbstractC18532077n abstractC18532077n, boolean z) {
        this(context, list, list2, abstractC18532077n, z, false);
    }

    public LiveToolbarMoreDialog(Context context, List<ToolbarButton> list, List<ToolbarButton> list2, AbstractC18532077n abstractC18532077n, boolean z, boolean z2) {
        super(context, z, z2, false);
        this.mClickDismiss = true;
        this.mDialogTasks = new CompositeDisposable();
        this.allRedDotDelegate = new TreeSet<>();
        this.giftIconisShowing = false;
        this.releaseId = -1L;
        this.dimAmountZero = false;
        this.isBeautyPanelUI = false;
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        this.mToolbarManager = c06rtLIZJ;
        this.mConfigList = list;
        this.mInteractConfigList = list2;
        this.mViewMap = c06rtLIZJ.LIZJ;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
        if (roomContextLIZ != null) {
            this.mIsAnchor = roomContextLIZ.isAnchor().getValue().booleanValue();
        }
        this.mIsLandscape = z;
        this.layoutStrategy = abstractC18532077n;
        this.mTitle = abstractC18532077n.LIZIZ();
        this.toolbarDisableController = new ToolbarDisableController(context);
        this.mNetworkIconConfigList = new ArrayList();
        this.isBeautyPanelUI = abstractC18532077n instanceof C18528077j;
    }
}
