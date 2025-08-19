package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget;
import com.bytedance.android.livesdk.config.LIVE_PAID_ROOM_CHANGE_TO_SCOPE;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@LiveVisibilityControl(key = LiveVisibilityControl.KEY.LivePlayControl, needDynamicControl = true, type = LiveVisibilityControl.Type.BOTTOM)
/* renamed from: X.06Yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1669206Yt extends PlayerControlWidget implements C06YO {
    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget
    public final C06ZA Kg() {
        return new C06ZA() { // from class: X.06aP
            @Override // X.C06ZA
            public final IProgressCastService LJFF() {
                return new C06Z4();
            }

            @Override // X.C06ZA
            public final ILivePlayerClient getLivePlayerClient() {
                return LivePlatformPlayerManager.getCurrentClient();
            }

            @Override // X.C06ZA
            public final String LIZ(DataCenter dataCenter) {
                return C07NN.LIZLLL(dataCenter).LIZJ().LIZ(dataCenter);
            }

            @Override // X.C06ZA
            public final boolean LIZLLL(DataCenter dataCenter) {
                return C07NN.LIZLLL(dataCenter).LIZJ().LIZLLL(dataCenter);
            }

            @Override // X.C06ZA
            public final NextLiveData<Boolean> LJ(DataCenter dataCenter) {
                C0ZNJ c0znj;
                if (dataCenter == null || (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) == null) {
                    return null;
                }
                return c0znj.LJJIII;
            }

            @Override // X.C06ZA
            public final NextLiveData<Boolean> LJI(DataCenter dataCenter) {
                C0ZNJ c0znj;
                if (dataCenter == null || (c0znj = (C0ZNJ) dataCenter.get("zygote_event_hub", (String) null)) == null) {
                    return null;
                }
                return c0znj.LJJIJIL;
            }

            @Override // X.C06ZA
            public final boolean LJIIIIZZ(DataCenter dataCenter) {
                return C07NN.LIZLLL(dataCenter).Hg(PaidSceneEnum.ALL);
            }

            @Override // X.C06ZA
            public final boolean LJII(DataCenter dataCenter) {
                if (LIVE_PAID_ROOM_CHANGE_TO_SCOPE.INSTANCE.getValue().booleanValue() && !C07NN.LIZLLL(dataCenter).hg(PaidInteractEntry.CONTROL_ENTRY_PLAYPAUSE)) {
                    return true;
                }
                return false;
            }

            @Override // X.C06ZA
            public final void LJIIIZ(DataCenter dataCenter) {
                C06XK c06xkProvideVSPlayerViewControlService;
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenter)) != null) {
                    c06xkProvideVSPlayerViewControlService.resetHideTask();
                }
            }

            @Override // X.C06ZA
            public final void LIZIZ(ILivePlayerClient iLivePlayerClient, String str, NextLiveData<Boolean> nextLiveData, Map<String, String> map, DataCenter dataCenter) {
                C07NN.LIZLLL(dataCenter).LIZJ().LIZIZ(iLivePlayerClient, str, nextLiveData, map, dataCenter);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        this.f = true;
        super.onResume();
    }

    @Override // X.C06YO
    public final boolean g4(LiveVisibilityControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C06YA c06yaLJI = C06HF.LJI(this.dataCenter);
        if (c06yaLJI != null) {
            return c06yaLJI.al1();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        this.f = true;
        ViewGroup.LayoutParams layoutParams = Lg().getLayoutParams();
        layoutParams.height = C1621630sBy.LIZJ(36.0f);
        layoutParams.width = C1621630sBy.LIZJ(36.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Lg(), layoutParams);
    }
}
