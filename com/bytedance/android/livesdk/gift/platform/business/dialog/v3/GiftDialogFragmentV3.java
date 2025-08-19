package com.bytedance.android.livesdk.gift.platform.business.dialog.v3;

import X.C07C1;
import X.C07FE;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1640330sg8;
import X.C1641050shI;
import X.C1641900sif;
import X.C1642420sjV;
import X.C1644670sn8;
import X.C1645030sni;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1646460sq1;
import X.C1646760sqV;
import X.C1646770sqW;
import X.C1647590srq;
import X.C1647710ss2;
import X.C1647740ss5;
import X.C1647830ssE;
import X.C1647850ssG;
import X.C1648180ssn;
import X.C1648600stT;
import X.C17ZK;
import X.C183P;
import X.C183Q;
import X.C21201417rF;
import X.C21234017wV;
import X.C658270Pl8;
import X.C923610a28;
import X.InterfaceC1069003zx;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1461790o2A;
import X.InterfaceC1640830sgw;
import X.InterfaceC1640900sh3;
import X.InterfaceC1647770ss8;
import X.InterfaceC1647820ssD;
import X.InterfaceC1647860ssH;
import X.InterfaceC1651560syF;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.ViewConfigurationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.behavior.GiftUserBehaviorComponent;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.behavior.GiftUserBehaviorPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DialogPause;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DialogResume;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMetrics;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class GiftDialogFragmentV3 extends LiveDialogFragment implements C07FE {
    public static final C1647830ssE Companion = new Object() { // from class: X.0ssE
    };
    public boolean enableAdjustWidth;
    public boolean enableClearScreen;
    public boolean enablePerformanceMonitor;
    public boolean fromPreview;
    public GiftPanelScope giftPanelScope;
    public GiftScope giftScope;
    public boolean hasOpenRecharge;
    public boolean hasSendGiftLog;
    public boolean hasSendMonitorLog;
    public boolean isFirstResume;
    public Bundle logExtra;
    public GiftUserBehaviorComponent mBehaviorComponent;
    public GiftUserBehaviorPanel mBehaviorPanel;
    public Context mContext;
    public final Set<DialogInterface.OnDismissListener> mDismissListeners;
    public CompositeDisposable mDisposable;
    public boolean mIsAnchor;
    public boolean mIsNeedShowStatusBar;
    public DataCenter mLiveDataCenter;
    public LocateGiftInfo mLocateGiftInfo;
    public long mPanelOpenAt;
    public int originDialogHeight;
    public long panelResumeAt;
    public long panelTriggerAt;

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "gift_panel";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/gift/platform/business/dialog/v3/GiftDialogFragmentV3";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GiftDialogFragmentV3";
    }

    public final void onShowRechargePanel() {
        this.hasOpenRecharge = true;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean getEnableAdjustWidth() {
        return this.enableAdjustWidth;
    }

    private final void onDialogFullyShowed() {
        C1644670sn8.LJFF(new C1647740ss5(this.mLocateGiftInfo));
        C1644670sn8.LJFF(new GiftStateMachineConfig.Event.LazyEvent(new C1647740ss5(this.mLocateGiftInfo.setLocateSecond()), C1648600stT.class));
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        if (C1648180ssn.LIZ()) {
            return C1641050shI.LIZIZ(375);
        }
        return C1641050shI.LIZIZ(398);
    }

    public final boolean isLandscapeScaleEnable() {
        return ((C07C1) C1646460sq1.LJIIL.getValue(null, C1646460sq1.LIZ[10])).LJIILIIL();
    }

    public GiftDialogFragmentV3() {
        setNoTitleAndCancelOutside(true);
        LocateGiftInfo.Companion.getClass();
        this.mLocateGiftInfo = C1647710ss2.LIZ();
        this.mDismissListeners = new HashSet();
        this.mDisposable = new CompositeDisposable();
        this.isFirstResume = true;
        this.mBehaviorComponent = new GiftUserBehaviorComponent();
        this.enableAdjustWidth = C1646770sqW.LIZJ();
    }

    private final boolean isClearScreenEnable() {
        if (((Boolean) C1646440spz.LJJIJ.getValue(null, C1646440spz.LIZ[31])).booleanValue() && !((InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class)).UN()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        DataCenter dataCenter;
        if (isLandscapeScaleEnable()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("GiftDialogFragmentV3");
        }
        Context context = this.mContext;
        if (context != null && (dataCenter = this.mLiveDataCenter) != null) {
            dataCenter.lambda$put$1("cmd_gift_dialog_switch", new C1647850ssG((int) UIUtils.dip2Px(context, 0.0f), false));
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        GiftPanelScope giftPanelScope;
        if (C1646760sqV.LIZIZ() && (giftPanelScope = this.giftPanelScope) != null) {
            ScopeManager.LIZ.getClass();
            GiftSearchDataStore giftSearchDataStore = (GiftSearchDataStore) ScopeManager.LJFF(giftPanelScope, GiftSearchDataStore.class);
            if (giftSearchDataStore != null && giftSearchDataStore.LJIILIIL()) {
                giftSearchDataStore.back();
                return true;
            }
        }
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.enableClearScreen) {
            ((InterfaceC1647820ssD) C658270Pl8.LIZ(InterfaceC1647820ssD.class)).exitCleanScreen(6);
        }
        if (!this.mDisposable.isDisposed()) {
            this.mDisposable.dispose();
        }
        this.mDismissListeners.clear();
        GiftPanelScope giftPanelScope = this.giftPanelScope;
        if (giftPanelScope != null && C21234017wV.LIZIZ(giftPanelScope)) {
            C21234017wV.LIZJ(giftPanelScope);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        GiftPanelScope giftPanelScope = this.giftPanelScope;
        if (giftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            C1647590srq c1647590srq = (C1647590srq) ScopeManager.LJFF(giftPanelScope, C1647590srq.class);
            if (c1647590srq != null) {
                c1647590srq.e.LIZ(new DialogPause());
            }
        }
        super.onPause();
    }

    private final void resetBigScreenDialogSize() {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jze);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.width = -1;
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jzd)) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = (int) C1641050shI.LIZ(375);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.044G
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewGroup.LayoutParams layoutParams3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getViewTreeObserver(), this);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleX(1.0f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(1.0f);
                    View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view3 != null && (layoutParams3 = view3.getLayoutParams()) != null) {
                        layoutParams3.height = -1;
                    }
                }
            });
        }
    }

    private final void updateBigScreenDialogSize() {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams;
        if (getEnableAdjustWidth()) {
            float fLIZJ = C1646450sq0.LJIILL().LIZJ();
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jze);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.width = (int) (C1641050shI.LIZ(375) * fLIZJ);
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jzd)) != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = (int) C1641050shI.LIZ(375);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight() > 0) {
                    updateBigScreenDialogSize(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ss1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getViewTreeObserver(), this);
                            this.updateBigScreenDialogSize(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
                    });
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        C923610a28 c923610a28;
        super.onDetach();
        if (C1646450sq0.LJIILIIL() && (c923610a28 = this.mBehaviorComponent.LIZIZ) != null && c923610a28.LJ.size() > 0 && c923610a28.LJ.size() > 0) {
            c923610a28.LIZ.put("data", c923610a28.LJ.toString());
            final HashMap<String, String> map = c923610a28.LIZ;
            GlobalHandler.LJFF(new Runnable() { // from class: X.04RD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C04QF c04qfLJI = C936980aNh.LJI();
                    if (c04qfLJI != null) {
                        c04qfLJI.sendLog("livesdk_use_behavior_analysis", map, new Object[0]);
                    }
                }
            });
            c923610a28.LJ.clear();
            HashMap<String, String> map2 = new HashMap<>();
            c923610a28.LIZ = map2;
            map2.put(Scene.SCENE_SERVICE, String.valueOf(c923610a28.LIZIZ));
            c923610a28.LIZ.put("touchSlop", String.valueOf(c923610a28.LIZJ));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        GiftContext first;
        InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
        C1640330sg8 value;
        String string;
        String string2;
        C1645030sni c1645030sni;
        super.onResume();
        if (!this.isFirstResume && ((Boolean) C1646450sq0.LJJJLL.getValue(null, C1646450sq0.LIZ[53])).booleanValue()) {
            return;
        }
        this.isFirstResume = false;
        this.panelResumeAt = System.currentTimeMillis();
        GiftPanelScope giftPanelScope = this.giftPanelScope;
        if (giftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            GiftLogService giftLogService = (GiftLogService) ScopeManager.LJFF(giftPanelScope, GiftLogService.class);
            if (giftLogService != null && (c1645030sni = giftLogService.f) != null) {
                c1645030sni.LJ = System.currentTimeMillis();
            }
        }
        GiftPanelScope giftPanelScope2 = this.giftPanelScope;
        if (giftPanelScope2 != null) {
            ScopeManager.LIZ.getClass();
            C1647590srq c1647590srq = (C1647590srq) ScopeManager.LJFF(giftPanelScope2, C1647590srq.class);
            if (c1647590srq != null) {
                C21201417rF.LIZ.getClass();
                if (!C21201417rF.LIZLLL().getDisableDialogResume()) {
                    c1647590srq.e.LIZ(new DialogResume());
                }
            }
        }
        GiftPanelScope giftPanelScope3 = this.giftPanelScope;
        if (giftPanelScope3 != null) {
            ScopeManager.LIZ.getClass();
            GiftPanelMonitorService giftPanelMonitorService = (GiftPanelMonitorService) ScopeManager.LJFF(giftPanelScope3, GiftPanelMonitorService.class);
            if (giftPanelMonitorService != null) {
                long j = this.panelTriggerAt;
                long j2 = this.mPanelOpenAt;
                giftPanelMonitorService.i = j;
                giftPanelMonitorService.j = j2;
                giftPanelMonitorService.v = giftPanelMonitorService.b.h.getIdString();
                Pair<GiftContext, ? extends Disposable> pair = giftPanelMonitorService.a.e;
                if (pair != null && (first = pair.getFirst()) != null && (interfaceC1162704ZyCl1 = first.cl1()) != null && (value = interfaceC1162704ZyCl1.getValue()) != null) {
                    giftPanelMonitorService.H.put("effect_type", value.LIZ);
                    Map<String, String> map = giftPanelMonitorService.H;
                    ILiteGiftProtocol iLiteGiftProtocol = value.LIZIZ;
                    String str = GeckoXAdapter.INVALID_BUCKET_ID;
                    if (iLiteGiftProtocol == null || (string = Long.valueOf(iLiteGiftProtocol.getId()).toString()) == null) {
                        string = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    map.put("effect_gift_id", string);
                    Map<String, String> map2 = giftPanelMonitorService.H;
                    ILiteGiftProtocol iLiteGiftProtocol2 = value.LIZIZ;
                    if (iLiteGiftProtocol2 != null && (string2 = Integer.valueOf(iLiteGiftProtocol2.getDiamondCount()).toString()) != null) {
                        str = string2;
                    }
                    map2.put("effect_price", str);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x02ea  */
    @Override // androidx.fragment.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dismissAllowingStateLoss() {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.GiftDialogFragmentV3.dismissAllowingStateLoss():void");
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setEnableAdjustWidth(boolean z) {
        this.enableAdjustWidth = z;
    }

    public final void addDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mDismissListeners.add(listener);
    }

    public final boolean removeDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        return TypeIntrinsics.asMutableCollection(this.mDismissListeners).remove(onDismissListener);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context;
        if (C1648180ssn.LIZIZ() && (context = getContext()) != null) {
            return new LiveStandardSheetDialog(context, true, false, true, C1646770sqW.LIZJ());
        }
        return super.onCreateDialog(bundle);
    }

    private final void loadWidget(Widget widget) {
        if (widget == null) {
            return;
        }
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.mLiveDataCenter);
        widgetManagerOf.setWidgetConfigHandler(new WidgetManager.IWidgetConfigHandler() { // from class: X.0sga
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
            public final void onDestroy(Widget widget2) {
                Intrinsics.checkNotNullParameter(widget2, "widget");
                if (widget2 instanceof InterfaceC1640530sgS) {
                    ((InterfaceC1640530sgS) widget2).T6(null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
            public final void onUnload(Widget widget2) {
                Intrinsics.checkNotNullParameter(widget2, "widget");
                if (widget2 instanceof InterfaceC1640530sgS) {
                    ((InterfaceC1640530sgS) widget2).T6(null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
            public final void onLoad(Widget widget2) {
                Intrinsics.checkNotNullParameter(widget2, "widget");
                if (widget2 instanceof InterfaceC1640530sgS) {
                    ((InterfaceC1640530sgS) widget2).T6(this.LIZ.giftPanelScope);
                }
            }
        });
        C21201417rF.LIZ.getClass();
        widgetManagerOf.load(R.id.jzd, widget, !C21201417rF.LJJIFFI);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        String string;
        Long l;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.fromPreview) {
            DataCenter dataCenter = this.mLiveDataCenter;
            if (dataCenter == null || (l = (Long) dataCenter.get("data_room_id", (String) 0L)) == null || (string = l.toString()) == null) {
                string = "0";
            }
            InterfaceC1647770ss8 interfaceC1647770ss8 = (InterfaceC1647770ss8) C658270Pl8.LIZ(InterfaceC1647770ss8.class);
            if (interfaceC1647770ss8 != null) {
                interfaceC1647770ss8.excActionBySetting(string);
            }
        }
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (FoldScreenUtils.LJFF() && getEnableAdjustWidth()) {
            if (FoldScreenUtils.LIZ() == 0) {
                updateBigScreenDialogSize();
            } else {
                resetBigScreenDialogSize();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Iterator<DialogInterface.OnDismissListener> it = this.mDismissListeners.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialog);
        }
        if (this.enablePerformanceMonitor) {
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStop("gift_panel");
        }
    }

    public final void dismissAllowingStateLoss(boolean z) {
        String string;
        Long l;
        if (this.fromPreview) {
            DataCenter dataCenter = this.mLiveDataCenter;
            if (dataCenter == null || (l = (Long) dataCenter.get("data_room_id", (String) 0L)) == null || (string = l.toString()) == null) {
                string = "0";
            }
            if (z) {
                InterfaceC1647770ss8 interfaceC1647770ss8 = (InterfaceC1647770ss8) C658270Pl8.LIZ(InterfaceC1647770ss8.class);
                if (interfaceC1647770ss8 != null) {
                    interfaceC1647770ss8.excActionBySetting(string);
                }
            } else {
                InterfaceC1647770ss8 interfaceC1647770ss82 = (InterfaceC1647770ss8) C658270Pl8.LIZ(InterfaceC1647770ss8.class);
                if (interfaceC1647770ss82 != null) {
                    interfaceC1647770ss82.showInteractionAndEnterRoom(string);
                }
            }
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        String string;
        Long l;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (C1646450sq0.LJIILIIL()) {
            GiftUserBehaviorComponent giftUserBehaviorComponent = this.mBehaviorComponent;
            giftUserBehaviorComponent.getClass();
            giftUserBehaviorComponent.LJIIIZ = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
            giftUserBehaviorComponent.LJIIJ = "";
            GiftUserBehaviorComponent giftUserBehaviorComponent2 = this.mBehaviorComponent;
            giftUserBehaviorComponent2.getClass();
            giftUserBehaviorComponent2.LIZIZ = new C923610a28(giftUserBehaviorComponent2.LJIIIZ);
            DataCenter dataCenter = this.mLiveDataCenter;
            if (dataCenter == null || (l = (Long) dataCenter.get("data_room_id", (String) 0L)) == null || (string = l.toString()) == null) {
                string = "0";
            }
            GiftUserBehaviorComponent giftUserBehaviorComponent3 = this.mBehaviorComponent;
            giftUserBehaviorComponent3.getClass();
            giftUserBehaviorComponent3.LIZLLL = string;
            giftUserBehaviorComponent3.LIZJ = 0;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean zIsVertical = isVertical();
        int i = R.style.__res_0x7f120bdd;
        if (zIsVertical) {
            C21201417rF c21201417rF = C21201417rF.LIZ;
            c21201417rF.getClass();
            boolean zBooleanValue = ((Boolean) C21201417rF.LJIIJJI.getValue(c21201417rF, C21201417rF.LIZIZ[9])).booleanValue();
            if (this.mIsNeedShowStatusBar) {
                if (zBooleanValue) {
                    i = R.style.__res_0x7f120be2;
                } else {
                    i = R.style.__res_0x7f120be1;
                }
            } else if (zBooleanValue) {
                i = R.style.__res_0x7f120be0;
            }
            setStyle(1, i);
            return;
        }
        if (((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST, Boolean.FALSE)).booleanValue()) {
            ((InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class)).LIZIZ();
            setStyle(1, R.style.__res_0x7f120bdd);
        } else {
            setStyle(1, R.style.__res_0x7f120bdf);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        FrameLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Integer numValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById3;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById3.setImportantForAccessibility(2);
        }
        if (C1648180ssn.LIZIZ()) {
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.jze)) != null) {
                layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById2.getLayoutParams();
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null && (numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getHeight())) != null) {
                    layoutParams.topMargin = C1621630sBy.LIZJ(layoutParams.height - numValueOf.intValue());
                }
                layoutParams.gravity = 80;
            }
        }
        if (window != null) {
            if (((InterfaceC1651560syF) C1644670sn8.LIZ().LIZLLL(InterfaceC1651560syF.class)).LIZ(isVertical(), this.mIsAnchor, DigHoleScreenUtil.LIZIZ(getContext(), isVertical(), this.mIsAnchor))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
            if (isVertical()) {
                window.setGravity(80);
            } else {
                window.setGravity(8388613);
            }
            window.setSoftInputMode(48);
            if (PadConfigUtils.LIZJ()) {
                setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0ssK
                    @Override // X.InterfaceC1461790o2A
                    public final /* synthetic */ boolean LIZ(int i) {
                        return true;
                    }

                    @Override // X.InterfaceC1461790o2A
                    public final boolean LIZIZ() {
                        return true;
                    }
                });
                return;
            }
            if (this.mIsNeedShowStatusBar) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL();
                window.setAttributes(attributes);
                if (getView() != null) {
                    View view = getView();
                    Intrinsics.checkNotNull(view);
                    if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        View view2 = getView();
                        Intrinsics.checkNotNull(view2);
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams.height = C1621630sBy.LJIL();
                        View view3 = getView();
                        Intrinsics.checkNotNull(view3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                    }
                }
            } else {
                window.setLayout(-1, -1);
                if (getView() != null) {
                    View view4 = getView();
                    Intrinsics.checkNotNull(view4);
                    if (view4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        View view5 = getView();
                        Intrinsics.checkNotNull(view5);
                        ViewGroup.LayoutParams layoutParams4 = view5.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        marginLayoutParams2.height = C1621630sBy.LJIIZILJ(getActivity());
                        View view6 = getView();
                        Intrinsics.checkNotNull(view6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, marginLayoutParams2);
                    }
                }
            }
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0sr6
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return !((Boolean) C1646450sq0.LJIIJ.getValue(null, C1646450sq0.LIZ[9])).booleanValue();
            }
        });
    }

    public final void updateBigScreenDialogSize(View view, View view2) {
        ViewGroup.LayoutParams layoutParams;
        float fLIZJ = C1646450sq0.LJIILL().LIZJ();
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight());
        view.setScaleX(fLIZJ);
        view.setScaleY(fLIZJ);
        if (C1646760sqV.LIZLLL()) {
            if (this.originDialogHeight <= 0) {
                this.originDialogHeight = view.getHeight();
            }
            if (this.originDialogHeight > 0 && view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = (int) (this.originDialogHeight * fLIZJ);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C1645030sni c1645030sni;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isLandscapeScaleEnable()) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIJJ("GiftDialogFragmentV3", this, -1);
        }
        super.onViewCreated(view, bundle);
        if (this.mContext instanceof FragmentActivity) {
            GiftScope giftScope = this.giftScope;
            Window window = null;
            if (giftScope != null && C21234017wV.LIZIZ(giftScope)) {
                LocateGiftInfo mLocateGiftInfo = this.mLocateGiftInfo;
                Bundle bundle2 = this.logExtra;
                Intrinsics.checkNotNullParameter(mLocateGiftInfo, "mLocateGiftInfo");
                GiftPanelScope.__ScopeImpl __scopeimpl = new GiftPanelScope.__ScopeImpl(giftScope);
                __scopeimpl.setLocateGiftInfo(mLocateGiftInfo);
                __scopeimpl.setGiftLogExtra(bundle2);
                __scopeimpl.__buildScope();
                this.giftPanelScope = __scopeimpl;
            }
            GiftPanelScope giftPanelScope = this.giftPanelScope;
            if (giftPanelScope != null) {
                Pair pairLIZ = C183P.LIZ(new ALambdaS863S0100000_32(giftPanelScope, 135));
                C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
                this.mDisposable.add((Disposable) pairLIZ.getSecond());
                c1627510sLS.getClass();
                C183Q.LIZ(C17ZK.j4, c1627510sLS);
                C21234017wV.LIZ(giftPanelScope);
                ScopeManager.LIZ.getClass();
                GiftLogService giftLogService = (GiftLogService) ScopeManager.LJFF(giftPanelScope, GiftLogService.class);
                if (giftLogService != null && (c1645030sni = giftLogService.f) != null) {
                    c1645030sni.LIZ = System.currentTimeMillis();
                }
                GiftPanelMetrics giftPanelMetrics = (GiftPanelMetrics) ScopeManager.LJFF(giftPanelScope, GiftPanelMetrics.class);
                if (giftPanelMetrics != null) {
                    Dialog dialog = getDialog();
                    if (dialog != null) {
                        window = dialog.getWindow();
                    }
                    giftPanelMetrics.LIZ(window);
                }
            }
            loadWidget(new C1642420sjV(this.giftPanelScope));
            onDialogFullyShowed();
            updateBigScreenDialogSize();
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        boolean zBooleanValue = ((Boolean) C1646440spz.LJJIIJ.getValue(null, C1646440spz.LIZ[27])).booleanValue();
        this.enablePerformanceMonitor = zBooleanValue;
        if (zBooleanValue) {
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).monitorPerformance("gift_panel_open");
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("");
            map.put("tag", StringBuilderCache.release(sb));
            ((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).onModuleStart("gift_panel", map);
        }
        boolean zIsClearScreenEnable = isClearScreenEnable();
        this.enableClearScreen = zIsClearScreenEnable;
        if (zIsClearScreenEnable) {
            ((InterfaceC1647820ssD) C658270Pl8.LIZ(InterfaceC1647820ssD.class)).enterCleanScreen(6);
        }
        this.mPanelOpenAt = System.currentTimeMillis();
        this.panelResumeAt = 0L;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            giftContextLIZIZ.il1().setValue(0L);
            giftContextLIZIZ.fl1().setValue(0L);
            giftContextLIZIZ.ol1().setValue(0L);
            ((InterfaceC1162304Zu) giftContextLIZIZ.P.LIZ(giftContextLIZIZ, GiftContext.p2[48])).setValue(Boolean.FALSE);
        }
        GiftDataStorageService giftDataStorageServiceLIZIZ = C1641900sif.LIZIZ();
        if (giftDataStorageServiceLIZIZ != null) {
            giftDataStorageServiceLIZIZ.q++;
            GiftContext giftContext = (GiftContext) giftDataStorageServiceLIZIZ.o.getValue();
            if (giftContext != null) {
                giftContext.L1++;
            }
        }
        super.show(manager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c26, viewGroup, false);
        if (C1646450sq0.LJIILIIL()) {
            GiftUserBehaviorPanel giftUserBehaviorPanel = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jzd);
            } else {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof GiftUserBehaviorPanel) {
                giftUserBehaviorPanel = (GiftUserBehaviorPanel) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            this.mBehaviorPanel = giftUserBehaviorPanel;
            if (giftUserBehaviorPanel != null) {
                giftUserBehaviorPanel.setTouchLisetner(new InterfaceC1069003zx() { // from class: X.0a2B
                    @Override // X.InterfaceC1069003zx
                    public final void LIZ(MotionEvent motionEvent, ViewGroup container) throws JSONException {
                        C923630a2A c923630a2A;
                        Intrinsics.checkNotNullParameter(container, "container");
                        GiftUserBehaviorComponent giftUserBehaviorComponent = this.LIZ.mBehaviorComponent;
                        giftUserBehaviorComponent.getClass();
                        if (motionEvent != null) {
                            System.nanoTime();
                            int action = motionEvent.getAction() & 255;
                            C923630a2A c923630a2ALIZ = null;
                            if (action != 0) {
                                if (action != 1) {
                                    if (action != 2) {
                                        if (action != 3) {
                                            if (action != 5) {
                                                if (action == 6) {
                                                    if (giftUserBehaviorComponent.LJ == motionEvent.getPointerId(motionEvent.getActionIndex())) {
                                                        C923630a2A c923630a2A2 = giftUserBehaviorComponent.LIZ;
                                                        if (c923630a2A2 != null) {
                                                            c923630a2A2.LJ(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 0);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    if (giftUserBehaviorComponent.LJFF == motionEvent.getPointerId(motionEvent.getActionIndex())) {
                                                        C923630a2A c923630a2A3 = giftUserBehaviorComponent.LIZ;
                                                        if (c923630a2A3 == null) {
                                                            return;
                                                        }
                                                        c923630a2A3.LJ(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 1);
                                                        return;
                                                    }
                                                    if (giftUserBehaviorComponent.LJI != motionEvent.getPointerId(motionEvent.getActionIndex()) || (c923630a2A = giftUserBehaviorComponent.LIZ) == null) {
                                                        return;
                                                    }
                                                    c923630a2A.LJ(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 2);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (giftUserBehaviorComponent.LJFF == 0) {
                                                giftUserBehaviorComponent.LJFF = motionEvent.getPointerId(motionEvent.getActionIndex());
                                                C923630a2A c923630a2A4 = giftUserBehaviorComponent.LIZ;
                                                if (c923630a2A4 == null) {
                                                    return;
                                                }
                                                c923630a2A4.LIZLLL(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 1);
                                                return;
                                            }
                                            if (giftUserBehaviorComponent.LJI != 0) {
                                                return;
                                            }
                                            giftUserBehaviorComponent.LJI = motionEvent.getPointerId(motionEvent.getActionIndex());
                                            C923630a2A c923630a2A5 = giftUserBehaviorComponent.LIZ;
                                            if (c923630a2A5 == null) {
                                                return;
                                            }
                                            c923630a2A5.LIZLLL(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 2);
                                            return;
                                        }
                                    } else {
                                        if (giftUserBehaviorComponent.LIZ == null) {
                                            C923610a28 c923610a28 = giftUserBehaviorComponent.LIZIZ;
                                            if (c923610a28 != null) {
                                                c923630a2ALIZ = c923610a28.LIZ(motionEvent, giftUserBehaviorComponent.LIZJ, giftUserBehaviorComponent.LIZLLL, container.getWidth(), container.getHeight(), giftUserBehaviorComponent.LJIIJ);
                                            }
                                            giftUserBehaviorComponent.LIZ = c923630a2ALIZ;
                                        }
                                        C923630a2A c923630a2A6 = giftUserBehaviorComponent.LIZ;
                                        if (c923630a2A6 == null) {
                                            return;
                                        }
                                        c923630a2A6.LIZJ(motionEvent);
                                        return;
                                    }
                                }
                                C923630a2A c923630a2A7 = giftUserBehaviorComponent.LIZ;
                                if (c923630a2A7 != null) {
                                    c923630a2A7.LIZIZ(motionEvent);
                                }
                                System.currentTimeMillis();
                                giftUserBehaviorComponent.LIZ = null;
                                giftUserBehaviorComponent.LJ = 0;
                                giftUserBehaviorComponent.LJFF = 0;
                                giftUserBehaviorComponent.LJI = 0;
                                return;
                            }
                            if (giftUserBehaviorComponent.LIZ == null) {
                                C923610a28 c923610a282 = giftUserBehaviorComponent.LIZIZ;
                                if (c923610a282 != null) {
                                    c923630a2ALIZ = c923610a282.LIZ(motionEvent, giftUserBehaviorComponent.LIZJ, giftUserBehaviorComponent.LIZLLL, container.getWidth(), container.getHeight(), giftUserBehaviorComponent.LJIIJ);
                                }
                                giftUserBehaviorComponent.LIZ = c923630a2ALIZ;
                            }
                            giftUserBehaviorComponent.LJ = motionEvent.getPointerId(0);
                        }
                    }
                });
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
