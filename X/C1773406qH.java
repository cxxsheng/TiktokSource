package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackPreviewDialog;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.backtrack.LiveBacktrackHandleBallController;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1773406qH extends LiveRecyclableWidget implements InterfaceC1962807fj, InterfaceC2294171EkG, Observer<KVData> {
    public LiveBacktrackHandleBallController a;
    public InterfaceC2294141EkD b;
    public InterfaceC1769506pe c;
    public IAnchorBacktrackService d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4279;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1962807fj
    public final boolean isPortrait() {
        return isScreenPortrait();
    }

    @Override // X.InterfaceC1962807fj
    public final LiveMode J0() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return (LiveMode) dataCenter.get("data_live_mode");
        }
        return null;
    }

    @Override // X.InterfaceC1962807fj
    public final boolean isAnchor() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return false;
        }
        return DataCenterExtensionsKt.isAnchor(dataCenter, false);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LiveBacktrackHandleBallController liveBacktrackHandleBallController = this.a;
        if (liveBacktrackHandleBallController != null) {
            liveBacktrackHandleBallController.LIZIZ();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.InterfaceC1962807fj
    public final void LJJIJ() {
        DataCenter dataCenter;
        Context context = this.context;
        if (context == null || (dataCenter = this.dataCenter) == null) {
            return;
        }
        LiveBacktrackHandleBallController liveBacktrackHandleBallController = this.a;
        if (liveBacktrackHandleBallController != null) {
            liveBacktrackHandleBallController.LIZIZ();
        }
        if (isAnchor()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackPreviewDialog(context, dataCenter));
        } else {
            LiveAudienceBacktrackPreviewDialog.Companion.getClass();
            C2294081Ek7.LIZ(context, dataCenter);
        }
    }

    @Override // X.InterfaceC2294171EkG
    public final void onProgressChange(float f) {
        LiveBacktrackHandleBallController liveBacktrackHandleBallController = this.a;
        if (liveBacktrackHandleBallController != null) {
            liveBacktrackHandleBallController.LIZLLL((int) f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.gix);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecordDragParentView recordDragParentView = (RecordDragParentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.context), R.layout.__res_0x7f0d37f6, recordDragParentView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer");
        this.a = new LiveBacktrackHandleBallController(this, recordDragParentView, (RecordDragContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public final void Ig(boolean z) {
        BacktrackState backtrackStateLIZ;
        IAnchorBacktrackService.State state;
        int iLIZJ = 0;
        if (isAnchor()) {
            IAnchorBacktrackService iAnchorBacktrackService = this.d;
            if (iAnchorBacktrackService != null && (state = iAnchorBacktrackService.getState()) != null && C2294231EkM.LIZ[state.ordinal()] == 1) {
                LiveBacktrackHandleBallController liveBacktrackHandleBallController = this.a;
                if (liveBacktrackHandleBallController != null) {
                    liveBacktrackHandleBallController.LIZJ(z);
                }
                LiveBacktrackHandleBallController liveBacktrackHandleBallController2 = this.a;
                if (liveBacktrackHandleBallController2 != null) {
                    IAnchorBacktrackService iAnchorBacktrackService2 = this.d;
                    if (iAnchorBacktrackService2 != null) {
                        iLIZJ = iAnchorBacktrackService2.LIZJ();
                    }
                    liveBacktrackHandleBallController2.LIZLLL(iLIZJ);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1769506pe interfaceC1769506pe = this.c;
        if (interfaceC1769506pe == null || (backtrackStateLIZ = interfaceC1769506pe.LIZ()) == null) {
            return;
        }
        int i = C2294231EkM.LIZIZ[backtrackStateLIZ.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        LiveBacktrackHandleBallController liveBacktrackHandleBallController3 = this.a;
        if (liveBacktrackHandleBallController3 != null) {
            liveBacktrackHandleBallController3.LIZJ(z);
        }
        LiveBacktrackHandleBallController liveBacktrackHandleBallController4 = this.a;
        if (liveBacktrackHandleBallController4 == null) {
            return;
        }
        InterfaceC1769506pe interfaceC1769506pe2 = this.c;
        if (interfaceC1769506pe2 != null) {
            iLIZJ = (int) interfaceC1769506pe2.LIZJ();
        }
        liveBacktrackHandleBallController4.LIZLLL(iLIZJ);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_backtrack_preview_dialog_show", this);
        }
        C2294091Ek8 c2294091Ek8LIZLLL = null;
        if (isAnchor()) {
            this.d = (IAnchorBacktrackService) this.dataCenter.get("data_backtrack_service", (String) null);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.observeForever("data_backtrack_state_changed", this);
                dataCenter2.observeForever("data_backtrack_operation_progress_changed", this);
                dataCenter2.observeForever("data_backtrack_progress_changed", this);
            }
        } else {
            InterfaceC2294141EkD interfaceC2294141EkD = (InterfaceC2294141EkD) this.dataCenter.get("data_audience_backtrace_service");
            this.b = interfaceC2294141EkD;
            if (interfaceC2294141EkD != null) {
                c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL();
            }
            this.c = c2294091Ek8LIZLLL;
            if (c2294091Ek8LIZLLL != null) {
                c2294091Ek8LIZLLL.LIZIZ(this);
            }
        }
        Ig(true);
    }

    @Override // X.InterfaceC2294171EkG
    public final void onStatusChange(BacktrackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (C2294231EkM.LIZIZ[state.ordinal()]) {
            case 1:
                Ig(false);
                LiveBacktrackHandleBallController liveBacktrackHandleBallController = this.a;
                if (liveBacktrackHandleBallController != null) {
                    liveBacktrackHandleBallController.LIZLLL(0);
                    return;
                }
                return;
            case 2:
            case 3:
                return;
            case 4:
                LiveBacktrackHandleBallController liveBacktrackHandleBallController2 = this.a;
                if (liveBacktrackHandleBallController2 != null) {
                    liveBacktrackHandleBallController2.LIZIZ();
                    return;
                }
                return;
            case 5:
            case 6:
            case 7:
                LiveBacktrackHandleBallController liveBacktrackHandleBallController3 = this.a;
                if (liveBacktrackHandleBallController3 != null) {
                    liveBacktrackHandleBallController3.LIZIZ();
                    return;
                }
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LiveBacktrackHandleBallController liveBacktrackHandleBallController;
        LiveBacktrackHandleBallController liveBacktrackHandleBallController2;
        IAnchorBacktrackService.State state;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            if (Intrinsics.areEqual("data_backtrack_state_changed", kVData.getKey())) {
                C1773306qG c1773306qG = (C1773306qG) kVData.getData();
                if (c1773306qG != null && (state = c1773306qG.LIZIZ) != null) {
                    switch (C2294231EkM.LIZ[state.ordinal()]) {
                        case 1:
                            Ig(false);
                            LiveBacktrackHandleBallController liveBacktrackHandleBallController3 = this.a;
                            if (liveBacktrackHandleBallController3 != null) {
                                liveBacktrackHandleBallController3.LIZLLL(0);
                                break;
                            }
                            break;
                        case 2:
                            LiveBacktrackHandleBallController liveBacktrackHandleBallController4 = this.a;
                            if (liveBacktrackHandleBallController4 != null) {
                                liveBacktrackHandleBallController4.LIZIZ();
                                break;
                            }
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            LiveBacktrackHandleBallController liveBacktrackHandleBallController5 = this.a;
                            if (liveBacktrackHandleBallController5 != null) {
                                liveBacktrackHandleBallController5.LIZIZ();
                                break;
                            }
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    IAnchorBacktrackService.State state2 = c1773306qG.LIZ;
                    if (state2 == IAnchorBacktrackService.State.DOWNLOAD && state == IAnchorBacktrackService.State.DONE) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1190d8));
                        return;
                    } else {
                        if (state2 == IAnchorBacktrackService.State.SAVE_DRAFT && state == IAnchorBacktrackService.State.DONE) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ad22));
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (Intrinsics.areEqual("data_backtrack_operation_progress_changed", kVData.getKey())) {
                C1773506qI c1773506qI = (C1773506qI) kVData.getData();
                if (c1773506qI != null && (liveBacktrackHandleBallController2 = this.a) != null) {
                    liveBacktrackHandleBallController2.LIZLLL(c1773506qI.LIZ);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual("data_backtrack_progress_changed", kVData.getKey())) {
                C1773606qJ c1773606qJ = (C1773606qJ) kVData.getData();
                if (c1773606qJ != null && (liveBacktrackHandleBallController = this.a) != null) {
                    liveBacktrackHandleBallController.LIZLLL(c1773606qJ.LIZ);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual("cmd_backtrack_preview_dialog_show", kVData.getKey())) {
                Boolean bool = (Boolean) kVData.getData();
                if (bool != null && bool.booleanValue()) {
                    LiveBacktrackHandleBallController liveBacktrackHandleBallController6 = this.a;
                    if (liveBacktrackHandleBallController6 != null) {
                        liveBacktrackHandleBallController6.LIZIZ();
                        return;
                    }
                    return;
                }
                Ig(true);
            }
        }
    }
}
