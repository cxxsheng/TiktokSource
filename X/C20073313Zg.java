package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.13Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20073313Zg {
    public final PlayRequest LIZ = new PlayRequest();

    public final PlayRequest LIZ() {
        MetaInfo metaInfo;
        PlayRequest playRequest = this.LIZ;
        if (playRequest.LJJLIIIJILLIZJL == null) {
            SimVideo simVideo = playRequest.LIZJ;
            if (simVideo != null) {
                metaInfo = simVideo.getMetaInfo();
            } else {
                metaInfo = null;
            }
            playRequest.LJJLIIIJILLIZJL = metaInfo;
        }
        return this.LIZ;
    }

    public final void LJFF(String str) {
        if (str != null) {
            this.LIZ.setTag(str);
        }
    }

    public final void LIZIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        PlayRequest playRequest = this.LIZ;
        playRequest.getClass();
        playRequest.LJJJLL = actionType;
    }

    public final void LJ(String str) {
        if (str != null) {
            PlayRequest playRequest = this.LIZ;
            playRequest.getClass();
            playRequest.LJIIZILJ = str;
        }
    }

    public final void LIZLLL(SimPlayOption simPlayOption) {
        PlayRequest playRequest = this.LIZ;
        if (simPlayOption == null) {
            simPlayOption = C1653650t1c.LIZ("PlayRequest-DEF");
        }
        playRequest.getClass();
        Intrinsics.checkNotNullParameter(simPlayOption, "<set-?>");
        playRequest.LJJLIIIJLJLI = simPlayOption;
    }

    public final void LIZJ(String str) {
        String strSubstring;
        IRadarTransmitter iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ();
        if ((iRadarTransmitterLJIIIIZZ != null && !iRadarTransmitterLJIIIIZZ.enabled()) || TextUtils.isEmpty(str)) {
            return;
        }
        if (str != null) {
            strSubstring = str.substring(0, RangesKt___RangesKt.coerceAtMost(6, str.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        PlayRequest playRequest = this.LIZ;
        playRequest.LJJLIIIJ = strSubstring;
        SimVideo simVideo = playRequest.LIZJ;
        if (simVideo == null) {
            return;
        }
        SimVideoUrlModel playAddr = simVideo.getPlayAddr();
        if (playAddr != null) {
            playAddr.setLogLabel(strSubstring);
        }
        SimVideoUrlModel playAddrH264 = simVideo.getPlayAddrH264();
        if (playAddrH264 != null) {
            playAddrH264.setLogLabel(strSubstring);
        }
        SimVideoUrlModel playAddrBytevc1 = simVideo.getPlayAddrBytevc1();
        if (playAddrBytevc1 != null) {
            playAddrBytevc1.setLogLabel(strSubstring);
        }
        List<SimBitRate> bitRate = simVideo.getBitRate();
        if (bitRate == null) {
            return;
        }
        for (SimBitRate simBitRate : bitRate) {
            SimUrlModel simUrlModel = simBitRate.playAddrBytevc1;
            if (simUrlModel != null) {
                simUrlModel.setLogLabel(strSubstring);
            }
            SimUrlModel playAddr2 = simBitRate.getPlayAddr();
            if (playAddr2 != null) {
                playAddr2.setLogLabel(strSubstring);
            }
        }
    }
}
