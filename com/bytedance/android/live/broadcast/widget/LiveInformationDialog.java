package com.bytedance.android.live.broadcast.widget;

import X.C1254704oo;
import X.C1420840my7;
import X.C1441510nVS;
import X.C1442100nWP;
import X.C1442790nXW;
import X.C1442810nXY;
import X.C187O;
import X.C2359291HGy;
import X.InterfaceC1485280oe3;
import X.InterfaceC945170aau;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveInformationDialog extends LiveDialogFragment implements InterfaceC945170aau {
    public static final C1442100nWP Companion = new Object() { // from class: X.0nWP
    };
    public PreviewWidgetContext dataContext;
    public View mBackArrow;
    public boolean mStatusActive;
    public boolean mStatusViewValid;
    public C1442790nXW previewLiveInfoCoverPickerWidget;
    public PreviewLiveInfoLocationWidget previewLiveInfoLocationWidget;
    public C1254704oo previewLiveInfoSelectTitleWidget;
    public RecyclableWidgetManager subWidgetManager;
    public boolean mStatusDestroyed = true;
    public final Lazy previewLiveInfoAddPoiWidget$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(184));
    public final Lazy previewLiveInfoGameCategoryWidget$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(185));

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_live_broadcast_widget_LiveInformationDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    public boolean isActiveforCover() {
        return this.mStatusActive;
    }

    public boolean isDestroyedforCover() {
        return this.mStatusDestroyed;
    }

    @Override // X.InterfaceC945170aau
    public boolean isViewValidforCover() {
        return this.mStatusViewValid;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mStatusViewValid = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.mStatusActive = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.mStatusActive = true;
    }

    private final C1420840my7 getPreviewLiveInfoAddPoiWidget() {
        return (C1420840my7) this.previewLiveInfoAddPoiWidget$delegate.getValue();
    }

    private final C1442810nXY getPreviewLiveInfoGameCategoryWidget() {
        return (C1442810nXY) this.previewLiveInfoGameCategoryWidget$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mStatusViewValid = false;
        this.mStatusDestroyed = true;
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        this.mStatusActive = false;
        this.mStatusViewValid = false;
        this.mStatusDestroyed = false;
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(32);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        IUser currentUser;
        C1442790nXW c1442790nXW;
        PreviewLiveInfoLocationWidget previewLiveInfoLocationWidget;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mStatusViewValid = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o6z);
        this.mBackArrow = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 248));
        }
        RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, view);
        this.subWidgetManager = recyclableWidgetManagerGV;
        recyclableWidgetManagerGV.c = C187O.LIZJ();
        RecyclableWidgetManager recyclableWidgetManager = this.subWidgetManager;
        PreviewWidgetContext previewWidgetContext = this.dataContext;
        if (recyclableWidgetManager != null && previewWidgetContext != null) {
            recyclableWidgetManager.setWidgetConfigHandler(new C1441510nVS(previewWidgetContext, null));
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (currentUser instanceof User) {
            User user = (User) currentUser;
            if (user.getPoiInfo() != null && user.getPoiInfo().isPoiPermission() && user.getSecret() != 1) {
                RecyclableWidgetManager recyclableWidgetManager2 = this.subWidgetManager;
                if (recyclableWidgetManager2 != null) {
                    recyclableWidgetManager2.load(R.id.o64, getPreviewLiveInfoAddPoiWidget());
                }
                C1420840my7 previewLiveInfoAddPoiWidget = getPreviewLiveInfoAddPoiWidget();
                String idString = user.getIdString();
                Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
                previewLiveInfoAddPoiWidget.getClass();
                HashMap map = new HashMap();
                map.put("anchor_id", idString);
                map.put("event_page", "live_take_entrance");
                C2359291HGy.LIZLLL().sendLog("livesdk_poi_icon_show", map, new Object[0]);
            } else {
                RecyclableWidgetManager recyclableWidgetManager3 = this.subWidgetManager;
                if (recyclableWidgetManager3 != null) {
                    previewLiveInfoLocationWidget = (PreviewLiveInfoLocationWidget) recyclableWidgetManager3.wV(R.id.o65, PreviewLiveInfoLocationWidget.class, false, null);
                } else {
                    previewLiveInfoLocationWidget = null;
                }
                this.previewLiveInfoLocationWidget = previewLiveInfoLocationWidget;
            }
        }
        RecyclableWidgetManager recyclableWidgetManager4 = this.subWidgetManager;
        if (recyclableWidgetManager4 != null) {
            c1442790nXW = (C1442790nXW) recyclableWidgetManager4.wV(R.id.o61, C1442790nXW.class, false, new LiveInformationDialog[]{this});
        } else {
            c1442790nXW = null;
        }
        this.previewLiveInfoCoverPickerWidget = c1442790nXW;
        RecyclableWidgetManager recyclableWidgetManager5 = this.subWidgetManager;
        if (recyclableWidgetManager5 != null) {
            this.previewLiveInfoSelectTitleWidget = (C1254704oo) recyclableWidgetManager5.wV(R.id.o67, C1254704oo.class, false, null);
            PreviewWidgetContext previewWidgetContext2 = this.dataContext;
            if (previewWidgetContext2 != null && previewWidgetContext2.gl1().getValue() == LiveMode.SCREEN_RECORD) {
                recyclableWidgetManager5.load(R.id.o62, getPreviewLiveInfoGameCategoryWidget());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 65));
    }

    public void com_bytedance_android_live_broadcast_widget_LiveInformationDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C1442790nXW c1442790nXW = this.previewLiveInfoCoverPickerWidget;
        if (c1442790nXW != null) {
            c1442790nXW.onActivityResult(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d388e, viewGroup, false);
    }
}
