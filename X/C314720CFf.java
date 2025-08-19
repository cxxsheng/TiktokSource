package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.interact.IKTVLiveCoreInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314720CFf implements C0CDS {
    public final C0CBI LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final List<Integer> LJ;
    public final boolean LJFF;
    public final IRoom LJI;

    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    @Override // X.C0CDS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C314720CFf.LIZIZ():void");
    }

    public final void LIZLLL(boolean z) {
        Client client = this.LIZ.getClient();
        if (client != null) {
            client.LLJILJIL(z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOnlyConsumeAllRemoteSei ");
            sb.append(z);
            ALogger.i("VoiceRtcManager", StringBuilderCache.release(sb));
        }
    }

    public C314720CFf(C0CBI rtcManager) {
        int iZk1;
        int curUILayout;
        IRoom mRoom;
        IInteractService iInteractService;
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        this.LIZ = rtcManager;
        this.LIZIZ = true;
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null) {
            iZk1 = c0c9zLIZ.Zk1();
        } else {
            iZk1 = 0;
        }
        this.LIZJ = iZk1;
        if (C0C92.LIZ() != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null) {
            curUILayout = iInteractService.getCurUILayout();
        } else {
            curUILayout = 0;
        }
        this.LIZLLL = curUILayout;
        this.LJ = CollectionsKt__CollectionsJVMKt.listOf(5);
        C0C9Z c0c9zLIZ2 = C0C92.LIZ();
        this.LJFF = c0c9zLIZ2 != null ? c0c9zLIZ2.isAnchor() : false;
        C0C9Z c0c9zLIZ3 = C0C92.LIZ();
        this.LJI = (c0c9zLIZ3 == null || (mRoom = c0c9zLIZ3.getMRoom()) == null) ? (IRoom) C21248617yr.LIZLLL(IRoom.class) : mRoom;
    }

    @Override // X.C0CDS
    public final void LIZ(C312290C5w event) {
        int iIntValue;
        Config.InteractMode interactMode;
        boolean z;
        boolean z2;
        DataCenter dataCenter;
        int i;
        IKTVLiveCoreInfo ktvLiveCoreInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = event.LIZ;
        if (i2 == this.LIZJ && event.LIZIZ == this.LIZLLL) {
            return;
        }
        this.LIZJ = i2;
        this.LIZLLL = event.LIZIZ;
        C0CBI c0cbi = this.LIZ;
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue != 9) {
            if (iIntValue != 10) {
                interactMode = Config.InteractMode.FM;
            } else {
                interactMode = Config.InteractMode.SHARE_VIDEO;
            }
        } else {
            interactMode = Config.InteractMode.KTV;
        }
        c0cbi.LJIIJ(interactMode);
        this.LIZ.LJJII(event.LIZ, "onSceneChanged");
        if (event.LIZ != 9) {
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ = this.LIZ.LJIIIZ();
            if (interfaceC639450OvsLJIIIZ != null) {
                interfaceC639450OvsLJIIIZ.enableEffect(false);
            }
            if (!this.LJFF && this.LIZ.LJJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("guest scene=");
                sb.append(event.LIZ);
                sb.append(", stopVideoCapture");
                ALogger.i("VoiceRtcManager", StringBuilderCache.release(sb));
                ILinkMediaManager iLinkMediaManagerLIZ = this.LIZ.LIZ();
                if (iLinkMediaManagerLIZ != null) {
                    iLinkMediaManagerLIZ.stopVideoCapture();
                }
            }
        } else if (!this.LJFF && this.LIZ.LJJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("guest scene=");
            sb2.append(event.LIZ);
            sb2.append(", startVideoCapture");
            ALogger.i("VoiceRtcManager", StringBuilderCache.release(sb2));
            ILinkMediaManager iLinkMediaManagerLIZ2 = this.LIZ.LIZ();
            if (iLinkMediaManagerLIZ2 != null) {
                iLinkMediaManagerLIZ2.startVideoCapture();
            }
        }
        if (this.LJFF) {
            if (event instanceof C0C7I) {
                C0C7I c0c7i = (C0C7I) event;
                String str = c0c7i.LJII;
                IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge = c0c7i.LJIIIIZZ;
                if (iMultiLiveCoreInfoBridge != null && (ktvLiveCoreInfo = iMultiLiveCoreInfoBridge.getKtvLiveCoreInfo()) != null && event.LIZ == 9) {
                    String liveCoreInfo = ktvLiveCoreInfo.getLiveCoreInfo("4");
                    if (liveCoreInfo != null && liveCoreInfo.length() != 0) {
                        str = liveCoreInfo;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("use KTVLiveCoreInfo ");
                    sb3.append(liveCoreInfo);
                    sb3.append(' ');
                    sb3.append(event.LIZ);
                    ALogger.e("VoiceRtcManager", StringBuilderCache.release(sb3));
                }
                this.LIZ.LJIIIIZZ(c0c7i.LJI);
                this.LIZ.LJJLIIIIJ(str);
            }
            if (!event.LIZLLL && event.LIZ != 0) {
                if (this.LIZJ == 10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C0C9Z c0c9zLIZ = C0C92.LIZ();
                if (c0c9zLIZ != null && (dataCenter = c0c9zLIZ.b) != null && Intrinsics.areEqual(dataCenter.get("data_live_core_video_started_capture", (String) Boolean.FALSE), Boolean.TRUE)) {
                    if (z2) {
                        i = 4;
                    } else {
                        i = 5;
                    }
                    ILinkMediaManager iLinkMediaManagerLIZ3 = this.LIZ.LIZ();
                    if (iLinkMediaManagerLIZ3 != null) {
                        iLinkMediaManagerLIZ3.switchVideoCapture(i);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("anchor scene change, switch capture to ");
                    sb4.append(i);
                    ALogger.w("VoiceRtcManager", StringBuilderCache.release(sb4));
                }
            }
            if (event.LIZ == 10) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("anchorSwitchScene ");
            sb5.append(this.LIZJ);
            LIZJ(StringBuilderCache.release(sb5), z);
        }
        if (this.LIZ.LJJ()) {
            if (this.LJ.contains(Integer.valueOf(event.LIZ))) {
                LIZLLL(true);
            } else {
                LIZLLL(false);
            }
        }
    }

    public final void LIZJ(String reason, boolean z) {
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        LiveCore liveCore;
        ILayerControl.ILayer localOriginLayer;
        ILayerControl.ILayer localOriginLayer2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (((Boolean) C0Q6W.LJLZ.getValue(null, C0Q6W.LIZ[93])).booleanValue() && (interfaceC639450OvsLJIIIZ = this.LIZ.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null) {
            boolean z2 = this.LIZIZ;
            this.LIZIZ = z;
            if (z) {
                ILayerControl layerControl = liveCore.getLayerControl();
                if (layerControl != null && (localOriginLayer2 = layerControl.getLocalOriginLayer()) != null) {
                    localOriginLayer2.resume();
                }
            } else {
                ILayerControl layerControl2 = liveCore.getLayerControl();
                if (layerControl2 != null && (localOriginLayer = layerControl2.getLocalOriginLayer()) != null) {
                    localOriginLayer.pause();
                }
            }
            C0CB7.LJIIL(reason, z, z2);
        }
    }
}
