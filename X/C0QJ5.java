package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QJ5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QJ5 extends AbstractC1451100nkv implements InterfaceC631080OiN, InterfaceC630890Oi4 {
    public final Context b;
    public final Room c;
    public final TransmitHandler d;
    public InterfaceC639450Ovs e;
    public InterfaceC631080OiN f;
    public InterfaceC1447900nfl g;

    @Override // X.InterfaceC630890Oi4
    public final void LIZ(LiveCore liveCore) {
    }

    @Override // X.InterfaceC630890Oi4
    public final void LIZIZ(LiveCore.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // X.AbstractC1451100nkv
    public final void LIZLLL(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onNetworkStatus(int i) {
        LiveStreamCallback$CC.$default$onNetworkStatus(this, i);
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
    }

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void reportBroadcastSilent(boolean z) {
        LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
    }

    @Override // X.AbstractC1451100nkv
    public final InterfaceC639450Ovs LIZJ() {
        return this.e;
    }

    @Override // X.AbstractC1451100nkv
    public final void LJ() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.release();
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkLow() throws JSONException {
        String idStr;
        Room room = this.c;
        JSONObject jSONObject = new JSONObject();
        if (room != null && (idStr = room.getIdStr()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            C936910aNa.LJIIIIZZ("ttlive_anchor_mirror_track", 307, jSONObject);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnect() throws JSONException {
        String idStr;
        this.d.post(new Runnable() { // from class: X.0QJ7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1478810oTc.LIZ(this.a.b, R.string.__res_0x7f11a6b8);
            }
        });
        Room room = this.c;
        JSONObject jSONObject = new JSONObject();
        if (room != null && (idStr = room.getIdStr()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            C936910aNa.LJIIIIZZ("ttlive_anchor_mirror_track", 303, jSONObject);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnected() throws JSONException {
        String idStr;
        this.d.post(new Runnable() { // from class: X.0QJ8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1478810oTc.LIZ(this.a.b, R.string.__res_0x7f11a6ba);
            }
        });
        Room room = this.c;
        JSONObject jSONObject = new JSONObject();
        if (room != null && (idStr = room.getIdStr()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            C936910aNa.LJIIIIZZ("ttlive_anchor_mirror_track", 304, jSONObject);
        }
    }

    @Override // X.AbstractC1451100nkv
    public final void LJIIJ() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
                Object[] objArr = {Boolean.FALSE, "screen live start audio"};
                if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                    extraInfo.setHashTokenValue(1055348519);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJZL(false, "screen live start audio");
        }
    }

    @Override // X.AbstractC1451100nkv
    public final void LJIIL() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.e;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
                Object[] objArr = {Boolean.TRUE, "screen live stop audio"};
                if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                    extraInfo.setHashTokenValue(-36350073);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJZL(true, "screen live stop audio");
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamStart() throws JSONException {
        String idStr;
        Room room = this.c;
        JSONObject jSONObject = new JSONObject();
        if (room != null && (idStr = room.getIdStr()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            long j = C301430Bkw.LJIIIIZZ;
            C301430Bkw.LJIIIIZZ = 1 + j;
            if (j == 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                C301430Bkw.LJII = jUptimeMillis;
                C936910aNa.LJIIJ("ttlive_anchor_mirror_track", 301, jUptimeMillis - C301430Bkw.LJI, jSONObject);
            } else {
                C936910aNa.LJIIJ("ttlive_anchor_mirror_track", 3010, SystemClock.uptimeMillis() - C301430Bkw.LJI, jSONObject);
            }
        }
        RxBus.LIZJ().LIZ(new C301380Bkr(1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL() throws org.json.JSONException {
        /*
            r11 = this;
            X.0Ovs r7 = r11.e
            r2 = 0
            if (r7 == 0) goto L90
            r1 = 1307098297(0x4de8bcb9, float:4.8808528E8)
            java.lang.String r0 = "()V"
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto L95
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto L95
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r2, r0)
            r10.setHashTokenValue(r1)
            r10.psm = r2
            r4 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stop"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r3 = r3.isIntercept()
            if (r3 == 0) goto L95
        L3d:
            X.0Ovs r7 = r11.e
            if (r7 == 0) goto L74
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            if (r3 != 0) goto L91
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r3 != 0) goto L91
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            r10.<init>(r2, r0)
            r10.setHashTokenValue(r1)
            r10.psm = r2
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stopVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L91
        L74:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.c
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            if (r0 == 0) goto L8f
            java.lang.String r1 = r0.getIdStr()
            if (r1 == 0) goto L8f
            java.lang.String r0 = "room_id"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r2, r0, r1)
            java.lang.String r1 = "ttlive_anchor_mirror_track"
            r0 = 103(0x67, float:1.44E-43)
            X.C936910aNa.LJIIIIZZ(r1, r0, r2)
        L8f:
            r2 = 1
        L90:
            return r2
        L91:
            r7.stopVideoCapture()
            goto L74
        L95:
            r7.stop()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QJ5.LJIILIIL():boolean");
    }

    @Override // X.InterfaceC631080OiN
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
        InterfaceC631080OiN interfaceC631080OiN = this.f;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onAudioCaptureChanged(arrayList);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onFpsInfo(float f) {
        InterfaceC631080OiN interfaceC631080OiN = this.f;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onFpsInfo(f);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
        InterfaceC631080OiN interfaceC631080OiN = this.f;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onVideoCaptureChanged(arrayList);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onInfo(float f) throws JSONException {
        String idStr;
        InterfaceC631080OiN interfaceC631080OiN = this.f;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onInfo(f);
        }
        Room room = this.c;
        float f2 = C301430Bkw.LIZ;
        if (f2 > 0.0f && f > 0.0f) {
            return;
        }
        if (f2 == 0.0f && f == 0.0f) {
            return;
        }
        C301430Bkw.LIZ = f;
        JSONObject jSONObject = new JSONObject();
        if (room == null || (idStr = room.getIdStr()) == null) {
            return;
        }
        BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
        BaseMonitor.LJIIJJI(jSONObject, "real_kbps", C301430Bkw.LIZ);
        C936910aNa.LJIIIIZZ("ttlive_anchor_mirror_track", 302, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    @Override // X.AbstractC1451100nkv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(boolean r12) throws org.json.JSONException {
        /*
            r11 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.c
            r2 = 0
            if (r0 == 0) goto L8f
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r0.getStreamUrl()
            if (r0 == 0) goto L8f
            java.lang.String r1 = r0.getRtmpPushUrl()
            if (r1 == 0) goto L8f
            X.0Ovs r7 = r11.e
            if (r7 == 0) goto L8f
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L9a
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L9a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r2, r0)
            r0 = 791255971(0x2f299ba3, float:1.5425754E-10)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 9200009(0x8c6189, float:1.2891958E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "startVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L9a
        L4d:
            X.0Ovs r0 = r11.e
            if (r0 == 0) goto L54
            r0.start(r1)
        L54:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r11.c
            X.C301430Bkw.LJIIIZ = r2
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            if (r0 == 0) goto L8e
            java.lang.String r2 = r0.getIdStr()
            if (r2 == 0) goto L8e
            java.lang.String r0 = "room_id"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r5, r0, r2)
            java.lang.String r0 = "push_url"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r5, r0, r1)
            long r0 = android.os.SystemClock.uptimeMillis()
            X.C301430Bkw.LJI = r0
            long r1 = X.C301430Bkw.LIZJ
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r2 = "retry"
            if (r0 != 0) goto L90
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILIIL(r5, r2, r3)
            long r2 = X.C301430Bkw.LJI
            long r0 = X.C301430Bkw.LIZIZ
        L86:
            long r2 = r2 - r0
            java.lang.String r1 = "ttlive_anchor_mirror_track"
            r0 = 102(0x66, float:1.43E-43)
            X.C936910aNa.LJIIJ(r1, r0, r2, r5)
        L8e:
            r2 = 1
        L8f:
            return r2
        L90:
            r0 = 1
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILIIL(r5, r2, r0)
            long r2 = X.C301430Bkw.LJI
            long r0 = X.C301430Bkw.LIZJ
            goto L86
        L9a:
            r7.startVideoCapture()
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QJ5.LJIIJJI(boolean):boolean");
    }

    public C0QJ5(Context mContext, Room room) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.b = mContext;
        this.c = room;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MirrorServiceStrategy_<init>_mUiHandler");
        this.d = transmitHandler;
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        c1454900nr3.getClass();
        this.g = c1454900nr3.LIZ.LIZIZ.get();
    }

    @Override // X.AbstractC1451100nkv
    public final void LJFF(Intent data, boolean z) {
        Room room;
        int iMin;
        int iMax;
        C1449060nhd c1449060nhdLJIIIIZZ;
        C657550Pjy c657550PjyLJIIJ;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.e == null && (room = this.c) != null) {
            StreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
            Intrinsics.checkNotNullExpressionValue(streamUrlExtraSafely, "getStreamUrlExtraSafely(...)");
            int width = streamUrlExtraSafely.getWidth();
            int height = streamUrlExtraSafely.getHeight();
            if (z) {
                iMin = Math.max(width, height);
                iMax = Math.min(width, height);
            } else {
                iMin = Math.min(width, height);
                iMax = Math.max(width, height);
            }
            int minBitrate = streamUrlExtraSafely.getMinBitrate();
            int defaultBitrate = streamUrlExtraSafely.getDefaultBitrate();
            int maxBitrate = streamUrlExtraSafely.getMaxBitrate();
            int fps = streamUrlExtraSafely.getFPS();
            float gopSec = streamUrlExtraSafely.getGopSec();
            C630620Ohd c630620Ohd = new C630620Ohd(this.b);
            c630620Ohd.LJIILIIL = 2;
            c630620Ohd.LJJIJL = iMin;
            c630620Ohd.LJJIJLIJ = iMax;
            c630620Ohd.LJIIIIZZ = iMin;
            c630620Ohd.LJIIIZ = iMax;
            c630620Ohd.LJ = minBitrate;
            c630620Ohd.LIZLLL = defaultBitrate;
            c630620Ohd.LJFF = maxBitrate;
            c630620Ohd.LJIIL = 2;
            c630620Ohd.LJI = fps;
            c630620Ohd.LJIIJJI = true;
            c630620Ohd.LJJI = false;
            c630620Ohd.LJJ = gopSec;
            c630620Ohd.LIZJ = 3;
            c630620Ohd.LJIL = C1621630sBy.LJJIII(R.string.__res_0x7f11b063);
            InterfaceC1447900nfl interfaceC1447900nfl = this.g;
            C657570Pk0 c657570Pk0LIZ = null;
            if (interfaceC1447900nfl != null) {
                c1449060nhdLJIIIIZZ = interfaceC1447900nfl.LJIIIIZZ();
            } else {
                c1449060nhdLJIIIIZZ = null;
            }
            c630620Ohd.LJJIIZ = c1449060nhdLJIIIIZZ;
            InterfaceC1447900nfl interfaceC1447900nfl2 = this.g;
            if (interfaceC1447900nfl2 != null) {
                c657550PjyLJIIJ = interfaceC1447900nfl2.LJIIJ();
            } else {
                c657550PjyLJIIJ = null;
            }
            c630620Ohd.LJIJJ = c657550PjyLJIIJ;
            InterfaceC1447900nfl interfaceC1447900nfl3 = this.g;
            if (interfaceC1447900nfl3 != null) {
                c657570Pk0LIZ = interfaceC1447900nfl3.LIZ();
            }
            c630620Ohd.LJJIIZI = c657570Pk0LIZ;
            c630620Ohd.LJJIL = 3;
            c630620Ohd.LJIIZILJ = data;
            c630620Ohd.LJIJ = 3;
            if (streamUrlExtraSafely.isEnableAudio()) {
                i = 5;
            } else {
                i = 6;
            }
            c630620Ohd.LJIJI = i;
            c630620Ohd.LJJJ = this;
            C630610Ohc c630610OhcLIZ = c630620Ohd.LIZ();
            IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class);
            Intrinsics.checkNotNull(c630610OhcLIZ);
            InterfaceC639450Ovs interfaceC639450OvsCreateLiveStreamWithConfig = iPushStreamService.createLiveStreamWithConfig(c630610OhcLIZ);
            this.e = interfaceC639450OvsCreateLiveStreamWithConfig;
            if (interfaceC639450OvsCreateLiveStreamWithConfig != null) {
                interfaceC639450OvsCreateLiveStreamWithConfig.H(this);
            }
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamEnd(int i, C0QJA c0qja) throws JSONException {
        int i2;
        String idStr;
        int i3;
        String message;
        if (i != 1) {
            if (i == 3) {
                this.d.post(new Runnable() { // from class: X.0QJ9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1478810oTc.LIZ(this.a.b, R.string.__res_0x7f11a6b9);
                    }
                });
            }
            i2 = 1;
        } else {
            i2 = 6;
        }
        if (i > 0) {
            this.d.post(new Runnable() { // from class: X.0QJ6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context = this.a.b;
                    C1478810oTc.LIZIZ(context, context.getString(R.string.__res_0x7f11a6b7));
                }
            });
            RxBus.LIZJ().LIZ(new C301380Bkr(2, null));
            C0QJC c0qjc = this.a;
            if (c0qjc != null) {
                ((C0QJB) c0qjc).LIZ.lambda$onCreate$0(i2);
            }
        }
        Room room = this.c;
        C301430Bkw.LIZ = -1.0f;
        JSONObject jSONObject = new JSONObject();
        if (room != null && (idStr = room.getIdStr()) != null) {
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            long jUptimeMillis = SystemClock.uptimeMillis() - C301430Bkw.LJII;
            if (i > 0) {
                BaseMonitor.LJIILJJIL(jSONObject, "error_code", String.valueOf(i));
                if (c0qja != null) {
                    BaseMonitor.LJIILJJIL(jSONObject, "error_code", String.valueOf(c0qja.LIZ));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("category:");
                    sb.append(c0qja.LIZ);
                    sb.append(" error:");
                    sb.append(c0qja.LIZIZ);
                    sb.append(" msg:");
                    Exception exc = c0qja.LIZJ;
                    if (exc != null) {
                        message = exc.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    BaseMonitor.LJIILJJIL(jSONObject, "error_msg", StringBuilderCache.release(sb));
                }
                C936910aNa.LJIIIIZZ("ttlive_anchor_mirror_error", 1, jSONObject);
                C936910aNa.LJIIJ("ttlive_anchor_mirror_track", 306, jUptimeMillis, jSONObject);
                i3 = 1;
            } else {
                C936910aNa.LJIIJ("ttlive_anchor_mirror_track", 305, jUptimeMillis, jSONObject);
                i3 = 0;
            }
            if (!C301430Bkw.LJIIIZ) {
                C301430Bkw.LJIIIZ = true;
                C936910aNa.LJIIJ("ttlive_anchor_mirror_all", i3, jUptimeMillis, jSONObject);
            }
        }
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
    }
}
