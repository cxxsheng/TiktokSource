package com.bytedance.android.live.liveinteract.voicechat;

import X.C0C0Z;
import X.C0CB7;
import X.C0Q6W;
import X.C309430Bxq;
import X.C312800C7v;
import X.C313810CBs;
import X.C313820CBt;
import X.C313830CBu;
import X.InterfaceC309820ByT;
import X.InterfaceC309940Byf;
import X.InterfaceC313390CAc;
import X.InterfaceC639450Ovs;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MuteStateChecker implements C0C0Z {
    public final DataCenter LIZ;
    public final LinkUserInfoCenterV2 LIZIZ;
    public final VoiceChatMuteManager LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public long LJFF;
    public long LJI;
    public final boolean LJII;

    @Override // X.C0C0Z
    public final void LIZIZ() {
        UtilityKotlinExtentionsKt.LJIIZILJ(2000L, false, false, new ALambdaS837S0100000_6(this, 128));
    }

    public final InterfaceC639450Ovs LIZJ() {
        InterfaceC313390CAc interfaceC313390CAcR3;
        InterfaceC639450Ovs interfaceC639450OvsGuestLiveStream;
        if (this.LIZLLL) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                return interfaceC309820ByTLIZ.c();
            }
            return null;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null && (interfaceC639450OvsGuestLiveStream = iVoiceChatGuestServiceLIZ.guestLiveStream()) != null) {
            return interfaceC639450OvsGuestLiveStream;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && (interfaceC313390CAcR3 = interfaceC309940ByfLIZ.R3()) != null) {
            return interfaceC313390CAcR3.getLiveStream();
        }
        return null;
    }

    @Override // X.C0C0Z
    public final void LIZ(String timing, boolean z) {
        boolean zAudioMute;
        String strRelease;
        Intrinsics.checkNotNullParameter(timing, "timing");
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ == null || !iVoiceChatAdminServiceLIZ.isEngineOn()) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isEngineOn()) {
                return;
            }
        }
        InterfaceC639450Ovs interfaceC639450OvsLIZJ = LIZJ();
        if (interfaceC639450OvsLIZJ == null) {
            return;
        }
        if (!this.LIZLLL && this.LJ) {
            zAudioMute = interfaceC639450OvsLIZJ.audioMute();
        } else {
            LiveCore liveCore = interfaceC639450OvsLIZJ.getLiveCore();
            if (liveCore != null) {
                zAudioMute = liveCore.audioMute();
            } else {
                return;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = this.LIZIZ.S(C309430Bxq.LJJJJZI(), null);
        if (iLinkPlayerInfoBridgeS == null) {
            return;
        }
        Boolean bool = (Boolean) this.LIZ.get("data_self_is_silenced", (String) Boolean.FALSE);
        if (iLinkPlayerInfoBridgeS.getSilenceStatus() == 0 && zAudioMute) {
            strRelease = "list unSilence but liveCoreMute;";
        } else if (iLinkPlayerInfoBridgeS.getSilenceStatus() != 0 && !zAudioMute) {
            strRelease = "list silence but liveCoreUnMute;";
        } else {
            strRelease = "";
        }
        if (z) {
            if (bool.booleanValue() && !zAudioMute) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("local silence but liveCoreUnMute;");
                strRelease = StringBuilderCache.release(sb);
            } else if (!bool.booleanValue() && zAudioMute) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("local unSilence but liveCoreMute;");
                strRelease = StringBuilderCache.release(sb2);
            } else if (bool.booleanValue() && iLinkPlayerInfoBridgeS.getSilenceStatus() == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("local silence but list unSilence;");
                strRelease = StringBuilderCache.release(sb3);
            } else if (!bool.booleanValue() && iLinkPlayerInfoBridgeS.getSilenceStatus() != 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append("local unSilence but list silence;");
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        if (strRelease.length() > 0) {
            int silenceStatus = iLinkPlayerInfoBridgeS.getSilenceStatus();
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("timing", timing);
            linkedHashMap.put("error_msg", strRelease);
            linkedHashMap.put("list_status", Integer.valueOf(silenceStatus));
            linkedHashMap.put("audio_mute", Boolean.valueOf(zAudioMute));
            linkedHashMap.put("local_state", Boolean.valueOf(zBooleanValue));
            C0CB7.LJLJJL("self_mute_state_error", linkedHashMap);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("checkSelfMuteState ");
        sb5.append(timing);
        sb5.append(" errorMsg=");
        sb5.append(strRelease);
        ALogger.i("ttlive_link", StringBuilderCache.release(sb5));
    }

    public MuteStateChecker(DataCenter dataCenter, LinkUserInfoCenterV2 userInfoCenter, VoiceChatMuteManager voiceChatMuteManager) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfoCenter, "userInfoCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = userInfoCenter;
        this.LIZJ = voiceChatMuteManager;
        boolean z = false;
        this.LIZLLL = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.LJ = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).isLiveTypeAudio();
        if (C0Q6W.LJIILJJIL().LIZ && C0Q6W.LJJJJJL()) {
            z = true;
        }
        this.LJII = z;
    }
}
