package X;

import android.os.SystemClock;
import com.bytedance.android.xr.business.ab.SettingsXrBluetoothUsageReport;
import com.bytedance.android.xr.business.ab.XrAudioOutputSwitch;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.group.room.WindowType;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xrsdk.api.model.XrMediaType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.VideoDeviceType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817870xIU implements InterfaceC1813980xCD, InterfaceC1823600xRj {
    public long A;
    public final XrRoomInfo a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public boolean k;
    public XrMediaType l;

    /* renamed from: m, reason: collision with root package name */
    public WindowType f3759m;
    public long n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final Set<Long> s;

    /* renamed from: t, reason: collision with root package name */
    public int f3760t;
    public long u;
    public boolean v;
    public long w;
    public long x;
    public boolean y;
    public long z;

    @Override // X.InterfaceC1823600xRj
    public final void LJLJL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLJ() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLLL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLILLLL(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLL(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLL(String str, String str2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLLLL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLZ(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZ(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLD(AudioDeviceType audioDeviceType, int i) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLF(boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFF(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFFF(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFII(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFZ(String str, VideoDeviceType videoDeviceType, int i, int i2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLI(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIFFJFJJ(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIII(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIILZ(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIZ(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJI(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIL(Boolean bool, Integer num, String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILZ(String str, MediaStreamType mediaStreamType) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionInterrupted() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionLost() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionStateChanged(int i, int i2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZI() {
        if (this.a.LJJIIZI()) {
            LJII();
            LJIIJ();
        }
    }

    public final void LJIIIZ() {
        WindowType windowType;
        if (!this.r) {
            windowType = WindowType.INVALID;
        } else if (this.k) {
            windowType = WindowType.FLOATING;
        } else {
            windowType = WindowType.FULLSCREEN;
        }
        WindowType windowType2 = this.f3759m;
        if (windowType == windowType2) {
            return;
        }
        this.f3759m = windowType;
        LIZJ(windowType2, SystemClock.elapsedRealtime());
    }

    public final void LJII() {
        boolean zIsUsingBluetooth;
        if (SettingsXrBluetoothUsageReport.LIZ() && !XrAudioOutputSwitch.LIZ()) {
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                zIsUsingBluetooth = iXRLiveCore.isUsingBluetooth();
            } else {
                zIsUsingBluetooth = false;
            }
            LIZ(SystemClock.elapsedRealtime(), this.v);
            this.v = zIsUsingBluetooth;
        }
    }

    public final void LJIIJ() {
        boolean zIsUsingWiredHeadset;
        if (SettingsXrBluetoothUsageReport.LIZ() && !XrAudioOutputSwitch.LIZ()) {
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null) {
                zIsUsingWiredHeadset = iXRLiveCore.isUsingWiredHeadset();
            } else {
                zIsUsingWiredHeadset = false;
            }
            LIZLLL(SystemClock.elapsedRealtime(), this.y);
            this.y = zIsUsingWiredHeadset;
        }
    }

    public final void LJIIIIZZ() {
        XrMediaType xrMediaType;
        if (!this.r) {
            xrMediaType = XrMediaType.INVALID;
        } else if (this.q) {
            xrMediaType = XrMediaType.CO_PLAY_GAME;
        } else if (this.p) {
            xrMediaType = XrMediaType.CO_PLAY_WATCH;
        } else if (this.o) {
            xrMediaType = XrMediaType.VIDEO;
        } else {
            xrMediaType = XrMediaType.AUDIO;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trySwitchMediaTypeDuration  currentRtcMediaType->");
        sb.append(this.l);
        sb.append(" targetMediaType->");
        sb.append(xrMediaType);
        sb.append(' ');
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrDurationCalculate-tag", StringBuilderCache.release(sb), 1);
        XrMediaType xrMediaType2 = this.l;
        if (xrMediaType == xrMediaType2) {
            return;
        }
        this.l = xrMediaType;
        LIZIZ(xrMediaType2, SystemClock.elapsedRealtime());
    }

    public final Map<String, Object> LJI() {
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        String strRelease;
        String strRelease2;
        Integer numValueOf;
        IExternalContactService contactService;
        Set<Long> set = this.s;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<Long> it = set.iterator();
        while (true) {
            IMUser user = null;
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            long jLongValue = it.next().longValue();
            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null) {
                user = contactService.getUser(String.valueOf(jLongValue), "", "XrRtcEventHelper", true);
            }
            arrayList.add(user);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IMUser iMUser = (IMUser) it2.next();
            if (iMUser != null && (numValueOf = Integer.valueOf(iMUser.getFollowStatus())) != null) {
                arrayList2.add(numValueOf);
            }
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator it3 = arrayList2.iterator();
        int i2 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) next).intValue();
            if (i2 == arrayList2.size() - 1) {
                strRelease2 = String.valueOf(iIntValue);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iIntValue);
                sb2.append(',');
                strRelease2 = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease2);
            i2 = i3;
        }
        sb.append("]");
        StringBuilder sb3 = new StringBuilder("[");
        for (Long l : this.s) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            long jLongValue2 = l.longValue();
            if (i == this.s.size() - 1) {
                strRelease = String.valueOf(jLongValue2);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(jLongValue2);
                sb4.append(',');
                strRelease = StringBuilderCache.release(sb4);
            }
            sb3.append(strRelease);
            i = i4;
        }
        sb3.append("]");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j = this.d;
        String str = ProfileManager.VERSION;
        if (j <= 500) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_audio_call", obj);
        if (this.e <= 500) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_video_call", obj2);
        if (this.f <= 500) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_co_play_watch", obj3);
        if (this.g <= 500) {
            str = "0";
        }
        linkedHashMap.put("is_co_play_game", str);
        linkedHashMap.put("start_media_type", this.a.LJIJJ().getValue());
        linkedHashMap.put("valid_duration", Long.valueOf(this.b));
        linkedHashMap.put("valid_floating_duration", Long.valueOf(this.h));
        linkedHashMap.put("max_online_cnt", Integer.valueOf(this.f3760t + 1));
        linkedHashMap.put("audio_duration", Long.valueOf(this.d));
        linkedHashMap.put("video_duration", Long.valueOf(this.e));
        linkedHashMap.put("co_play_watch_duration", Long.valueOf(this.f));
        linkedHashMap.put("co_play_game_duration", Long.valueOf(this.g));
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("to_user_id", string);
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        linkedHashMap.put("relation_tag", string2);
        long j2 = this.c;
        if (j2 > 0) {
            linkedHashMap.put("waiting_time", Long.valueOf(j2));
        }
        long j3 = this.x;
        if (j3 > 0) {
            linkedHashMap.put("bluetooth_duration", Long.valueOf(j3));
        }
        long j4 = this.A;
        if (j4 > 0) {
            linkedHashMap.put("wired_headphone_duration", Long.valueOf(j4));
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZL(RemoteStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJLIL(LocalStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
    }

    public C1817870xIU(XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(xrRoomInfo, "xrRoomInfo");
        this.a = xrRoomInfo;
        this.l = XrMediaType.INVALID;
        this.f3759m = WindowType.INVALID;
        this.s = new LinkedHashSet();
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIL(String str, C1822660xQD c1822660xQD) {
        C1818280xJ9.LIZIZ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLL(String str, C1822660xQD c1822660xQD) {
        C1818280xJ9.LJ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLJ(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLII(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i) {
        Intrinsics.checkNotNullParameter(speakers, "speakers");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLJJLI(String str, boolean z) {
        this.k = z;
        LJIIIZ();
    }

    public final void LIZ(long j, boolean z) {
        if (SettingsXrBluetoothUsageReport.LIZ() && !XrAudioOutputSwitch.LIZ()) {
            long j2 = j - this.w;
            if (z) {
                this.x += j2;
            }
            this.w = j;
        }
    }

    public final void LIZLLL(long j, boolean z) {
        if (SettingsXrBluetoothUsageReport.LIZ() && !XrAudioOutputSwitch.LIZ()) {
            long j2 = j - this.z;
            if (z) {
                this.A += j2;
            }
            this.z = j;
        }
    }

    public final void LIZJ(WindowType windowType, long j) {
        long j2 = this.j;
        long j3 = 0;
        if (j2 > 0) {
            j3 = j - j2;
        }
        int i = C1817970xIe.LIZJ[windowType.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                this.h += j3;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.j = j;
    }

    public final void LIZIZ(XrMediaType xrMediaType, long j) {
        long j2 = this.n;
        long j3 = 0;
        if (j2 > 0) {
            j3 = j - j2;
        }
        int i = C1817970xIe.LIZ[xrMediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        this.d += j3;
                    }
                } else {
                    this.e += j3;
                }
            } else {
                this.f += j3;
            }
        } else {
            this.g += j3;
        }
        this.n = j;
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLL(String str, C1822660xQD c1822660xQD, String str2) {
        C1818280xJ9.LIZLLL(str, c1822660xQD);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    @Override // X.InterfaceC1813980xCD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.android.xr.statemachine.RoomState r10, com.bytedance.android.xr.statemachine.RoomState r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817870xIU.LJ(com.bytedance.android.xr.statemachine.RoomState, com.bytedance.android.xr.statemachine.RoomState, java.lang.Object):void");
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLI(String str, C1822660xQD c1822660xQD, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        C1818280xJ9.LIZJ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIZ(int i, int i2, String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILL(int i, int i2, long j, String str, Object... objArr) {
        C1818280xJ9.LIZ(str, objArr);
    }
}
