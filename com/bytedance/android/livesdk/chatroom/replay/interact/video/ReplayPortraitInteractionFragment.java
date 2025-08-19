package com.bytedance.android.livesdk.chatroom.replay.interact.video;

import X.C06YM;
import X.C1456850nuC;
import X.C1525005rJ;
import X.C1621630sBy;
import X.C1704406f9;
import X.C1704906fE;
import X.C1705606fL;
import X.C1705806fN;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1564405xf;
import X.InterfaceC1669606Yx;
import X.InterfaceC1705406fJ;
import Y.ACListenerS532S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerLog;
import com.bytedance.android.livesdk.chatroom.replay.descriptor.schedule.ReplayDescriptorScheduleList;
import com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayPortraitInteractionFragment extends ReplayAbsInteractionFragment {
    public C1705806fN loadScheduler;
    public RoomCenterDialog magicWindowTip;

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/interact/video/ReplayPortraitInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReplayPortraitInteractionFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, X.InterfaceC1774706qU
    public void showViews() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment, X.InterfaceC1774706qU
    public void hideViews() {
        super.hideViews();
        InterfaceC1564405xf mLayerManager = getMLayerManager();
        if (mLayerManager != null) {
            mLayerManager.release();
        }
    }

    private final void showMagicWindowTip() {
        View view;
        if (PadConfigUtils.LIZIZ() && (view = getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06fI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context;
                    RoomCenterDialog roomCenterDialog = this.a.magicWindowTip;
                    if (roomCenterDialog != null) {
                        roomCenterDialog.dismiss();
                    }
                    ReplayPortraitInteractionFragment replayPortraitInteractionFragment = this.a;
                    if (replayPortraitInteractionFragment.magicWindowTip == null) {
                        View view2 = replayPortraitInteractionFragment.getView();
                        if (view2 != null) {
                            context = view2.getContext();
                        } else {
                            context = null;
                        }
                        replayPortraitInteractionFragment.magicWindowTip = replayPortraitInteractionFragment.createMagicWindowTip(context);
                    }
                    RoomCenterDialog roomCenterDialog2 = this.a.magicWindowTip;
                    if (roomCenterDialog2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(roomCenterDialog2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void applyData() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtVl1 = replayDataContextLIZIZ.vl1()) != null) {
            interfaceC1162204ZtVl1.setValue(Boolean.TRUE);
        }
    }

    public final InterfaceC1705406fJ getRenderStartMessageOpt() {
        InterfaceC1162704Zy<InterfaceC1705406fJ> interfaceC1162704ZyHl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162704ZyHl1 = replayDataContextLIZIZ.hl1()) != null) {
            return interfaceC1162704ZyHl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void initViews(View view) {
        super.initViews(view);
        showMagicWindowTip();
    }

    public final RoomCenterDialog createMagicWindowTip(Context context) {
        String strLJJIII;
        if (context == null) {
            return null;
        }
        Lazy lazy = PadConfigUtils.LIZ;
        String string = C1621630sBy.LJIJI().getConfiguration().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "hw-magic-windows", false, 2, (Object) null)) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b305);
        } else {
            String string2 = C1621630sBy.LJIJI().getConfiguration().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "miui-magic-windows", false, 2, (Object) null)) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b307);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b305);
            }
        }
        C1456850nuC c1456850nuC = new C1456850nuC(context, 2);
        c1456850nuC.LIZ.LJI = strLJJIII;
        c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11ad7d), new ACListenerS532S0100000_3(this, 4));
        c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11ad7e), new ACListenerS532S0100000_3(this, 5));
        return c1456850nuC.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interact.video.ReplayAbsInteractionFragment
    public void prepareChildWidgets(View view, Bundle bundle) {
        C06YM c06ymProvideVSPlayerViewControlService;
        C1705606fL mWidgetManager = getMWidgetManager();
        if (mWidgetManager != null) {
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(getDataCenter())) != null) {
                c06ymProvideVSPlayerViewControlService.LJII(mWidgetManager);
            }
            C1525005rJ c1525005rJ = C1525005rJ.LIZ;
            FrameLayout mLayerMasterView = getMLayerMasterView();
            Intrinsics.checkNotNull(mLayerMasterView);
            setMLayerManager(c1525005rJ.LIZJ(mLayerMasterView, this, getLayerConfig(), getDataCenter(), "ReplayPort"));
        }
        Runnable runnable = new Runnable() { // from class: X.06fH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1705606fL mWidgetManager2 = this.a.getMWidgetManager();
                if (mWidgetManager2 != null) {
                    ReplayPortraitInteractionFragment replayPortraitInteractionFragment = this.a;
                    mWidgetManager2.j = replayPortraitInteractionFragment.getRenderStartMessageOpt();
                    InterfaceC1564405xf mLayerManager = replayPortraitInteractionFragment.getMLayerManager();
                    if (mLayerManager != null) {
                        mLayerManager.Mm0(new ReplayDescriptorScheduleList().LJI);
                    }
                    LayerLog layerLog = LayerLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Fragment] load layer takes ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append("ms. Thread:[");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    sb.append(']');
                    StringBuilderCache.release(sb);
                    layerLog.getClass();
                }
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = this.a.getDataCenter();
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtLl1 = replayDataContextLIZIZ.ll1()) != null) {
                    interfaceC1162204ZtLl1.setValue(Boolean.TRUE);
                }
            }
        };
        InterfaceC1705406fJ renderStartMessageOpt = getRenderStartMessageOpt();
        if (renderStartMessageOpt != null) {
            renderStartMessageOpt.LIZIZ();
        } else {
            runnable.run();
        }
    }
}
