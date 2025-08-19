package com.bytedance.android.livesdk.chatroom.replay.dialog;

import X.AbstractC1711206gF;
import X.C1679406b7;
import X.C1711106gE;
import X.C1735806kD;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.replay.widget.ReplayReplayListWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPlayListPortraitDialog extends ReplayAdaptiveDialogFragment {
    public static final C1679406b7 Companion = new Object() { // from class: X.06b7
    };
    public DataCenter dataCenter;
    public final Lazy widgetManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 124));
    public final Lazy uiState$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(111));
    public final Lazy widget$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 123));

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment
    public DataCenter getDataCenter() {
        return this.dataCenter;
    }

    private final C1735806kD getUiState() {
        return (C1735806kD) this.uiState$delegate.getValue();
    }

    private final ReplayReplayListWidget getWidget() {
        return (ReplayReplayListWidget) this.widget$delegate.getValue();
    }

    private final RecyclableWidgetManager getWidgetManager() {
        return (RecyclableWidgetManager) this.widgetManager$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment
    public String getDialogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayToolbarPlayListLandscapeFragment[");
        sb.append(hashCode());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment, com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        if (abstractC1711206gFLIZ.LJII() && window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            window.setDimAmount(C1711106gE.LJ);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1c8_res_0x7f0ab240);
        getWidgetManager().setDataCenter(this.dataCenter);
        getWidgetManager().load(viewGroup, (Widget) getWidget(), false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1c7_res_0x7f0ab23f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 570));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 571));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getUiState().LJIIZILJ(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
