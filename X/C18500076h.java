package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.EpisodePlayItemDelegate;
import com.bytedance.android.livesdk.chatroom.helper.EnterRoomTimeTracer;
import com.bytedance.android.livesdk.commerce.LiveAdViewModel;
import com.bytedance.android.livesdk.config.LIVE_ROOM_APM_SETTING_CONFIG;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.player.LivePlayerMonitor;
import com.bytedance.android.livesdk.room.util.ConvertorKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.076h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18500076h implements C074W, C07VH {
    @Override // X.C074W
    public final int LIZ() {
        return 107;
    }

    @Override // X.C074W
    public final int LIZIZ() {
        return 2;
    }

    @Override // X.C074W
    public final String LIZJ() {
        return "innerDuration";
    }

    @Override // X.C074W
    public final String LIZLLL() {
        return "first_frame";
    }

    @Override // X.C074W
    public final int LJIIIIZZ() {
        return 112;
    }

    @Override // X.C074W
    public final int LJIIIZ() {
        return 126;
    }

    @Override // X.C074W
    public final int LJIIJJI() {
        return 111;
    }

    @Override // X.C074W
    public final int LJIILIIL() {
        return 114;
    }

    @Override // X.C074W
    public final int LJIILJJIL() {
        return 109;
    }

    @Override // X.C074W
    public final String LJIILLIIL() {
        return "ttlive_vs_comment_send_status";
    }

    @Override // X.C074W
    public final int LJIIZILJ() {
        return 118;
    }

    @Override // X.C074W
    public final String LJIJ() {
        return "ttlive_vs_info_card_show";
    }

    @Override // X.C074W
    public final int LJIJI() {
        return 105;
    }

    @Override // X.C074W
    public final int LJIL() {
        return 120;
    }

    @Override // X.C074W
    public final String LJJ() {
        return "ttlive_vs_unfollow";
    }

    @Override // X.C074W
    public final int LJJI() {
        return 123;
    }

    @Override // X.C074W
    public final int LJJIIJ() {
        return 110;
    }

    @Override // X.C074W
    public final int LJJIIJZLJL() {
        return 115;
    }

    @Override // X.C074W
    public final String LJJIIZ() {
        return "ttlive_vs_follow";
    }

    @Override // X.C074W
    public final int LJJIIZI() {
        return 108;
    }

    @Override // X.C074W
    public final String LJJIJIIJI() {
        return "duration";
    }

    @Override // X.C074W
    public final String LJJIJL() {
        return "apiDuration";
    }

    @Override // X.C074W
    public final String LJJIL() {
        return "vs_video_player_try_play";
    }

    @Override // X.C074W
    public final int LJJIZ() {
        return 113;
    }

    @Override // X.C074W
    public final String getPlaying() {
        return "playing";
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C074W
    public final InterfaceC18451074k LJJII() {
        return new InterfaceC18451074k() { // from class: X.0Aph
            public final C1449390niA LIZ = C281090AtE.LIZ();

            @Override // X.InterfaceC18451074k
            public final void LIZIZ() {
                C1449390niA c1449390niA = this.LIZ;
                if (c1449390niA != null) {
                    c1449390niA.LJII();
                }
            }

            @Override // X.InterfaceC18451074k
            public final void stop() {
                C1449390niA c1449390niA = this.LIZ;
                if (c1449390niA != null) {
                    c1449390niA.LJI();
                }
            }

            @Override // X.InterfaceC18451074k
            public final void LIZ(String schemaName) {
                Intrinsics.checkNotNullParameter(schemaName, "schemaName");
                C1449390niA c1449390niA = this.LIZ;
                if (c1449390niA != null) {
                    c1449390niA.LJIIIIZZ(schemaName);
                }
            }
        };
    }

    @Override // X.C074W
    public final void LJJIJIIJIL() {
        C18501076i.LIZ(1);
    }

    @Override // X.C074W
    public final InterfaceC18441074a LJJIFFI() {
        final C919420ZvN c919420ZvN = new C919420ZvN();
        return new InterfaceC18441074a(c919420ZvN) { // from class: X.0ZvO
            public final C919420ZvN LIZ;

            @Override // X.InterfaceC18441074a
            public final void LIZLLL() {
                this.LIZ.LJIIJJI();
            }

            @Override // X.InterfaceC18441074a
            public final void LJ() {
                this.LIZ.LJ();
            }

            @Override // X.InterfaceC18441074a
            public final void LIZJ() {
                C919420ZvN c919420ZvN2 = this.LIZ;
                c919420ZvN2.LJIILIIL = c919420ZvN2.toString();
            }

            @Override // X.InterfaceC18441074a
            public final void reset() {
                C919420ZvN c919420ZvN2 = this.LIZ;
                c919420ZvN2.LJIJI = false;
                c919420ZvN2.LJIJJ = false;
                c919420ZvN2.LJJ = false;
            }

            {
                Intrinsics.checkNotNullParameter(c919420ZvN, "enterRoomMonitor");
                this.LIZ = c919420ZvN;
            }

            @Override // X.InterfaceC18441074a
            public final void LIZ(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.LIZJ(type, true);
            }

            @Override // X.InterfaceC18441074a
            public final void LJFF(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.LIZLLL(type);
            }

            @Override // X.InterfaceC18441074a
            public final void LIZIZ(boolean z) {
                C919420ZvN c919420ZvN2 = this.LIZ;
                c919420ZvN2.LJIJJ = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c919420ZvN2.LJIILLIIL = jCurrentTimeMillis;
                if (c919420ZvN2.LJIIZILJ == 0) {
                    c919420ZvN2.LJIIZILJ = jCurrentTimeMillis;
                }
                if (!c919420ZvN2.LJJ) {
                    c919420ZvN2.LJJ = z;
                }
            }
        };
    }

    @Override // X.C074W
    public final C074Z LJJIJIL() {
        final LivePlayerMonitor livePlayerMonitor = new LivePlayerMonitor();
        return new C074Z(livePlayerMonitor) { // from class: X.0Zw5
            public final LivePlayerMonitor LIZ;

            @Override // X.C074Z
            public final void LJI() {
                this.LIZ.LJFF = 1;
            }

            @Override // X.C074Z
            public final void LIZIZ() {
                this.LIZ.LJJIFFI(0, "", "");
            }

            @Override // X.C074Z
            public final void LIZ(int i) {
                this.LIZ.LJ = i;
            }

            {
                Intrinsics.checkNotNullParameter(livePlayerMonitor, "livePlayerMonitor");
                this.LIZ = livePlayerMonitor;
            }

            @Override // X.C074Z
            public final void LIZJ(long j) {
                this.LIZ.LJIJI(0, j, "", "");
            }

            @Override // X.C074Z
            public final void LJFF(long j) {
                this.LIZ.LJIJJLI("ttplayer init failed", j, "", "", 105, 0, "", "");
            }

            @Override // X.C074Z
            public final void LIZLLL(int i, long j, String str) {
                this.LIZ.LJIL(new C919870Zw6(i, str, j));
            }

            @Override // X.C074Z
            public final void LJ(int i, long j, JSONObject info) {
                Intrinsics.checkNotNullParameter(info, "info");
                this.LIZ.LJIL(new C919870Zw6(i, j, info));
            }

            @Override // X.C074Z
            public final void LJII(long j, String str, int i) {
                this.LIZ.LJJI(str, j, "", "", i, 0, "", "");
            }
        };
    }

    @Override // X.C074W
    public final C074U LJIIJ(Bundle bundle) {
        final EnterRoomTimeTracer enterRoomTimeTracer = new EnterRoomTimeTracer();
        return new C074U(enterRoomTimeTracer) { // from class: X.0Zw4
            public final EnterRoomTimeTracer LIZ;

            @Override // X.C074U
            public final void LIZJ() {
                this.LIZ.LJIIJ = "live_replay";
            }

            @Override // X.C074U
            public final void cancelTrace() {
                this.LIZ.LJIL();
            }

            @Override // X.C074U
            public final void LIZ(Bundle bundle2) {
                this.LIZ.LJJ(bundle2);
            }

            @Override // X.C074U
            public final void LIZLLL(boolean z) {
                this.LIZ.LJIILLIIL = z;
            }

            @Override // X.C074U
            public final void LJ(Map<String, String> map) {
                this.LIZ.LJIILL = map;
            }

            @Override // X.C074U
            public final void LJFF(Map<String, String> map) throws Throwable {
                this.LIZ.LJIJI(null, map);
            }

            {
                Intrinsics.checkNotNullParameter(enterRoomTimeTracer, "enterRoomTimeTracer");
                this.LIZ = enterRoomTimeTracer;
            }

            @Override // X.C074U
            public final long LJI(String eventNameString) {
                Intrinsics.checkNotNullParameter(eventNameString, "eventNameString");
                return this.LIZ.LJIJJLI(EnterRoomTimeTracer.EventName.valueOf(eventNameString));
            }

            @Override // X.C074U
            public final void LIZIZ(String eventNameString, long j) {
                Intrinsics.checkNotNullParameter(eventNameString, "eventNameString");
                this.LIZ.LJIJ(EnterRoomTimeTracer.EventName.valueOf(eventNameString), j);
            }
        };
    }

    @Override // X.C074W
    public final void LJIILL(FragmentActivity activity, String data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        ((LiveAdViewModel) ViewModelProviders.of(activity).get(LiveAdViewModel.class)).Yk1().setValue(data);
    }

    @Override // X.C074W
    public final HashMap<String, String> LJFF(Episode episode, Map<String, String> map) {
        EpisodePlayItemDelegate episodePlayItemDelegate;
        String value;
        long id;
        if (episode != null) {
            episodePlayItemDelegate = new EpisodePlayItemDelegate(episode);
        } else {
            episodePlayItemDelegate = null;
        }
        C18486075t c18486075t = new C18486075t(episodePlayItemDelegate);
        if (!TextUtils.isEmpty(Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class)))) {
            value = Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class));
        } else {
            value = Mob.CC.getValue("is_other_channel", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
        }
        c18486075t.LJI(value);
        c18486075t.LJFF(Mob.CC.getValue("IESLiveEffectAdTrackExtraServiceKey", MiddlewareLiveLogger.inst().getFilter(LiveAdLog.class)));
        if (episode != null) {
            id = episode.getId();
        } else {
            id = 0;
        }
        c18486075t.LJII(C18452074l.LJ(id));
        if (map != null) {
            c18486075t.LIZ.putAll(map);
        }
        HashMap<String, String> map2 = c18486075t.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "getGeneralParams(...)");
        return map2;
    }

    @Override // X.C074W
    public final void LJIJJ(int i, int i2, String str) {
        C18499076g.LIZ(i, -1L, i2, str, GeckoXAdapter.INVALID_BUCKET_ID);
    }

    @Override // X.C074W
    public final C071S LJII(Bundle bundle, Fragment fragment, String episodeId, String userId, C18365071c videoEventHub, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(videoEventHub, "videoEventHub");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        LiveRoomAPMConfig value = LIVE_ROOM_APM_SETTING_CONFIG.INSTANCE.getValue();
        if (value != null && value.LIZ) {
            return new C928280a9f(bundle, fragment, episodeId, userId, videoEventHub, dataCenter, value);
        }
        return null;
    }

    @Override // X.C074W
    public final IRoomState LJJIJLIJ(boolean z, Bundle extra, Episode room, Map eventParams, Map enterRoomParams, Function0 panelHeight) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
        Intrinsics.checkNotNullParameter(panelHeight, "panelHeight");
        return ConvertorKt.LIZ(z, extra, room, eventParams, enterRoomParams, panelHeight);
    }
}
