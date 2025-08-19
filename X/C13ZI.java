package X;

import Y.ARunnableS0S1102000_40;
import Y.ARunnableS10S1201000_40;
import Y.ARunnableS376S0100000_40;
import Y.ARunnableS43S1200000_40;
import Y.ARunnableS53S1100000_40;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.util.MediaCodecUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13ZI, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13ZI implements IPlayer.IPlayerListener {
    public final /* synthetic */ SimplifyPlayerImpl LIZ;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final /* synthetic */ void LJIIL(long j) {
        IPlayer.IPlayerListener.CC.$default$onBuffered(this, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LIZJ() {
        this.LIZ.f11605O = true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJII() {
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        String str = simplifyPlayerImpl.g;
        simplifyPlayerImpl.A.LIZJ(new C20086913bs(str, new ARunnableS53S1100000_40(this, str, 3)));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJIIIZ() {
        String str = this.LIZ.g;
        if (str == null) {
            str = "";
        }
        C13YT c13yt = new C13YT(str);
        C20091713ce.LJIJI.LJIILL.onEvent$playerkit_simapicommon_release(c13yt);
        C20091813cf.LJIJI.LJIILL.onEvent$playerkit_simapicommon_release(c13yt);
        C20091913cg.LJIJI.LJIILL.onEvent$playerkit_simapicommon_release(c13yt);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJIIJJI() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, onRenderFromResume mUIPlayListener:");
            sb.append(this.LIZ.C);
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        C20073113Ze c20073113Ze = simplifyPlayerImpl.A;
        final String str = simplifyPlayerImpl.g;
        final ARunnableS376S0100000_40 aRunnableS376S0100000_40 = new ARunnableS376S0100000_40(this, 7);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str, aRunnableS376S0100000_40) { // from class: X.13bf
            {
                Intrinsics.checkNotNullParameter(aRunnableS376S0100000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onPrepare() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SimplifyPlayerImpl, onPrepare(), mPrepareData ");
            sb.append(this.LIZ.e);
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        if (PlayerSettingCenter.getSimPlayerOnPrepareOpt()) {
            this.LIZ.r = 1;
        }
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        final String str = simplifyPlayerImpl.g;
        C20073113Ze c20073113Ze = simplifyPlayerImpl.A;
        final ARunnableS53S1100000_40 aRunnableS53S1100000_40 = new ARunnableS53S1100000_40(this, str, 5);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str, aRunnableS53S1100000_40) { // from class: X.13bb
            {
                Intrinsics.checkNotNullParameter(aRunnableS53S1100000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onCompletion() {
        final String str = this.LIZ.g;
        if (str == null) {
            str = "";
        }
        C20065113Wc c20065113Wc = new C20065113Wc(str) { // from class: X.13b9
            public final String LIZIZ;

            @Override // X.C20065113Wc
            public final String LIZ() {
                return this.LIZIZ;
            }

            public final int hashCode() {
                return Objects.hash(this.LIZIZ);
            }

            @Override // X.C20065113Wc
            public final String toString() {
                return CheckNpe.toStringFormat("CompleteEvent:%s", this.LIZIZ);
            }

            {
                super(str);
                this.LIZIZ = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C20082413b9)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C20082413b9) obj).LIZIZ}, new Object[]{this.LIZIZ});
            }
        };
        C20091713ce.LJIJI.LJIIIZ.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20091813cf.LJIJI.LJIIIZ.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20091913cg.LJIJI.LJIIIZ.onEvent$playerkit_simapicommon_release(c20065113Wc);
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        final String str2 = simplifyPlayerImpl.g;
        if (simplifyPlayerImpl.n == 0) {
            PlayerEvent playerEventLJJJLIIL = simplifyPlayerImpl.LJJJLIIL();
            C20073113Ze c20073113Ze = this.LIZ.A;
            final ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(this, str2, playerEventLJJJLIIL, 7);
            c20073113Ze.LIZJ(new AbstractC20074613Zt(str2, aRunnableS43S1200000_40) { // from class: X.13bN
                {
                    Intrinsics.checkNotNullParameter(aRunnableS43S1200000_40, "runnable");
                }
            });
        }
        SimplifyPlayerImpl simplifyPlayerImpl2 = this.LIZ;
        simplifyPlayerImpl2.n++;
        C20073113Ze c20073113Ze2 = simplifyPlayerImpl2.A;
        final ARunnableS53S1100000_40 aRunnableS53S1100000_40 = new ARunnableS53S1100000_40(this, str2, 8);
        c20073113Ze2.LIZJ(new AbstractC20074613Zt(str2, aRunnableS53S1100000_40) { // from class: X.13bG
            {
                Intrinsics.checkNotNullParameter(aRunnableS53S1100000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onPlayPause() {
        String str;
        SimplifyPlayerImpl player = this.LIZ;
        Intrinsics.checkNotNullParameter(player, "player");
        if (Intrinsics.areEqual(C13PJ.LIZ, player)) {
            C13PJ.LIZ = null;
        }
        final String str2 = this.LIZ.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20082613bB c20082613bB = new C20082613bB(str);
        C20091713ce.LJIJI.LJ.onEvent$playerkit_simapicommon_release(c20082613bB);
        C20091813cf.LJIJI.LJ.onEvent$playerkit_simapicommon_release(c20082613bB);
        C20091913cg.LJIJI.LJ.onEvent$playerkit_simapicommon_release(c20082613bB);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ARunnableS53S1100000_40 aRunnableS53S1100000_40 = new ARunnableS53S1100000_40(this, str2, 9);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str2, aRunnableS53S1100000_40) { // from class: X.13bY
            {
                Intrinsics.checkNotNullParameter(aRunnableS53S1100000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onPlaying() {
        String str;
        SimplifyPlayerImpl player = this.LIZ;
        Intrinsics.checkNotNullParameter(player, "player");
        C13PJ.LIZ = player;
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        final String str2 = simplifyPlayerImpl.g;
        PlayerEvent playerEventLJJJLIIL = simplifyPlayerImpl.LJJJLIIL();
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20057113Ta c20057113Ta = new C20057113Ta(str);
        C20091713ce.LJIJI.LIZLLL.onEvent$playerkit_simapicommon_release(c20057113Ta);
        C20091813cf.LJIJI.LIZLLL.onEvent$playerkit_simapicommon_release(c20057113Ta);
        C20091913cg.LJIJI.LIZLLL.onEvent$playerkit_simapicommon_release(c20057113Ta);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(this, str2, playerEventLJJJLIIL, 2);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str2, aRunnableS43S1200000_40) { // from class: X.13bZ
            {
                Intrinsics.checkNotNullParameter(aRunnableS43S1200000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LIZ() {
        String str;
        InterfaceC1260960ioF interfaceC1260960ioF;
        boolean z = TraceDumpManager.LIZ;
        String str2 = this.LIZ.g;
        if (TraceDumpManager.LIZ && str2 != null && (interfaceC1260960ioF = (InterfaceC1260960ioF) TraceDumpManager.LIZJ().remove(str2)) != null) {
            interfaceC1260960ioF.stop(-1);
        }
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        SimRadar.keyScan(simplifyPlayerImpl, "onReadyForDisplay", simplifyPlayerImpl.g);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplifyPlayerImpl, onReadyForDisplay, sourceId:");
        sb.append(this.LIZ.g);
        PlayerLog.LIZ(StringBuilderCache.release(sb));
        C20079513ag c20079513ag = this.LIZ.f11607Y;
        if (c20079513ag.LJ == -1) {
            c20079513ag.LJ = SystemClock.elapsedRealtimeNanos();
        }
        SimplifyPlayerImpl simplifyPlayerImpl2 = this.LIZ;
        if (simplifyPlayerImpl2.M) {
            simplifyPlayerImpl2.P = true;
        }
        final String str3 = simplifyPlayerImpl2.g;
        OnPreRenderListener onPreRenderListener = simplifyPlayerImpl2.D;
        simplifyPlayerImpl2.D = null;
        PrepareData prepareData = simplifyPlayerImpl2.e;
        if (prepareData != null) {
            prepareData.LIZIZ = null;
        }
        if (str3 == null) {
            str = "";
        } else {
            str = str3;
        }
        C13YQ c13yq = new C13YQ(str);
        C20091713ce.LJIJI.LJIILLIIL.onEvent$playerkit_simapicommon_release(c13yq);
        C20091813cf.LJIJI.LJIILLIIL.onEvent$playerkit_simapicommon_release(c13yq);
        C20091913cg.LJIJI.LJIILLIIL.onEvent$playerkit_simapicommon_release(c13yq);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ARunnableS53S1100000_40 aRunnableS53S1100000_40 = new ARunnableS53S1100000_40(onPreRenderListener, str3, 7);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str3, aRunnableS53S1100000_40) { // from class: X.13ba
            {
                Intrinsics.checkNotNullParameter(aRunnableS53S1100000_40, "runnable");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0177  */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPrepared() {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZI.onPrepared():void");
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.13aS] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onPlayStop() throws JSONException {
        long j;
        String str;
        String str2;
        int i;
        int i2;
        String str3;
        int i3;
        IPlayer.VideoInfo videoInfo;
        String str4 = "";
        SimplifyPlayerImpl player = this.LIZ;
        Intrinsics.checkNotNullParameter(player, "player");
        if (Intrinsics.areEqual(C13PJ.LIZ, player)) {
            C13PJ.LIZ = null;
        }
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        final String str5 = simplifyPlayerImpl.g;
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_super_resolution", simplifyPlayerImpl.LIZLLL());
            IPlayer iPlayer = simplifyPlayerImpl.b;
            if (iPlayer != null && (videoInfo = iPlayer.getVideoInfo()) != null) {
                j = SimplifyPlayerImpl.LJJLI(simplifyPlayerImpl.b, videoInfo).LIZJ;
            } else {
                j = 0;
            }
            jSONObject.put("play_bitrate", j);
            jSONObject.put("sr_fail_reason", (int) simplifyPlayerImpl.LJJI(11));
            jSONObject.put("sr_per_effect_average_time", simplifyPlayerImpl.execCommand(C20047013Pd.e));
            jSONObject.put("sr_effect_error_code", simplifyPlayerImpl.execCommand(C20072313Yw.e));
            jSONObject.put("sr_effect_error_str", simplifyPlayerImpl.execCommand(C20072413Yx.e));
            jSONObject.put("sr_algorithm_type", simplifyPlayerImpl.LJJI(12));
            jSONObject.put("audio_codec_format", simplifyPlayerImpl.LJJI(13));
            jSONObject.put("audio_bitrate", simplifyPlayerImpl.LJJI(14));
            PrepareData prepareData = simplifyPlayerImpl.e;
            if (prepareData == null || (str = prepareData.LJLZ) == null) {
                str = "";
            }
            jSONObject.put("action_type", str);
            jSONObject.put("new_key", simplifyPlayerImpl.I);
            jSONObject.put("play_url", simplifyPlayerImpl.f11604J);
            jSONObject.put("engine_hash", simplifyPlayerImpl.LJJI(16));
            jSONObject.put("surface_hash", simplifyPlayerImpl.LJJI(17));
            jSONObject.put("option_image_layout", simplifyPlayerImpl.LJJI(18));
            PrepareData prepareData2 = simplifyPlayerImpl.e;
            if (prepareData2 != null && prepareData2.LLFII) {
                jSONObject.put("is_midroll_ad", true);
                jSONObject.put("midroll_ad_ins_pos", simplifyPlayerImpl.e.LLIFFJFJJ);
                jSONObject.put("midroll_ad_attached_v_id", simplifyPlayerImpl.e.LLI);
            }
            PrepareData prepareData3 = simplifyPlayerImpl.e;
            if (prepareData3 != null && prepareData3.LJZ.longValue() != -1) {
                long j2 = simplifyPlayerImpl.u;
                if (j2 != -1) {
                    jSONObject.put("user_startup_dur", j2 - simplifyPlayerImpl.e.LJZ.longValue());
                }
            }
            if (SimplifyPlayerImpl.u1 < PlayerSettingCenter.INSTANCE.getHwCodecInfoReportMaxTimesOpt() && !PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                SimplifyPlayerImpl.u1++;
                JSONObject jSONObject2 = new JSONObject();
                if (MediaCodecUtil.LIZIZ == null) {
                    MediaCodecUtil.LIZIZ = MediaCodecUtil.LIZ("video/avc");
                }
                C20058413Tn c20058413Tn = MediaCodecUtil.LIZIZ;
                if (c20058413Tn == null) {
                    str2 = "";
                } else {
                    str2 = c20058413Tn.LIZ;
                }
                jSONObject2.put("264_decoder_name", str2);
                if (MediaCodecUtil.LIZIZ == null) {
                    MediaCodecUtil.LIZIZ = MediaCodecUtil.LIZ("video/avc");
                }
                C20058413Tn c20058413Tn2 = MediaCodecUtil.LIZIZ;
                int i4 = -1;
                if (c20058413Tn2 != null) {
                    i = c20058413Tn2.LIZIZ;
                } else {
                    i = -1;
                }
                jSONObject2.put("264_width_limit", i);
                if (MediaCodecUtil.LIZIZ == null) {
                    MediaCodecUtil.LIZIZ = MediaCodecUtil.LIZ("video/avc");
                }
                C20058413Tn c20058413Tn3 = MediaCodecUtil.LIZIZ;
                if (c20058413Tn3 != null) {
                    i2 = c20058413Tn3.LIZJ;
                } else {
                    i2 = -1;
                }
                jSONObject2.put("264_height_limit", i2);
                if (MediaCodecUtil.LIZJ == null) {
                    MediaCodecUtil.LIZJ = MediaCodecUtil.LIZ("video/hevc");
                }
                C20058413Tn c20058413Tn4 = MediaCodecUtil.LIZJ;
                if (c20058413Tn4 == null) {
                    str3 = "";
                } else {
                    str3 = c20058413Tn4.LIZ;
                }
                jSONObject2.put("bytevc1_decoder_name", str3);
                if (MediaCodecUtil.LIZJ == null) {
                    MediaCodecUtil.LIZJ = MediaCodecUtil.LIZ("video/hevc");
                }
                C20058413Tn c20058413Tn5 = MediaCodecUtil.LIZJ;
                if (c20058413Tn5 != null) {
                    i3 = c20058413Tn5.LIZIZ;
                } else {
                    i3 = -1;
                }
                jSONObject2.put("bytevc1_width_limit", i3);
                if (MediaCodecUtil.LIZJ == null) {
                    MediaCodecUtil.LIZJ = MediaCodecUtil.LIZ("video/hevc");
                }
                C20058413Tn c20058413Tn6 = MediaCodecUtil.LIZJ;
                if (c20058413Tn6 != null) {
                    i4 = c20058413Tn6.LIZJ;
                }
                jSONObject2.put("bytevc1_height_limit", i4);
                jSONObject.put("hw_codec_info", jSONObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.sim6", "bupli", "java/lang/Exception", ProfileManager.VERSION);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final PlayerEvent playerEventLJJJLIIL = this.LIZ.LJJJLIIL();
        playerEventLJJJLIIL.LJIILIIL = (Map) this.LIZ.execCommand(C20047913Pm.e);
        final HashMap map = new HashMap((Map) this.LIZ.execCommand(C20070113Ya.e));
        if (str5 != null) {
            str4 = str5;
        }
        C13TZ c13tz = new C13TZ(str4);
        C20091713ce.LJIJI.LJFF.onEvent$playerkit_simapicommon_release(c13tz);
        C20091813cf.LJIJI.LJFF.onEvent$playerkit_simapicommon_release(c13tz);
        C20091913cg.LJIJI.LJFF.onEvent$playerkit_simapicommon_release(c13tz);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ?? r10 = new Runnable() { // from class: X.13aS
            @Override // java.lang.Runnable
            public final void run() {
                C13ZI c13zi = this.a;
                PlayerEvent playerEvent = playerEventLJJJLIIL;
                long j3 = jCurrentTimeMillis;
                long j4 = jElapsedRealtime;
                Map<String, String> map2 = map;
                String str6 = str5;
                JSONObject jSONObject3 = jSONObject;
                c13zi.getClass();
                if (!C20080313ao.LIZ(c13zi.LIZ.e)) {
                    playerEvent.LIZLLL = j3;
                    playerEvent.LJFF = j3;
                    playerEvent.LJ = j4;
                    playerEvent.LIZIZ(map2);
                    c13zi.LIZ.LIZLLL();
                    c13zi.LIZ.C.onPlayStop(str6);
                    SimplifyPlayerImpl simplifyPlayerImpl2 = c13zi.LIZ;
                    simplifyPlayerImpl2.C.onPlayStop(str6, simplifyPlayerImpl2.LIZLLL());
                    c13zi.LIZ.C.onPlayStop(str6, jSONObject3);
                    c13zi.LIZ.C.onPlayStop(str6, jSONObject3, playerEvent);
                }
            }
        };
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str5, r10) { // from class: X.13bh
            {
                Intrinsics.checkNotNullParameter(r10, "runnable");
            }
        });
        TraceDumpManager.LJIIIIZZ(2, str5);
    }

    public C13ZI(SimplifyPlayerImpl simplifyPlayerImpl) {
        this.LIZ = simplifyPlayerImpl;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJIIJ(int i) {
        String str;
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        simplifyPlayerImpl.r = 7;
        simplifyPlayerImpl.U = true;
        simplifyPlayerImpl.V = i;
        String str2 = simplifyPlayerImpl.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20082513bA c20082513bA = new C20082513bA(str);
        C20091713ce.LJIJI.LJI.onEvent$playerkit_simapicommon_release(c20082513bA);
        C20091813cf.LJIJI.LJI.onEvent$playerkit_simapicommon_release(c20082513bA);
        C20091913cg.LJIJI.LJI.onEvent$playerkit_simapicommon_release(c20082513bA);
        this.LIZ.A.LIZJ(new C20087113bu(str2, new ARunnableS53S1100000_40(this, str2, 4)));
    }

    public final void LJIILIIL(boolean z) {
        if (z) {
            this.LIZ.r = -1;
            return;
        }
        IPlayer iPlayer = this.LIZ.b;
        if (iPlayer == null || !iPlayer.LJJIJIL()) {
            return;
        }
        this.LIZ.b.setSurface(null);
        this.LIZ.b.release();
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        simplifyPlayerImpl.b = null;
        simplifyPlayerImpl.c.set(null);
        this.LIZ.r = 0;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.13bT] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJJZZIII(final boolean z) {
        String str;
        final String str2 = this.LIZ.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20081613b1 c20081613b1 = new C20081613b1(str, false);
        C20091713ce.LJIJI.LJIIJJI.onEvent$playerkit_simapicommon_release(c20081613b1);
        C20091813cf.LJIJI.LJIIJJI.onEvent$playerkit_simapicommon_release(c20081613b1);
        C20091913cg.LJIJI.LJIIJJI.onEvent$playerkit_simapicommon_release(c20081613b1);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ?? r0 = new Runnable() { // from class: X.13bT
            @Override // java.lang.Runnable
            public final void run() {
                C13ZI c13zi = this.a;
                c13zi.LIZ.C.onSeekEnd(str2, z);
            }
        };
        c20073113Ze.LIZJ(new C20083913bO(str2, r0) { // from class: X.13bk
            {
                Intrinsics.checkNotNullParameter(r0, "runnable");
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.13bK] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJLLJ(final float f) {
        String str;
        final String str2 = this.LIZ.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20079713ai c20079713ai = new C20079713ai(f, str);
        C20091713ce.LJIJI.LJIIL.onEvent$playerkit_simapicommon_release(c20079713ai);
        C20091813cf.LJIJI.LJIIL.onEvent$playerkit_simapicommon_release(c20079713ai);
        C20091913cg.LJIJI.LJIIL.onEvent$playerkit_simapicommon_release(c20079713ai);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ?? r0 = new Runnable() { // from class: X.13bK
            @Override // java.lang.Runnable
            public final void run() {
                C13ZI c13zi = this.a;
                c13zi.LIZ.C.onSpeedChanged(str2, f);
            }
        };
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str2, r0) { // from class: X.13bg
            {
                Intrinsics.checkNotNullParameter(r0, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onBuffering(boolean z) {
        String str;
        C20044113Oa c20044113Oa;
        C20044313Oc c20044313Oc;
        final String str2 = this.LIZ.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20081713b2 c20081713b2 = new C20081713b2(str, z);
        C20091713ce.LJIJI.LJIIJ.onEvent$playerkit_simapicommon_release(c20081713b2);
        C20091813cf.LJIJI.LJIIJ.onEvent$playerkit_simapicommon_release(c20081713b2);
        C20091913cg.LJIJI.LJIIJ.onEvent$playerkit_simapicommon_release(c20081713b2);
        if (z) {
            IPlayer iPlayer = this.LIZ.b;
            if ((iPlayer != null && iPlayer.getCurrentPosition() != 0) || this.LIZ.f11608m) {
                PlayerEvent playerEventLJJJLIIL = this.LIZ.LJJJLIIL();
                C20073113Ze c20073113Ze = this.LIZ.A;
                final ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(this, str2, playerEventLJJJLIIL, z, 3);
                c20073113Ze.LIZJ(new C20087813c1(str2, aRunnableS43S1200000_40) { // from class: X.13c5
                    {
                        Intrinsics.checkNotNullParameter(aRunnableS43S1200000_40, "runnable");
                    }
                });
            }
            SessionManager.LJJIIZ.LJJ(System.currentTimeMillis(), str2);
            return;
        }
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        if (simplifyPlayerImpl.f11608m) {
            simplifyPlayerImpl.u = SystemClock.elapsedRealtime();
        }
        SimplifyPlayerImpl simplifyPlayerImpl2 = this.LIZ;
        simplifyPlayerImpl2.f11608m = false;
        PlayerEvent playerEventLJJJLIIL2 = simplifyPlayerImpl2.LJJJLIIL();
        C20073113Ze c20073113Ze2 = this.LIZ.A;
        final ARunnableS43S1200000_40 aRunnableS43S1200000_402 = new ARunnableS43S1200000_40(this, str2, playerEventLJJJLIIL2, z, 4);
        c20073113Ze2.LIZJ(new C20087813c1(str2, aRunnableS43S1200000_402) { // from class: X.13c4
            {
                Intrinsics.checkNotNullParameter(aRunnableS43S1200000_402, "runnable");
            }
        });
        SessionManager sessionManager = SessionManager.LJJIIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (sessionManager) {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            if (((ArrayList) sessionManager.LJJIIJ).size() <= 0 || (c20044113Oa = (C20044113Oa) ((ArrayList) sessionManager.LJJIIJ).get(0)) == null || !TextUtils.equals(c20044113Oa.LIZ, str2)) {
                c20044113Oa = new C20044113Oa(str2);
                ((ArrayList) sessionManager.LJJIIJ).add(0, c20044113Oa);
            }
            if (((ArrayList) c20044113Oa.LIZIZ).size() > 0 && (c20044313Oc = (C20044313Oc) ((ArrayList) c20044113Oa.LIZIZ).get(0)) != null && c20044313Oc.LIZ == 0) {
                c20044313Oc.LIZ = jCurrentTimeMillis;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03c6 A[PHI: r5
      0x03c6: PHI (r5v3 int) = (r5v2 int), (r5v14 int) binds: [B:126:0x03c2, B:33:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03cb A[PHI: r4 r5
      0x03cb: PHI (r4v4 int) = (r4v3 int), (r4v24 int) binds: [B:129:0x03c7, B:36:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x03cb: PHI (r5v4 int) = (r5v3 int), (r5v13 int) binds: [B:129:0x03c7, B:36:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03d0 A[PHI: r4 r5 r7 r8
      0x03d0: PHI (r4v5 int) = (r4v4 int), (r4v23 int) binds: [B:132:0x03cc, B:42:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x03d0: PHI (r5v5 int) = (r5v4 int), (r5v12 int) binds: [B:132:0x03cc, B:42:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x03d0: PHI (r7v3 int) = (r7v2 int), (r7v10 int) binds: [B:132:0x03cc, B:42:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x03d0: PHI (r8v2 int) = (r8v1 int), (r8v9 int) binds: [B:132:0x03cc, B:42:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03d6 A[PHI: r1 r4 r5 r7 r8
      0x03d6: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v35 java.lang.String), (r1v35 java.lang.String) binds: [B:135:0x03d2, B:45:0x0146, B:47:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r4v6 int) = (r4v5 int), (r4v22 int), (r4v22 int) binds: [B:135:0x03d2, B:45:0x0146, B:47:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r5v6 int) = (r5v5 int), (r5v11 int), (r5v11 int) binds: [B:135:0x03d2, B:45:0x0146, B:47:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r7v4 int) = (r7v3 int), (r7v9 int), (r7v9 int) binds: [B:135:0x03d2, B:45:0x0146, B:47:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x03d6: PHI (r8v3 int) = (r8v2 int), (r8v8 int), (r8v8 int) binds: [B:135:0x03d2, B:45:0x0146, B:47:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032e  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.13ZF] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C20069613Xv r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZI.LJFF(X.13Xv):void");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJI(final int i, final long j) {
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        final String str = simplifyPlayerImpl.g;
        simplifyPlayerImpl.A.LIZJ(new C20086913bs(str, new Runnable() { // from class: X.13bU
            @Override // java.lang.Runnable
            public final void run() {
                C13ZI c13zi = this.a;
                String str2 = str;
                long j2 = j;
                int i2 = i;
                c13zi.LIZ.C.onBufferedTimeMs(str2, j2);
                c13zi.LIZ.C.onBufferedPercent(str2, j2, i2);
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public void onPlayerInternalEvent(int i, JSONObject jSONObject) {
        SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
        final String str = simplifyPlayerImpl.g;
        C20073113Ze c20073113Ze = simplifyPlayerImpl.A;
        final ARunnableS10S1201000_40 aRunnableS10S1201000_40 = new ARunnableS10S1201000_40(this, str, i, jSONObject, 2);
        c20073113Ze.LIZJ(new C20083713bM(str, aRunnableS10S1201000_40) { // from class: X.13bw
            {
                Intrinsics.checkNotNullParameter(aRunnableS10S1201000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LIZLLL(int i, int i2) {
        String str;
        String str2 = this.LIZ.g;
        long j = i;
        long j2 = i2;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20080513aq c20080513aq = new C20080513aq(str, j, j2);
        C20091713ce.LJIJI.LJIILJJIL.onEvent$playerkit_simapicommon_release(c20080513aq);
        C20091813cf.LJIJI.LJIILJJIL.onEvent$playerkit_simapicommon_release(c20080513aq);
        C20091913cg.LJIJI.LJIILJJIL.onEvent$playerkit_simapicommon_release(c20080513aq);
        this.LIZ.A.LIZJ(new C20087013bt(str2, new ARunnableS0S1102000_40(i, i2, this, str2, 0)));
        this.LIZ.T = j;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.13bL] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJLLLLLL(final float f, final int i) {
        String str;
        final String str2 = this.LIZ.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20081613b1 c20081613b1 = new C20081613b1(str, true);
        C20091713ce.LJIJI.LJIIJJI.onEvent$playerkit_simapicommon_release(c20081613b1);
        C20091813cf.LJIJI.LJIIJJI.onEvent$playerkit_simapicommon_release(c20081613b1);
        C20091913cg.LJIJI.LJIIJJI.onEvent$playerkit_simapicommon_release(c20081613b1);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ?? r0 = new Runnable() { // from class: X.13bL
            @Override // java.lang.Runnable
            public final void run() {
                C13ZI c13zi = this.a;
                c13zi.LIZ.C.onSeekStart(str2, i, f);
            }
        };
        c20073113Ze.LIZJ(new C20083913bO(str2, r0) { // from class: X.13bl
            {
                Intrinsics.checkNotNullParameter(r0, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void onVideoSizeChanged(final int i, final int i2) {
        final String str;
        final String str2 = this.LIZ.g;
        if (str2 == null) {
            str = "";
        } else {
            str = str2;
        }
        C20065113Wc c20065113Wc = new C20065113Wc(str, i, i2) { // from class: X.13ar
            public final String LIZIZ;
            public final int LIZJ;
            public final int LIZLLL;

            public final Object[] LIZIZ() {
                return new Object[]{this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C20080613ar) {
                    return CheckNpe.checkEqual(((C20080613ar) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            @Override // X.C20065113Wc
            public final String toString() {
                return CheckNpe.toStringFormat("VideoSizeEvent:%s,%s,%s", LIZIZ());
            }

            @Override // X.C20065113Wc
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                super(str);
                this.LIZIZ = str;
                this.LIZJ = i;
                this.LIZLLL = i2;
            }
        };
        C20091713ce.LJIJI.LJIIIIZZ.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20091813cf.LJIJI.LJIIIIZZ.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20091913cg.LJIJI.LJIIIIZZ.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ARunnableS0S1102000_40 aRunnableS0S1102000_40 = new ARunnableS0S1102000_40(i, i2, this, str2, 1);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str2, aRunnableS0S1102000_40) { // from class: X.13bj
            {
                Intrinsics.checkNotNullParameter(aRunnableS0S1102000_40, "runnable");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LJ(IResolution iResolution, int i) {
        boolean zLJJLIIIJJI;
        int currentQualityType;
        String currentResolutionCodecType;
        SimVideoExtra simVideoExtra;
        boolean zLJJLIIIJJI2 = false;
        if (PlayerSettingCenter.isJingXuanEnableManualSelect() || PlayerSettingCenter.isManualSelectReportSwitch()) {
            SimplifyPlayerImpl simplifyPlayerImpl = this.LIZ;
            simplifyPlayerImpl.getClass();
            SessionManager sessionManager = SessionManager.LJJIIZ;
            C13ZN c13znLJIIIZ = sessionManager.LJIIIZ(simplifyPlayerImpl.g);
            if (c13znLJIIIZ != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - c13znLJIIIZ.LJIILJJIL;
                if (jCurrentTimeMillis < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    int i2 = c13znLJIIIZ.LJIILL;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 == 4) {
                                    c13znLJIIIZ.LJI(jCurrentTimeMillis);
                                }
                            } else {
                                c13znLJIIIZ.LJII(jCurrentTimeMillis);
                            }
                        } else {
                            c13znLJIIIZ.LJFF(jCurrentTimeMillis);
                        }
                    } else {
                        synchronized (c13znLJIIIZ.LJII) {
                            c13znLJIIIZ.LJII.add(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                }
                if (c13znLJIIIZ.LJIILL == 0) {
                    int i3 = c13znLJIIIZ.LJIILLIIL;
                    if (i3 > i) {
                        c13znLJIIIZ.LJI++;
                    } else if (i3 < i) {
                        c13znLJIIIZ.LJFF++;
                    }
                }
                c13znLJIIIZ.LJIILL = 0;
                c13znLJIIIZ.LJIILJJIL = 0L;
                C20078213aT c20078213aT = new C20078213aT();
                IPlayer iPlayer = simplifyPlayerImpl.b;
                if (iPlayer != null) {
                    zLJJLIIIJJI = iPlayer.LJJLIIIJJI();
                } else {
                    zLJJLIIIJJI = false;
                }
                c20078213aT.LJII = zLJJLIIIJJI;
                ManualResolution manualResolution = sessionManager.LJJIIJZLJL;
                ManualResolution manualResolutionFromResolution = ManualResolution.Manual_Auto;
                if (manualResolution != manualResolutionFromResolution) {
                    manualResolutionFromResolution = ManualResolution.fromResolution(iResolution, zLJJLIIIJJI);
                }
                c20078213aT.LIZIZ = manualResolutionFromResolution;
                IPlayer iPlayerLJJJZ = simplifyPlayerImpl.LJJJZ();
                if (iPlayerLJJJZ != null) {
                    currentQualityType = iPlayerLJJJZ.getCurrentQualityType();
                } else {
                    currentQualityType = 0;
                }
                c20078213aT.LIZJ = currentQualityType;
                IPlayer iPlayerLJJJZ2 = simplifyPlayerImpl.LJJJZ();
                if (iPlayerLJJJZ2 != null) {
                    currentResolutionCodecType = iPlayerLJJJZ2.getCurrentResolutionCodecType();
                } else {
                    currentResolutionCodecType = null;
                }
                c20078213aT.LIZLLL = currentResolutionCodecType;
                c20078213aT.LJ = i;
                c20078213aT.LJFF = SimplifyPlayerImpl.LJJJJZ(i, simplifyPlayerImpl.g);
                c20078213aT.LJI = 0;
                c20078213aT.LJIILJJIL = System.currentTimeMillis();
                List<SimBitRate> listLIZLLL = sessionManager.LIZLLL(simplifyPlayerImpl.g);
                if (listLIZLLL != null) {
                    for (SimBitRate simBitRate : listLIZLLL) {
                        if (simBitRate != null && simBitRate.getBitRate() == i && (simVideoExtra = simBitRate.getSimVideoExtra()) != null) {
                            c20078213aT.LJIIIZ = simVideoExtra.getUFQInfo().getUFQSrc();
                            c20078213aT.LJIIJ = simVideoExtra.getUFQInfo().getUFQEnh();
                            c20078213aT.LJIIJJI = simVideoExtra.getUFQInfo().getUFQTrans();
                            c20078213aT.LJIIL = simVideoExtra.getUFQInfo().getUFQPlaybackOri();
                            c20078213aT.LJIILIIL = simVideoExtra.getUFQInfo().getUFQPlaybackSR();
                        }
                    }
                }
                c13znLJIIIZ.LJ(c20078213aT);
            }
        }
        IPlayer iPlayer2 = this.LIZ.b;
        if (iPlayer2 != null) {
            zLJJLIIIJJI2 = iPlayer2.LJJLIIIJJI();
        }
        ManualResolution manualResolution2 = SessionManager.LJJIIZ.LJJIIJZLJL;
        ManualResolution manualResolutionFromResolution2 = ManualResolution.Manual_Auto;
        if (manualResolution2 != manualResolutionFromResolution2) {
            manualResolutionFromResolution2 = ManualResolution.fromResolution(iResolution, zLJJLIIIJJI2);
        }
        SimplifyPlayerImpl simplifyPlayerImpl2 = this.LIZ;
        final String str = simplifyPlayerImpl2.g;
        C20073113Ze c20073113Ze = simplifyPlayerImpl2.A;
        final ARunnableS10S1201000_40 aRunnableS10S1201000_40 = new ARunnableS10S1201000_40(this, str, i, iResolution, 0);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str, aRunnableS10S1201000_40) { // from class: X.13bv
            {
                Intrinsics.checkNotNullParameter(aRunnableS10S1201000_40, "runnable");
            }
        });
        if (PlayerSettingCenter.isJingXuanEnableManualSelect()) {
            C20073113Ze c20073113Ze2 = this.LIZ.A;
            final ARunnableS10S1201000_40 aRunnableS10S1201000_402 = new ARunnableS10S1201000_40(this, str, i, manualResolutionFromResolution2, 1);
            c20073113Ze2.LIZJ(new AbstractC20074613Zt(str, aRunnableS10S1201000_402) { // from class: X.13bv
                {
                    Intrinsics.checkNotNullParameter(aRunnableS10S1201000_402, "runnable");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    public final void LIZIZ(int i, int i2, String str) {
        final String str2;
        final String str3 = this.LIZ.g;
        final BarrageMaskData barrageMaskData = new BarrageMaskData(i, i2, str);
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        C20065113Wc c20065113Wc = new C20065113Wc(str2, barrageMaskData) { // from class: X.13b4
            public static final /* synthetic */ int LIZLLL = 0;
            public final String LIZIZ;
            public final BarrageMaskData LIZJ;

            public final Object[] LIZIZ() {
                return new Object[]{this.LIZIZ, this.LIZJ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C20081913b4) {
                    return CheckNpe.checkEqual(((C20081913b4) obj).LIZIZ(), LIZIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZIZ());
            }

            @Override // X.C20065113Wc
            public final String toString() {
                return CheckNpe.toStringFormat("MaskInfoEvent:%s,%s", LIZIZ());
            }

            @Override // X.C20065113Wc
            public final String LIZ() {
                return this.LIZIZ;
            }

            {
                super(str2);
                this.LIZIZ = str2;
                this.LIZJ = barrageMaskData;
            }
        };
        C20091713ce.LJIJI.LJIILIIL.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20091813cf.LJIJI.LJIILIIL.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20091913cg.LJIJI.LJIILIIL.onEvent$playerkit_simapicommon_release(c20065113Wc);
        C20073113Ze c20073113Ze = this.LIZ.A;
        final ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(this, str3, barrageMaskData, 8);
        c20073113Ze.LIZJ(new AbstractC20074613Zt(str3, aRunnableS43S1200000_40) { // from class: X.13bX
            {
                Intrinsics.checkNotNullParameter(aRunnableS43S1200000_40, "runnable");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r26, int r27, java.lang.Object r28, java.util.Map r29) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZI.LJIIIIZZ(int, int, java.lang.Object, java.util.Map):void");
    }
}
