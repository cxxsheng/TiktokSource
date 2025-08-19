package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.KTV_HARDWARE_ECHO_AB;
import com.bytedance.android.livesdk.config.LIVE_KTV_SUPPORT_SOFT_WARE_EAR_MONITOR;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.0PAT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAT implements C0PAC {
    public final C0C8C LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final Map<String, Integer> LIZLLL;
    public int LJ;
    public final C0PAQ LJFF;

    @Override // X.C0PAC
    public final float LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C0PAC
    public final float LJ() {
        return this.LIZJ;
    }

    @Override // X.C0PAC
    public final int LJI() {
        return this.LJ;
    }

    public final C0C8G LJIIIIZZ() {
        C0C8C c0c8c = this.LIZ;
        if (c0c8c != null) {
            return (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        }
        return null;
    }

    @Override // X.C0PAC
    public final int LIZ() {
        if (this.LJ > KtvSettingHelper.LIZLLL().LJ()) {
            return KtvSettingHelper.LIZLLL().LJ();
        }
        return this.LJ;
    }

    public final IAudioFilterManager LJII() {
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        C0C8G c0c8gLJIIIIZZ = LJIIIIZZ();
        if (c0c8gLJIIIIZZ != null && (c0cbiLJLJLJ = c0c8gLJIIIIZZ.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
            return interfaceC639450OvsLJIIIZ.getAudioFilterMgr();
        }
        return null;
    }

    @Override // X.C0PAC
    public final void LIZIZ(float f) {
        if (0.0f <= f && f <= KtvSettingHelper.LIZLLL().LJFF()) {
            float f2 = f / 100.0f;
            this.LIZIZ = f;
            IAudioFilterManager iAudioFilterManagerLJII = LJII();
            if (iAudioFilterManagerLJII != null) {
                iAudioFilterManagerLJII.setVoiceVolume(f2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVoiceVolume ");
            sb.append(f2);
            C0AZG.LIZ("ConcertVolumeController", StringBuilderCache.release(sb));
            C630650Ohg.LIZ(f2, "ConcertVolumeController#setVoiceVolume");
        }
    }

    @Override // X.C0PAC
    public final void LIZLLL(float f) {
        if (0.0f <= f && f <= KtvSettingHelper.LIZLLL().LJFF()) {
            float f2 = f / 100.0f;
            PluginProperty<Float> pluginProperty = C0C07.LJJLIIJ;
            Float fValueOf = Float.valueOf(f / KtvSettingHelper.LIZLLL().LJFF());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, fValueOf);
            this.LIZIZ = f;
            IAudioFilterManager iAudioFilterManagerLJII = LJII();
            if (iAudioFilterManagerLJII != null) {
                iAudioFilterManagerLJII.setVoiceVolume(f2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateVoiceVolume ");
            sb.append(f2);
            C0AZG.LIZ("ConcertVolumeController", StringBuilderCache.release(sb));
            C630650Ohg.LIZ(f2, "ConcertVolumeController#updateVoiceVolume");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0CL2, X.0PAQ] */
    public C0PAT(C0C8C c0c8c) {
        Float fValueOf;
        float fLIZJ;
        float fLJFF;
        float fLIZ;
        float fLIZLLL;
        C0CBI c0cbiLJLJLJ;
        this.LIZ = c0c8c;
        PluginProperty<Float> pluginProperty = C0C07.LJJLIIJ;
        Float fLIZ2 = pluginProperty.LIZ();
        if (fLIZ2 != null) {
            fValueOf = Float.valueOf(fLIZ2.floatValue());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, -1.0f)) {
            fLJFF = pluginProperty.LIZ().floatValue();
            fLIZJ = KtvSettingHelper.LIZLLL().LJFF();
        } else {
            fLIZJ = KtvSettingHelper.LIZLLL().LIZJ();
            fLJFF = KtvSettingHelper.LIZLLL().LJFF();
        }
        this.LIZIZ = fLJFF * fLIZJ;
        PluginProperty<Float> pluginProperty2 = C0C07.LJJLIIIJILLIZJL;
        Float fLIZ3 = pluginProperty2.LIZ();
        if (!Intrinsics.areEqual(fLIZ3 != null ? Float.valueOf(fLIZ3.floatValue()) : null, -1.0f)) {
            fLIZLLL = pluginProperty2.LIZ().floatValue();
            fLIZ = KtvSettingHelper.LIZLLL().LIZLLL();
        } else {
            fLIZ = KtvSettingHelper.LIZLLL().LIZ();
            fLIZLLL = KtvSettingHelper.LIZLLL().LIZLLL();
        }
        this.LIZJ = fLIZLLL * fLIZ;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = (int) (KtvSettingHelper.LIZLLL().LJ() * KtvSettingHelper.LIZLLL().LIZIZ());
        ?? r1 = new C0CIM() { // from class: X.0PAQ
            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void C7() {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void E7(int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
                C0PAR.LIZIZ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLJLL(String str) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
                C0PAR.LIZ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
                C0PAR.LIZJ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Nb(int i, String deviceId, int i2) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
                C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Yd(int i, int i2, String taskId) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
            }

            @Override // X.C0CIM, X.C0CL2
            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void i4() {
                C0C8Z.LJIJI(this);
            }

            @Override // X.C0CIM, X.C0CL2
            /* renamed from: if */
            public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
                C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
            }

            @Override // X.C0CIM, X.C0CL2
            public void n6(String interactId, int i) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJJ(String interactId, Boolean bool) throws JSONException {
                int iIntValue;
                C0CBI c0cbiLJLJLJ2;
                Client client;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                C0PAT c0pat = this.a;
                c0pat.getClass();
                if (interactId.length() != 0 && bool != null && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    Integer num = (Integer) ((LinkedHashMap) c0pat.LIZLLL).get(interactId);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = c0pat.LJ;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePlaybackVolumeWhenPushStreamChanged, volume: ");
                    sb.append(iIntValue);
                    sb.append(", currentVolume: ");
                    sb.append(c0pat.LJ);
                    ALogger.i("ConcertVolumeController", StringBuilderCache.release(sb));
                    C0C8G c0c8gLJIIIIZZ = c0pat.LJIIIIZZ();
                    if (c0c8gLJIIIIZZ != null && (c0cbiLJLJLJ2 = c0c8gLJIIIIZZ.LJLJLJ()) != null && (client = c0cbiLJLJLJ2.getClient()) != null) {
                        client.setRemoteAudioPlaybackVolume(interactId, iIntValue);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(interactId, "linkmic_robot", false, 2, null)) {
                        float f = iIntValue;
                        C0PAN.LIZJ(f, f / KtvSettingHelper.LIZLLL().LJ(), interactId, "remote user join rtc");
                    }
                }
            }
        };
        this.LJFF = r1;
        C0C8G c0c8gLJIIIIZZ = LJIIIIZZ();
        if (c0c8gLJIIIIZZ != null && (c0cbiLJLJLJ = c0c8gLJIIIIZZ.LJLJLJ()) != 0) {
            c0cbiLJLJLJ.LJIILJJIL(r1);
        }
    }

    @Override // X.C0PAC
    public final void LJFF(int i) {
        Iterable iterableEmptyList;
        C0CBI c0cbiLJLJLJ;
        Client client;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDefaultPlaybackVolume, volume: ");
        sb.append(i);
        ALogger.i("ConcertVolumeController", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) == null || (iterableEmptyList = linkUserInfoCenter.getOnlineUserList()) == null) {
            iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableEmptyList.iterator();
        while (it.hasNext()) {
            String interactId = ((ILinkPlayerInfoBridge) it.next()).getInteractId();
            if (interactId != null) {
                arrayList.add(interactId);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!this.LIZLLL.containsKey(next)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String str = (String) it3.next();
            C0C8G c0c8gLJIIIIZZ = LJIIIIZZ();
            if (c0c8gLJIIIIZZ != null && (c0cbiLJLJLJ = c0c8gLJIIIIZZ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                client.setRemoteAudioPlaybackVolume(str, i);
            }
        }
        this.LJ = i;
    }

    @Override // X.C0PAC
    public final void LJIIIZ(float f) {
        boolean z;
        boolean z2;
        IAudioFilterManager iAudioFilterManagerLJII;
        IAudioFilterManager iAudioFilterManagerLJII2;
        IAudioFilterManager iAudioFilterManagerLJII3;
        if (0.0f <= f && f <= KtvSettingHelper.LIZLLL().LIZLLL()) {
            float f2 = f / 100.0f;
            PluginProperty<Float> pluginProperty = C0C07.LJJLIIIJILLIZJL;
            Float fValueOf = Float.valueOf(f / KtvSettingHelper.LIZLLL().LIZLLL());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, fValueOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("supportHardWareEcho: ktv_hardware_echo_ab=");
            KTV_HARDWARE_ECHO_AB ktv_hardware_echo_ab = KTV_HARDWARE_ECHO_AB.INSTANCE;
            sb.append(ktv_hardware_echo_ab.getValue());
            sb.append(" ;;audioFilterManager?.isSupportHardWareEarMonitor=");
            IAudioFilterManager iAudioFilterManagerLJII4 = LJII();
            if (iAudioFilterManagerLJII4 != null && iAudioFilterManagerLJII4.isSupportHardWareEarMonitor()) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALogger.e("ConcertVolumeController", StringBuilderCache.release(sb));
            Boolean value = ktv_hardware_echo_ab.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue() && (iAudioFilterManagerLJII3 = LJII()) != null && iAudioFilterManagerLJII3.isSupportHardWareEarMonitor()) {
                IAudioFilterManager iAudioFilterManagerLJII5 = LJII();
                if (iAudioFilterManagerLJII5 != null) {
                    iAudioFilterManagerLJII5.setHardwareEarMonitorVolume(f2);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("supportSoftWareEcho: setting=");
                LIVE_KTV_SUPPORT_SOFT_WARE_EAR_MONITOR live_ktv_support_soft_ware_ear_monitor = LIVE_KTV_SUPPORT_SOFT_WARE_EAR_MONITOR.INSTANCE;
                Boolean value2 = live_ktv_support_soft_ware_ear_monitor.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                sb2.append(value2.booleanValue());
                sb2.append(" ;; enable_ktv_software_echo=");
                IAudioFilterManager iAudioFilterManagerLJII6 = LJII();
                if (iAudioFilterManagerLJII6 != null && iAudioFilterManagerLJII6.isSupportSoftWareEarMonitor()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb2.append(z2);
                ALogger.e("ConcertVolumeController", StringBuilderCache.release(sb2));
                Boolean value3 = live_ktv_support_soft_ware_ear_monitor.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                if (value3.booleanValue() && (iAudioFilterManagerLJII = LJII()) != null && iAudioFilterManagerLJII.isSupportSoftWareEarMonitor() && (iAudioFilterManagerLJII2 = LJII()) != null) {
                    iAudioFilterManagerLJII2.setSoftwareEarMonitorVolume(f2);
                }
            }
            this.LIZJ = f;
        }
    }

    @Override // X.C0PAC
    public final void setRemoteAudioPlaybackVolume(String interactId, int i) {
        C0CBI c0cbiLJLJLJ;
        Client client;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteAudioPlaybackVolume, interactId: ");
        sb.append(interactId);
        sb.append(", volume: ");
        sb.append(i);
        ALogger.i("ConcertVolumeController", StringBuilderCache.release(sb));
        this.LIZLLL.put(interactId, Integer.valueOf(i));
        C0C8G c0c8gLJIIIIZZ = LJIIIIZZ();
        if (c0c8gLJIIIIZZ != null && (c0cbiLJLJLJ = c0c8gLJIIIIZZ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.setRemoteAudioPlaybackVolume(interactId, i);
        }
    }
}
