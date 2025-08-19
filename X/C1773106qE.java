package X;

import Y.AObjectS143S0100000_3;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveAnchorBacktrackPreviewDialog;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.06qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1773106qE extends LiveRecyclableWidget implements Observer<KVData> {
    public int a;
    public IAnchorBacktrackService b;
    public AObjectS143S0100000_3 c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a182";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LiveMode getLiveMode() {
        return (LiveMode) this.dataCenter.get("DATA_LIVE_MODE", (String) LiveMode.VIDEO);
    }

    public final String Jg() {
        return String.valueOf(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr());
    }

    public final String getRoomId() {
        return String.valueOf(this.dataCenter.get("data_room_id", (String) 0L));
    }

    public final void Ig() {
        if (this.a == 0) {
            return;
        }
        C07F3.LIZLLL().getClass();
        if (C07F3.LJ()) {
            return;
        }
        int i = this.a;
        if (i != 1) {
            if (i == 2) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118e85));
            } else if (i == 3) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118e86));
            }
        }
        this.a = 0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        C07F3.LIZLLL().LIZ.removeObserver(this.c);
        this.dataCenter.removeObserver(this);
        this.b = null;
        Dialog dialogLIZJ = C07F3.LIZLLL().LIZJ("ANCHOR_BACKTRACK");
        if (dialogLIZJ != null) {
            dialogLIZJ.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = new AObjectS143S0100000_3(this, 92);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        this.b = (IAnchorBacktrackService) this.dataCenter.get("data_backtrack_service", (String) null);
        this.dataCenter.observeForever("data_backtrack_state_changed", this);
        C07F3.LIZLLL().LIZ.observe(this, this.c);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1773306qG c1773306qG;
        KVData kVData = (KVData) obj;
        if (kVData != null && "data_backtrack_state_changed".equals(kVData.getKey()) && (c1773306qG = (C1773306qG) kVData.getData()) != null) {
            IAnchorBacktrackService.State state = c1773306qG.LIZ;
            IAnchorBacktrackService.State state2 = c1773306qG.LIZIZ;
            this.a = 0;
            IAnchorBacktrackService.State state3 = IAnchorBacktrackService.State.IDLE;
            if (state == state3 && state2 == IAnchorBacktrackService.State.BACKTRACK_DOING) {
                this.a = 1;
                Ig();
                String strJg = Jg();
                String roomId = getRoomId();
                LiveMode liveMode = getLiveMode();
                HashMap map = new HashMap();
                map.put("anchor_id", strJg);
                map.put("live_type", C1773706qK.LIZ(liveMode));
                map.put("room_id", roomId);
                map.put("_param_live_platform", "live");
                map.put("event_belong", "live");
                map.put("event_page", "live_take_detail");
                map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
                C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_start", map, new Object[0]);
                return;
            }
            IAnchorBacktrackService.State state4 = IAnchorBacktrackService.State.BACKTRACK_DOING;
            if (state == state4 && state2 == IAnchorBacktrackService.State.BACKTRACK_DONE) {
                if (C07F3.LIZLLL().LIZJ("ANCHOR_BACKTRACK") == null) {
                    Dialog dialogLIZJ = C07F3.LIZLLL().LIZJ("MORE");
                    if (dialogLIZJ != null) {
                        dialogLIZJ.dismiss();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackPreviewDialog(getContext(), this.dataCenter));
                }
                long duration = this.b.getDuration();
                String strJg2 = Jg();
                String roomId2 = getRoomId();
                LiveMode liveMode2 = getLiveMode();
                HashMap map2 = new HashMap();
                map2.put("anchor_id", strJg2);
                map2.put("live_type", C1773706qK.LIZ(liveMode2));
                map2.put("room_id", roomId2);
                map2.put("_param_live_platform", "live");
                map2.put("event_belong", "live");
                map2.put("event_page", "live_take_detail");
                map2.put("duration", String.valueOf(duration));
                map2.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
                C2359291HGy.LIZLLL().sendLog("livesdk_live_back_record_over", map2, new Object[0]);
                return;
            }
            if (state == state4 && state2 == state3) {
                ToastUtil.centerToast(R.string.__res_0x7f118e8a);
                return;
            }
            IAnchorBacktrackService.State state5 = IAnchorBacktrackService.State.BACKTRACK_DONE;
            if (state == state5 && state2 == IAnchorBacktrackService.State.DOWNLOAD) {
                this.a = 2;
                Ig();
                return;
            }
            IAnchorBacktrackService.State state6 = IAnchorBacktrackService.State.DOWNLOAD;
            if (state == state6 && state2 == IAnchorBacktrackService.State.DONE) {
                ToastUtil.centerToast(R.string.__res_0x7f118e88);
                C1773206qF.LIZIZ(true, this.b.getDuration(), Jg(), getRoomId(), getLiveMode());
                String str = c1773306qG.LIZJ;
                if (str == null) {
                    return;
                }
                getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(str))));
                return;
            }
            if (state == state6 && state2 == state5) {
                ToastUtil.centerToast(R.string.__res_0x7f118e87);
                C1773206qF.LIZIZ(false, this.b.getDuration(), Jg(), getRoomId(), getLiveMode());
                return;
            }
            if (state == state5 && state2 == IAnchorBacktrackService.State.SAVE_DRAFT) {
                this.a = 3;
                Ig();
                return;
            }
            IAnchorBacktrackService.State state7 = IAnchorBacktrackService.State.SAVE_DRAFT;
            if (state == state7 && state2 == IAnchorBacktrackService.State.DONE) {
                ToastUtil.centerToast(R.string.__res_0x7f118e8d);
                C1773206qF.LIZJ(true, this.b.getDuration(), Jg(), getRoomId(), getLiveMode());
            } else {
                if (state != state7 || state2 != state5) {
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f118e8c);
                C1773206qF.LIZJ(false, this.b.getDuration(), Jg(), getRoomId(), getLiveMode());
            }
        }
    }
}
