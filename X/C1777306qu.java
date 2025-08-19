package X;

import Y.ACListenerS17S0200000_3;
import Y.ACListenerS2S0400000_3;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.06qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1777306qu extends C0XF0<C1777406qv, C1777506qw> {
    public final DataCenter b;
    public Disposable c;

    public C1777306qu(DataCenter dataCenter) {
        this.b = dataCenter;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new C1777506qw(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3d1d, viewGroup, false));
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1777406qv c1777406qv) {
        String idStr;
        C1777506qw c1777506qw = (C1777506qw) viewHolder;
        C1777406qv c1777406qv2 = c1777406qv;
        if (c1777406qv2 != null) {
            long j = c1777406qv2.LIZ;
            if (j == 1) {
                Room room = c1777406qv2.LIZIZ;
                if (room != null) {
                    User user = c1777406qv2.LIZJ;
                    c1777506qw.f.cancelAnimation();
                    c1777506qw.f.setVisibility(0);
                    c1777506qw.g.setVisibility(0);
                    c1777506qw.h.setVisibility(0);
                    if (room.getOwner() == null) {
                        idStr = "0";
                    } else {
                        idStr = room.getOwner().getIdStr();
                    }
                    HashMap map = new HashMap();
                    map.put("enter_method", "talent_recommend");
                    map.put("log_pb", room.getLog_pb());
                    map.put("anchor_id", String.valueOf(idStr));
                    map.put("request_id", room.getRequestId());
                    map.put("room_id", String.valueOf(room.getId()));
                    map.put("action_type", "click");
                    map.put("live_type", C0C7G.LIZ(room.getStreamType()));
                    map.putAll(C0C7G.LIZIZ(room));
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_show", map, LiveShareLog.class, C274780Aj3.class, C1777606qx.class);
                    if (user != null) {
                        LJIIIIZZ(c1777506qw, c1777406qv2, user);
                        C04SR.LIZIZ(this.b, user.getIdStr(), true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (j != 2) {
                return;
            }
            User user2 = c1777406qv2.LIZJ;
            c1777506qw.f.cancelAnimation();
            c1777506qw.f.setVisibility(8);
            c1777506qw.g.setVisibility(8);
            c1777506qw.h.setVisibility(8);
            if (user2 == null) {
                return;
            }
            LJIIIIZZ(c1777506qw, c1777406qv2, user2);
            C04SR.LIZIZ(this.b, user2.getIdStr(), false);
        }
    }

    public static void LJII(boolean z, C1777506qw c1777506qw, C1777406qv c1777406qv) {
        if (z) {
            c1777506qw.e.setBackgroundResource(R.drawable.__res_0x7f0861d6);
            UIUtils.setText(c1777506qw.e, c1777406qv.LIZLLL.LIZ);
        } else {
            c1777506qw.e.setBackgroundResource(R.drawable.__res_0x7f0861d7);
            UIUtils.setText(c1777506qw.e, c1777406qv.LIZLLL.LIZIZ);
        }
        c1777506qw.i.setEnabled(z);
        c1777506qw.e.setEnabled(z);
    }

    public final void LJIIIIZZ(C1777506qw c1777506qw, C1777406qv c1777406qv, User user) {
        C1777706qy c1777706qy;
        ImageLoader.LJFF(c1777506qw.a, user.getAvatarThumb());
        UIUtils.setText(c1777506qw.b, user.getNickName());
        if (user.getFollowInfo() == null) {
            return;
        }
        if (c1777406qv != null && (c1777706qy = c1777406qv.LIZLLL) != null) {
            if (!TextUtils.isEmpty(c1777706qy.LIZJ) && !TextUtils.isEmpty(c1777406qv.LIZLLL.LIZLLL)) {
                UIUtils.setText(c1777506qw.c, c1777406qv.LIZLLL.LIZJ);
                UIUtils.setText(c1777506qw.d, c1777406qv.LIZLLL.LIZLLL);
                c1777506qw.c.setVisibility(0);
                c1777506qw.d.setVisibility(0);
            } else if (!TextUtils.isEmpty(c1777406qv.LIZLLL.LIZJ)) {
                UIUtils.setText(c1777506qw.c, c1777406qv.LIZLLL.LIZJ);
                c1777506qw.c.setVisibility(0);
                c1777506qw.d.setVisibility(8);
            } else if (!TextUtils.isEmpty(c1777406qv.LIZLLL.LIZLLL)) {
                UIUtils.setText(c1777506qw.c, c1777406qv.LIZLLL.LIZLLL);
                c1777506qw.c.setVisibility(0);
                c1777506qw.d.setVisibility(8);
            } else {
                c1777506qw.c.setVisibility(8);
                c1777506qw.d.setVisibility(8);
            }
        } else {
            c1777506qw.c.setVisibility(8);
            c1777506qw.d.setVisibility(8);
        }
        if (user.getFollowInfo().getFollowStatus() != 1 && user.getFollowInfo().getFollowStatus() != 2) {
            LJII(true, c1777506qw, c1777406qv);
        } else {
            LJII(false, c1777506qw, c1777406qv);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1777506qw.a, new ACListenerS17S0200000_3(this, c1777406qv, 97));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1777506qw.i, new ACListenerS2S0400000_3(user, c1777506qw, this, c1777406qv, 1));
    }
}
