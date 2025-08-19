package com.bytedance.android.live.openplatform.impl.minigameanchor.panel;

import X.C0XNL;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1468070oCI;
import X.C1468080oCJ;
import X.C1468100oCL;
import X.C1469280oEF;
import X.C1484260ocP;
import X.C1635900sYz;
import X.C17R1;
import X.C21071617Rf;
import X.C297850BfA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1468110oCM;
import X.InterfaceC1476180oPN;
import X.InterfaceC1616790s4A;
import X.InterfaceC212643183i;
import Y.ACListenerS554S0100000_30;
import Y.AObjectS157S0100000_19;
import Y.AObjectS167S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.panel.MiniGameFeaturePanelDialog;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniGameFeaturePanelDialog extends LiveDialogFragment implements View.OnClickListener, Observer<KVData> {
    public static final C1468100oCL Companion = new Object() { // from class: X.0oCL
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public OpenPlatformMgInfoModel entranceInfo;
    public C1468070oCI featurePanelViewModel;
    public InterfaceC1468110oCM miniGameAnchorService;
    public OpenPlatformContext openPlatformContext;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final InterfaceC1468110oCM getMiniGameAnchorService() {
        return this.miniGameAnchorService;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public MiniGameFeaturePanelDialog() {
        OpenPlatformMgInfoModel value;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        C1461850o2G.o.getClass();
        C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
        if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null) {
            value = interfaceC1162704ZyEl1.getValue();
        } else {
            value = null;
        }
        this.entranceInfo = value;
    }

    private final void initView() {
        String appName;
        String appIcon;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.dxi);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.h1t);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.yq__res_0x7f0aa184);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, this);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.p8h);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, this);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.jru);
        String gameSummary = null;
        if (simpleDraweeView != null) {
            OpenPlatformMgInfoModel openPlatformMgInfoModel = this.entranceInfo;
            if (openPlatformMgInfoModel != null) {
                appIcon = openPlatformMgInfoModel.getAppIcon();
            } else {
                appIcon = null;
            }
            simpleDraweeView.setImageURI(appIcon);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.jrw);
        if (textView != null) {
            OpenPlatformMgInfoModel openPlatformMgInfoModel2 = this.entranceInfo;
            if (openPlatformMgInfoModel2 != null) {
                appName = openPlatformMgInfoModel2.getAppName();
            } else {
                appName = null;
            }
            textView.setText(appName);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.jr3);
        if (textView2 != null) {
            OpenPlatformMgInfoModel openPlatformMgInfoModel3 = this.entranceInfo;
            if (openPlatformMgInfoModel3 != null) {
                gameSummary = openPlatformMgInfoModel3.getGameSummary();
            }
            textView2.setText(gameSummary);
        }
    }

    private final void initViewModel() {
        OpenPlatformContext openPlatformContextLIZ;
        C1468070oCI c1468070oCI;
        OpenPlatformMgAnchorServiceImpl.Companion.getClass();
        C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformMgAnchorServiceImpl.diComponent;
        c1469280oEF.getClass();
        setMiniGameAnchorService(c1469280oEF.LIZ.LJ.get());
        InterfaceC1468110oCM interfaceC1468110oCM = this.miniGameAnchorService;
        if (interfaceC1468110oCM != null) {
            openPlatformContextLIZ = interfaceC1468110oCM.LIZ();
        } else {
            openPlatformContextLIZ = null;
        }
        this.openPlatformContext = openPlatformContextLIZ;
        if (this.featurePanelViewModel == null) {
            if (getActivity() != null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c1468070oCI = (C1468070oCI) ViewModelProviders.of(activity).get(C1468070oCI.class);
            } else {
                c1468070oCI = (C1468070oCI) ViewModelProviders.of(this).get(C1468070oCI.class);
            }
            this.featurePanelViewModel = c1468070oCI;
        }
    }

    private final void showExitMountDialog() {
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LJI(R.string.__res_0x7f11a8c7);
        builder.LJFF(R.string.__res_0x7f11a8ca);
        builder.LIZIZ(0, R.string.__res_0x7f11a8c5, new ACListenerS554S0100000_30(this, 66));
        builder.LIZIZ(1, R.string.__res_0x7f11a8c3, new ACListenerS554S0100000_30(this, 67));
        builder.LIZLLL(0, true);
        builder.LJII();
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_remove_pop_show", map);
        }
    }

    private final void initLiveDataObserver() {
        boolean zAreEqual;
        MutableLiveData mutableLiveData;
        C1468070oCI c1468070oCI;
        DataCenter dataCenter;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        C1468070oCI c1468070oCI2 = this.featurePanelViewModel;
        if (c1468070oCI2 != null && (mutableLiveData6 = c1468070oCI2.b) != null) {
            mutableLiveData6.observe(this, new AObjectS157S0100000_19(this, 0));
        }
        C1468070oCI c1468070oCI3 = this.featurePanelViewModel;
        if (c1468070oCI3 != null && (mutableLiveData5 = c1468070oCI3.d) != null) {
            mutableLiveData5.observe(this, new AObjectS157S0100000_19(this, 1));
        }
        C1468070oCI c1468070oCI4 = this.featurePanelViewModel;
        if (c1468070oCI4 != null && (mutableLiveData4 = c1468070oCI4.j) != null) {
            mutableLiveData4.observe(this, new AObjectS167S0100000_30(this, 66));
        }
        C1468070oCI c1468070oCI5 = this.featurePanelViewModel;
        if (c1468070oCI5 != null && (mutableLiveData3 = c1468070oCI5.f) != null) {
            mutableLiveData3.observe(this, new AObjectS167S0100000_30(this, 67));
        }
        C1468070oCI c1468070oCI6 = this.featurePanelViewModel;
        if (c1468070oCI6 != null && (mutableLiveData2 = c1468070oCI6.h) != null) {
            mutableLiveData2.observe(this, new AObjectS167S0100000_30(this, 68));
        }
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        if (openPlatformContext != null && (dataCenter = openPlatformContext.c) != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", this);
        }
        OpenPlatformContext openPlatformContext2 = this.openPlatformContext;
        if (openPlatformContext2 != null && (c1468070oCI = this.featurePanelViewModel) != null) {
            c1468070oCI.k = openPlatformContext2;
            c1468070oCI.l = (AnchorExplainCardContextService) openPlatformContext2.LIZIZ(AnchorExplainCardContextService.class);
            c1468070oCI.a.postValue(Boolean.TRUE);
            MutableLiveData<Boolean> mutableLiveData7 = c1468070oCI.c;
            AnchorExplainCardContextService anchorExplainCardContextService = c1468070oCI.l;
            OpenPlatformContext openPlatformContext3 = null;
            if (anchorExplainCardContextService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardService");
                anchorExplainCardContextService = null;
            }
            mutableLiveData7.postValue(Boolean.valueOf(anchorExplainCardContextService.b));
            long jCurrentTimeMillis = System.currentTimeMillis();
            OpenPlatformContext openPlatformContext4 = c1468070oCI.k;
            if (openPlatformContext4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openPlatformContext");
                openPlatformContext4 = null;
            }
            ((LiveMgMountContextService) openPlatformContext4.LIZIZ(LiveMgMountContextService.class)).LJII(new ALambdaS56S0100100_30(c1468070oCI, jCurrentTimeMillis, 26), new ALambdaS56S0100100_30(jCurrentTimeMillis, c1468070oCI, 27));
            OpenPlatformContext openPlatformContext5 = c1468070oCI.k;
            if (openPlatformContext5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openPlatformContext");
            } else {
                openPlatformContext3 = openPlatformContext5;
            }
            ((LiveMgMountContextService) openPlatformContext3.LIZIZ(LiveMgMountContextService.class)).LJIILIIL(new ALambdaS914S0100000_30(c1468070oCI, 968), AFLambdaS388S0000000_30.get$arr$(236));
        }
        OpenPlatformContext openPlatformContext6 = this.openPlatformContext;
        if (openPlatformContext6 != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext6.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            C1468070oCI c1468070oCI7 = this.featurePanelViewModel;
            if (c1468070oCI7 != null && (mutableLiveData = c1468070oCI7.d) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                map.put("landingpage_type", "explain");
            } else {
                map.put("landingpage_type", "unexplained");
            }
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_show", map);
        }
    }

    public final void setMiniGameAnchorService(InterfaceC1468110oCM interfaceC1468110oCM) {
        this.miniGameAnchorService = interfaceC1468110oCM;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c2d);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData == null) {
            return;
        }
        String key = kVData.getKey();
        if (key.hashCode() == -1677062600 && key.equals("cmd_anchor_broadcast_end")) {
            dismissAllowingStateLoss();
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            LiveBottomSheetDialog liveBottomSheetDialog = new LiveBottomSheetDialog(context, getTheme());
            Window window = liveBottomSheetDialog.getWindow();
            if (window != null) {
                window.setGravity(80);
            }
            Window window2 = liveBottomSheetDialog.getWindow();
            if (window2 != null) {
                window2.setDimAmount(0.0f);
            }
            liveBottomSheetDialog.setCanceledOnTouchOutside(true);
            liveBottomSheetDialog.setNeedHookBottomSheetInterceptEvent(true);
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0oCH
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    OpenPlatformContext openPlatformContext;
                    boolean zAreEqual;
                    MutableLiveData mutableLiveData;
                    if (z && (openPlatformContext = this.LIZ.openPlatformContext) != null) {
                        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
                        HashMap<String, String> map = new HashMap<>();
                        MiniGameFeaturePanelDialog miniGameFeaturePanelDialog = this.LIZ;
                        map.put("screen_split_rate", "0.3");
                        map.put("click_type", "others");
                        C1468070oCI c1468070oCI = miniGameFeaturePanelDialog.featurePanelViewModel;
                        if (c1468070oCI != null && (mutableLiveData = c1468070oCI.d) != null) {
                            zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            map.put("landingpage_type", "explain");
                        } else {
                            map.put("landingpage_type", "unexplained");
                        }
                        anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_click", map);
                    }
                }
            });
            return liveBottomSheetDialog;
        }
        return super.onCreateDialog(bundle);
    }

    public final String getCountString(long j) {
        long j2 = 1000;
        if (j < j2) {
            return String.valueOf(j);
        }
        long j3 = 10000;
        if (j < j3) {
            StringBuilder sb = new StringBuilder(String.valueOf(j));
            sb.insert(1, Constants.ACCEPT_TIME_SEPARATOR_SP);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (j % j3 < j2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((int) (j / j3));
            sb2.append('w');
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb3.append(str);
        sb3.append('w');
        return StringBuilderCache.release(sb3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        C1468080oCJ c1468080oCJ;
        String strLIZIZ;
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH0;
        InterfaceC1476180oPN value;
        LotteryState state;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AGj0;
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value2;
        String taskId;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        Boolean boolValueOf = null;
        AnchorExplainCardContextService anchorExplainCardContextService = null;
        AnchorExplainCardContextService anchorExplainCardContextService2 = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        boolean zAreEqual = false;
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.dxi) {
                dismissAllowingStateLoss();
                OpenPlatformContext openPlatformContext = this.openPlatformContext;
                if (openPlatformContext != null) {
                    AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("screen_split_rate", "0.3");
                    map.put("click_type", "close");
                    C1468070oCI c1468070oCI = this.featurePanelViewModel;
                    if (c1468070oCI != null && (mutableLiveData5 = c1468070oCI.d) != null && Intrinsics.areEqual(mutableLiveData5.getValue(), Boolean.TRUE)) {
                        map.put("landingpage_type", "explain");
                    } else {
                        map.put("landingpage_type", "unexplained");
                    }
                    anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_click", map);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == R.id.h1t) {
                showExitMountDialog();
                OpenPlatformContext openPlatformContext2 = this.openPlatformContext;
                if (openPlatformContext2 == null) {
                    return;
                }
                AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService2 = (AnchorMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AnchorMiniGameAppLogContextService.class);
                HashMap<String, String> map2 = new HashMap<>();
                map2.put("screen_split_rate", "0.3");
                map2.put("click_type", "remove");
                C1468070oCI c1468070oCI2 = this.featurePanelViewModel;
                if (c1468070oCI2 != null && (mutableLiveData4 = c1468070oCI2.d) != null && Intrinsics.areEqual(mutableLiveData4.getValue(), Boolean.TRUE)) {
                    map2.put("landingpage_type", "explain");
                } else {
                    map2.put("landingpage_type", "unexplained");
                }
                anchorMiniGameAppLogContextService2.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_click", map2);
                return;
            }
            if (numValueOf.intValue() == R.id.yq__res_0x7f0aa184) {
                C1468070oCI c1468070oCI3 = this.featurePanelViewModel;
                if (c1468070oCI3 != null && (mutableLiveData3 = c1468070oCI3.d) != null) {
                    zAreEqual = Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE);
                }
                if (zAreEqual) {
                    C1468070oCI c1468070oCI4 = this.featurePanelViewModel;
                    if (c1468070oCI4 != null) {
                        AnchorExplainCardContextService anchorExplainCardContextService3 = c1468070oCI4.l;
                        if (anchorExplainCardContextService3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("explainCardService");
                        } else {
                            anchorExplainCardContextService = anchorExplainCardContextService3;
                        }
                        anchorExplainCardContextService.LJI(new ALambdaS914S0100000_30(c1468070oCI4, 966));
                    }
                    OpenPlatformContext openPlatformContext3 = this.openPlatformContext;
                    if (openPlatformContext3 == null) {
                        return;
                    }
                    AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService3 = (AnchorMiniGameAppLogContextService) openPlatformContext3.LIZIZ(AnchorMiniGameAppLogContextService.class);
                    HashMap<String, String> map3 = new HashMap<>();
                    map3.put("screen_split_rate", "0.3");
                    map3.put("click_type", "live_card");
                    map3.put("landingpage_type", "explain");
                    anchorMiniGameAppLogContextService3.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_click", map3);
                    return;
                }
                C1468070oCI c1468070oCI5 = this.featurePanelViewModel;
                if (c1468070oCI5 != null) {
                    C1461850o2G.o.getClass();
                    C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null && (value2 = interfaceC1162704ZyEl1.getValue()) != null && (taskId = value2.getTaskId()) != null) {
                        AnchorExplainCardContextService anchorExplainCardContextService4 = c1468070oCI5.l;
                        if (anchorExplainCardContextService4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("explainCardService");
                        } else {
                            anchorExplainCardContextService2 = anchorExplainCardContextService4;
                        }
                        anchorExplainCardContextService2.LJII(taskId, new ALambdaS914S0100000_30(c1468070oCI5, 969));
                    }
                }
                OpenPlatformContext openPlatformContext4 = this.openPlatformContext;
                if (openPlatformContext4 == null) {
                    return;
                }
                AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService4 = (AnchorMiniGameAppLogContextService) openPlatformContext4.LIZIZ(AnchorMiniGameAppLogContextService.class);
                HashMap<String, String> map4 = new HashMap<>();
                map4.put("screen_split_rate", "0.3");
                map4.put("click_type", "live_card");
                map4.put("landingpage_type", "unexplained");
                anchorMiniGameAppLogContextService4.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_click", map4);
                return;
            }
            if (numValueOf.intValue() != R.id.p8h) {
                return;
            }
            C1468070oCI c1468070oCI6 = this.featurePanelViewModel;
            if (c1468070oCI6 != null && (mutableLiveData2 = c1468070oCI6.j) != null && (c1468080oCJ = (C1468080oCJ) mutableLiveData2.getValue()) != null && (strLIZIZ = c1468080oCJ.LIZIZ()) != null) {
                C17R1 c17r1LJFF = C1635900sYz.LJFF();
                if (c17r1LJFF != null && (interfaceC1162704ZyVH0 = c17r1LJFF.VH0()) != null && (value = interfaceC1162704ZyVH0.getValue()) != null && (state = value.getState()) != null && !C21071617Rf.LIZIZ(state)) {
                    C17R1 c17r1LJFF2 = C1635900sYz.LJFF();
                    if (c17r1LJFF2 != null && (interfaceC1616790s4AGj0 = c17r1LJFF2.gj0()) != null) {
                        interfaceC1616790s4AGj0.LIZ(Unit.INSTANCE);
                    }
                } else {
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null) {
                        boolValueOf = Boolean.valueOf(liveService.handleSchema(getContext(), Uri.parse(strLIZIZ)));
                    }
                    if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        C1484260ocP.LIZLLL("MiniGameFeaturePanelDialog", "open minigame lottery failed", false);
                    }
                }
                dismissAllowingStateLoss();
            }
            OpenPlatformContext openPlatformContext5 = this.openPlatformContext;
            if (openPlatformContext5 == null) {
                return;
            }
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService5 = (AnchorMiniGameAppLogContextService) openPlatformContext5.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map5 = new HashMap<>();
            map5.put("screen_split_rate", "0.3");
            map5.put("click_type", "lottery");
            C1468070oCI c1468070oCI7 = this.featurePanelViewModel;
            if (c1468070oCI7 != null && (mutableLiveData = c1468070oCI7.d) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                map5.put("landingpage_type", "explain");
            } else {
                map5.put("landingpage_type", "unexplained");
            }
            anchorMiniGameAppLogContextService5.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_click", map5);
        }
    }

    public static void com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(MiniGameFeaturePanelDialog miniGameFeaturePanelDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(miniGameFeaturePanelDialog, view);
        } else {
            OperateMonitor.onClick(view, miniGameFeaturePanelDialog.getClass().getName());
            com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(miniGameFeaturePanelDialog, view);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initViewModel();
        initLiveDataObserver();
    }

    public static void com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(MiniGameFeaturePanelDialog miniGameFeaturePanelDialog, View view) {
        String simpleName;
        miniGameFeaturePanelDialog.com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(miniGameFeaturePanelDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.pa.MiniGameFeaturePanelDialog", "com_bytedance_android_live_openplatform_impl_minigameanchor_panel_MiniGameFeaturePanelDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ffc, viewGroup, false);
    }
}
