package com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi;

import O.O;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0CIM;
import X.C0PAW;
import X.C0PB8;
import X.C0PB9;
import X.C0PR5;
import X.C1637570sbg;
import X.C270760AcZ;
import X.C313670CBe;
import X.C945080aal;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import X.InterfaceC649020PQz;
import Y.AConsumerS102S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RTChorusMidiRtsManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class RTChorusMidiRtsManager implements InterfaceC649020PQz {
    public final C0C8C LIZ;
    public Disposable LIZIZ;
    public final List<C0PB8> LIZJ;
    public C0PB9 LIZLLL;
    public final C0PAW LJ;

    @Override // X.InterfaceC649020PQz
    public final void LIZIZ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null) {
            if (!disposable2.isDisposed()) {
                disposable2.dispose();
            }
            this.LIZIZ = null;
        }
        Observable<Long> observableTimer = Observable.timer(((Number) KtvSettingHelper.LJIILJJIL.getValue()).intValue(), TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZIZ = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 706), 305));
    }

    @Override // X.InterfaceC649020PQz
    public final void LIZJ() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        if (((ArrayList) this.LIZJ).isEmpty()) {
            return;
        }
        C0PB9 c0pb9 = this.LIZLLL;
        if (c0pb9 != null) {
            c0pb9.LIZ(this.LIZJ, null, null);
        }
        if (C270760AcZ.LJIIIIZZ()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (C0PB8 c0pb8 : this.LIZJ) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("userId", c0pb8.LIZIZ());
                jSONObject2.put("midi", Float.valueOf(c0pb8.LIZ()));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("midiUsers", jSONArray);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMidiData: ");
            sb.append(jSONObject);
            ALogger.d("RTChorusMidiRtsManager", StringBuilderCache.release(sb));
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (liveStream = interfaceC1591810rPsLJ.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.addSeiField("ktv_chorus_midi", jSONObject, 1, false, false);
            }
        }
        ((ArrayList) this.LIZJ).clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PAW] */
    public RTChorusMidiRtsManager(C0PR5 multiLinkRoomScopeProvider) {
        Intrinsics.checkNotNullParameter(multiLinkRoomScopeProvider, "multiLinkRoomScopeProvider");
        this.LIZ = multiLinkRoomScopeProvider;
        this.LIZJ = new ArrayList();
        this.LJ = new C0CIM() { // from class: X.0PAW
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

            @Override // X.C0CIM, X.C0CL2
            public void LLLI(String from, String message) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(message, "message");
                RTChorusMidiRtsManager rTChorusMidiRtsManager = this.a;
                if (message.length() != 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(message).optJSONObject("ktv_chorus_midi");
                        if (jSONObjectOptJSONObject != null) {
                            ALogger.d("RTChorusMidiRtsManager", O.C("handleMidiMessage: ", message));
                            rTChorusMidiRtsManager.LIZLLL((float) jSONObjectOptJSONObject.optDouble("midi", 0.0d), jSONObjectOptJSONObject.optString("userId", ""));
                            if (((Boolean) KtvSettingHelper.LLIFFJFJJ.getValue()).booleanValue()) {
                                rTChorusMidiRtsManager.LIZIZ();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.mid1.rtc4", "hmid2me", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
    }

    public final void LIZLLL(float f, String str) {
        boolean z = false;
        if (str != null && str.length() != 0) {
            for (C0PB8 c0pb8 : this.LIZJ) {
                if (Intrinsics.areEqual(c0pb8.LIZIZ(), str)) {
                    c0pb8.LIZJ(f);
                    z = true;
                }
            }
            if (!z) {
                ((ArrayList) this.LIZJ).add(new C0PB8(str, f));
            }
        }
    }

    @Override // X.InterfaceC649020PQz
    public final void LIZ(float f, String userId) throws JSONException {
        C0CBI c0cbiLJLJLJ;
        Client client;
        Intrinsics.checkNotNullParameter(userId, "userId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", userId);
            jSONObject.put("midi", Float.valueOf(f));
            LIZLLL(f, userId);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ktv_chorus_midi", jSONObject);
            ALogger.d("RTChorusMidiRtsManager", "sendMidiMessage: " + jSONObject2);
            C0C8G c0c8g = (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
            if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                client.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.mid1.rtc4", "senmid2me", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
