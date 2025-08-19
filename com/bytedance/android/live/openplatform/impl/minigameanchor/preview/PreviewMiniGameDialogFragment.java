package com.bytedance.android.live.openplatform.impl.minigameanchor.preview;

import X.C0XNL;
import X.C1467710oBi;
import X.C1469280oEF;
import X.C297850BfA;
import X.InterfaceC1468110oCM;
import X.InterfaceC212643183i;
import Y.ACListenerS554S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewMiniGameDialogFragment extends LiveDialogFragment implements View.OnClickListener {
    public static final C1467710oBi Companion = new Object() { // from class: X.0oBi
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public OpenPlatformMgInfoModel entranceInfo;
    public InterfaceC1468110oCM miniGameAnchorService;
    public OpenPlatformContext openPlatformContext;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/minigameanchor/preview/PreviewMiniGameDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PreviewMiniGameDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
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

    private final void initData() {
        OpenPlatformContext openPlatformContextLIZ;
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
        if (openPlatformContextLIZ != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            anchorMiniGameAppLogContextService.reportPreviewMgAppLog("livesdk_takepage_mg_landingpage_show", map);
        }
    }

    private final void showExitMountDialog() {
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = false;
        c297850BfA.LJIIJJI = false;
        builder.LJI(R.string.__res_0x7f11a8c7);
        builder.LJFF(R.string.__res_0x7f11a8c4);
        builder.LIZIZ(0, R.string.__res_0x7f11a8c5, new ACListenerS554S0100000_30(this, 68));
        builder.LIZIZ(1, R.string.__res_0x7f11a8c3, new ACListenerS554S0100000_30(this, 69));
        builder.LIZLLL(0, true);
        builder.LJII();
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            anchorMiniGameAppLogContextService.reportPreviewMgAppLog("livesdk_takepage_mg_remove_pop_show", map);
        }
    }

    private final void initView() {
        String taskSource;
        Context context;
        int i;
        String string;
        String appName;
        String appIcon;
        String string2;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.dxi);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.h1t);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, this);
        }
        OpenPlatformMgInfoModel openPlatformMgInfoModel = this.entranceInfo;
        String gameSummary = null;
        if (openPlatformMgInfoModel != null) {
            taskSource = openPlatformMgInfoModel.getTaskSource();
        } else {
            taskSource = null;
        }
        if (Intrinsics.areEqual(taskSource, "star")) {
            context = getContext();
            if (context != null) {
                i = R.string.__res_0x7f11a8d5;
                string = context.getString(i);
            }
            string = null;
        } else {
            context = getContext();
            if (context != null) {
                i = R.string.__res_0x7f11a8d4;
                string = context.getString(i);
            }
            string = null;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.z1y);
        if (textView != null) {
            Context context2 = getContext();
            if (context2 != null) {
                string2 = context2.getString(R.string.__res_0x7f11a8d3, string);
            } else {
                string2 = null;
            }
            textView.setText(string2);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.jru);
        if (simpleDraweeView != null) {
            OpenPlatformMgInfoModel openPlatformMgInfoModel2 = this.entranceInfo;
            if (openPlatformMgInfoModel2 != null) {
                appIcon = openPlatformMgInfoModel2.getAppIcon();
            } else {
                appIcon = null;
            }
            simpleDraweeView.setImageURI(appIcon);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.jrw);
        if (textView2 != null) {
            OpenPlatformMgInfoModel openPlatformMgInfoModel3 = this.entranceInfo;
            if (openPlatformMgInfoModel3 != null) {
                appName = openPlatformMgInfoModel3.getAppName();
            } else {
                appName = null;
            }
            textView2.setText(appName);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.jr3);
        if (textView3 != null) {
            OpenPlatformMgInfoModel openPlatformMgInfoModel4 = this.entranceInfo;
            if (openPlatformMgInfoModel4 != null) {
                gameSummary = openPlatformMgInfoModel4.getGameSummary();
            }
            textView3.setText(gameSummary);
        }
    }

    public final void setMiniGameAnchorService(InterfaceC1468110oCM interfaceC1468110oCM) {
        this.miniGameAnchorService = interfaceC1468110oCM;
    }

    @JvmStatic
    public static final PreviewMiniGameDialogFragment newInstance(OpenPlatformMgInfoModel openPlatformMgInfoModel) {
        Companion.getClass();
        PreviewMiniGameDialogFragment previewMiniGameDialogFragment = new PreviewMiniGameDialogFragment();
        previewMiniGameDialogFragment.entranceInfo = openPlatformMgInfoModel;
        return previewMiniGameDialogFragment;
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
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getAttributes().windowAnimations = R.style.__res_0x7f120ba7;
        }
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
            liveBottomSheetDialog.setLiveBottomSheetOutsideListener(new InterfaceC212643183i() { // from class: X.0oBb
                @Override // X.InterfaceC212643183i
                public final void LIZ(boolean z) {
                    OpenPlatformContext openPlatformContext;
                    if (z && (openPlatformContext = this.LIZ.openPlatformContext) != null) {
                        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
                        HashMap<String, String> map = new HashMap<>();
                        map.put("screen_split_rate", "0.3");
                        map.put("click_type", "others");
                        anchorMiniGameAppLogContextService.reportPreviewMgAppLog("livesdk_takepage_mg_landingpage_click", map);
                    }
                }
            });
            return liveBottomSheetDialog;
        }
        return super.onCreateDialog(bundle);
    }

    public void com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.dxi) {
                dismissAllowingStateLoss();
                OpenPlatformContext openPlatformContext = this.openPlatformContext;
                if (openPlatformContext != null) {
                    AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
                    HashMap<String, String> map = new HashMap<>();
                    map.put("screen_split_rate", "0.3");
                    map.put("click_type", "close");
                    anchorMiniGameAppLogContextService.reportPreviewMgAppLog("livesdk_takepage_mg_landingpage_click", map);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != R.id.h1t) {
                return;
            }
            showExitMountDialog();
            OpenPlatformContext openPlatformContext2 = this.openPlatformContext;
            if (openPlatformContext2 == null) {
                return;
            }
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService2 = (AnchorMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("screen_split_rate", "0.3");
            map2.put("click_type", "remove");
            anchorMiniGameAppLogContextService2.reportPreviewMgAppLog("livesdk_takepage_mg_landingpage_click", map2);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
    }

    public static void com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PreviewMiniGameDialogFragment previewMiniGameDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(previewMiniGameDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, previewMiniGameDialogFragment.getClass().getName());
            com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(previewMiniGameDialogFragment, view);
        }
    }

    public static void com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PreviewMiniGameDialogFragment previewMiniGameDialogFragment, View view) {
        String simpleName;
        previewMiniGameDialogFragment.com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(previewMiniGameDialogFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min61.pre2.PreviewMiniGameDialogFragment", "com_bytedance_android_live_openplatform_impl_minigameanchor_preview_PreviewMiniGameDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d403a, viewGroup, false);
    }
}
