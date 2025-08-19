package X;

import Y.ACListenerS59S0200000_48;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.live.Live;
import java.util.List;

/* renamed from: X.1Dgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266641Dgx {
    public C2266651Dgy LIZ;
    public C1161304Zk LIZIZ;
    public final C2266761Dh9 LIZJ = new C073F() { // from class: X.1Dh9
        @Override // X.C073F
        public final void LIZ(long j, String str) {
            if (this.LIZ.LIZIZ.LJFF() != null && !TextUtils.isEmpty(str)) {
                long j2 = this.LIZ.LIZIZ.LJFF().getLong("live.intent.extra.ITEM_ID", 0L);
                if (Live.getService() != null && j2 > 0 && j2 == j && this.LIZ.LIZIZ.LJFF().getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
                    this.LIZ.LIZIZ.LJFF().putString("live.intent.extra.VIDEO_MODEL", str);
                    Live.getService().getReplayPlayService().LIZ(j2, this.LIZ.LIZIZ.LJFF());
                    ILiveService service = Live.getService();
                    C1161304Zk c1161304Zk = this.LIZ.LIZIZ;
                    service.prepareReplayPlayer(str, c1161304Zk.LJIIJJI, c1161304Zk.LJFF());
                }
            }
        }
    };

    public static void LIZIZ() {
        if (Live.getService() != null && Live.getService().getReplayPlayService() != null && Live.getService().getReplayPlayService().LIZJ() != null) {
            Live.getService().getReplayPlayService().LIZJ().release();
        }
    }

    public void onEvent(Activity activity, ShareCompleteEvent shareCompleteEvent) {
        List<IMContact> list;
        if (TextUtils.equals("live_episode", shareCompleteEvent.itemType) && shareCompleteEvent.contact != null) {
            if (TextUtils.equals(shareCompleteEvent.enterFrom, "match_episode_room")) {
                if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 6 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 8) && !C0ZUU.LIZ()) {
                    DmtToast.makeNeutralToast(activity, R.string.__res_0x7f117ac9).show();
                    return;
                }
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 6 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 8 || ((list = shareCompleteEvent.contactList) != null && list.size() > 1)) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f117ac9).show();
            } else {
                if (this.LIZ.LJIJJ == null) {
                    return;
                }
                this.LIZ.LJIJJ.LIZ(activity.getResources().getString(R.string.__res_0x7f1153d3, shareCompleteEvent.contact.getDisplayName()), new ACListenerS59S0200000_48(this, shareCompleteEvent, 10));
            }
        }
    }

    public final void LIZ(Context context, Bundle bundle, C2266651Dgy c2266651Dgy) {
        if (c2266651Dgy.LJIILL && Live.getService() != null && bundle != null && !bundle.getBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", false) && bundle.getInt("live.intent.extra.ITEM_TYPE", 1) == 25) {
            Live.getService().prepareReplayPlayer(bundle.getString("live.intent.extra.VIDEO_MODEL", null), context, bundle);
            Live.getService().registerReplayPrepareListener(Long.valueOf(bundle.getLong("live.intent.extra.ITEM_ID", 0L)), this.LIZJ);
        }
    }
}
