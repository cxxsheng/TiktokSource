package X;

import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12TQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TQ implements C12UP, C12UB {
    public final String LIZ;
    public boolean LIZIZ;

    public final void LJIILL() {
        if (!this.LIZIZ) {
            HamletWorldRtcMgr.LIZIZ(this);
            HamletWorldRtcMgr.LIZ(this);
            this.LIZIZ = true;
        }
    }

    public C12TQ(String tunnel) {
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        this.LIZ = tunnel;
    }

    @Override // X.C12UB
    public final void LIZ(int i) {
        LJIILJJIL("onRtcEngineWarning", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("warn", Integer.valueOf(i))));
    }

    @Override // X.C12UP
    public final void LIZJ(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        LJIILJJIL("onLeaveRtcChannel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("channel_id", channelId)));
    }

    @Override // X.C12UP
    public final void LJII(boolean z) {
        LJIILJJIL("onLocalAudioMuteChanged", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("muted", Boolean.valueOf(z))));
    }

    @Override // X.C12UP
    public final void LJIIL(boolean z) {
        LJIILJJIL("onLocalAudioEnableChanged", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enabled", Boolean.valueOf(z))));
    }

    @Override // X.C12UB
    public final void LJIILIIL(int i) {
        LJIILJJIL("onRtcEngineError", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("err", Integer.valueOf(i))));
    }

    public final void LJIILJJIL(String str, Map map) {
        VBridgeManager.call(this.LIZ, str, map, null);
    }

    @Override // X.C12UP
    public final void LJIIJ(String str, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LJIILJJIL("onRtcUserJoined", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", userId)));
    }

    @Override // X.C12UB
    public final void LJIIJJI(int i, String str) {
        LJIILJJIL("onRtcFirstLocalAudioFrame", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("stream_index", Integer.valueOf(i))));
    }

    @Override // X.C12UB
    public final void LIZIZ(String str, String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LJIILJJIL("onRtcUserEnableLocalAudio", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", userId), TuplesKt.to("enabled", Boolean.valueOf(z))));
    }

    @Override // X.C12UP
    public final void LIZLLL(String str, String userId, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LJIILJJIL("onRtcUserMuteAudio", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", userId), TuplesKt.to("muted", Boolean.valueOf(z))));
    }

    @Override // X.C12UB
    public final void LJI(int i, String str, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LJIILJJIL("onRtcFirstRemoteAudioFrame", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", userId), TuplesKt.to("stream_index", Integer.valueOf(i))));
    }

    @Override // X.C12UP
    public final void LJIIIIZZ(int i, String str, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LJIILJJIL("onRtcUserLeave", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", userId), TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i))));
    }

    @Override // X.C12UP
    public final void LJ(int i, int i2, String str, String str2) {
        LJIILJJIL("onRtcNetworkQuality", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", str2), TuplesKt.to("tx_quality", Integer.valueOf(i)), TuplesKt.to("rx_quality", Integer.valueOf(i2)), TuplesKt.to("__VB_PARAM_HF__", 1)));
    }

    @Override // X.C12UP
    public final void LJIIIZ(int i, int i2, String channelId, String userId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        LJIILJJIL("onRtcChannelStateChanged", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", channelId), TuplesKt.to("user_id", userId), TuplesKt.to("state", Integer.valueOf(i)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i2))));
    }

    @Override // X.C12UB
    public final void LJFF(int i, int i2, int i3, int i4, String str, String str2) {
        LJIILJJIL("onRtcAudioVolumeIndication", MapsKt__MapsKt.mapOf(TuplesKt.to("channel_id", str), TuplesKt.to("user_id", str2), TuplesKt.to("total", Integer.valueOf(i)), TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("linear_volume", Integer.valueOf(i3)), TuplesKt.to("nonlinear_volume", Integer.valueOf(i4)), TuplesKt.to("__VB_PARAM_HF__", 1)));
    }
}
