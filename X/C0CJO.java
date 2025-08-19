package X;

import Y.AConsumerS94S0100000_6;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.type.AudioAEDType;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CJO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJO implements C0CLA {
    public final /* synthetic */ C316200CKx a;

    @Override // X.C0CA4
    public final /* synthetic */ void A2() {
    }

    @Override // X.C0CLA
    public final void A3(ILinkerMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CLA
    public final /* synthetic */ void B() {
    }

    @Override // X.InterfaceC316060CKj
    public final void C2(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC313320C9v
    public final void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C0CLA
    public final void K9(ILinkMicMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC316050CKi
    public final void LLFII(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C0CLA
    public final void LLIIII(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC299950BiY
    public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
        C299920BiV.LIZ(operateType, baseCheckException);
    }

    @Override // X.InterfaceC299950BiY
    public final void LLLLLLLLL(long j, OperateType operationType) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
    }

    @Override // X.C0CLA
    public final void LLLZIL(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CLA
    public final void LLZLL(C0CLR error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC316050CKi
    public final void LLZZ(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.C0CLA
    public final void W2(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CA3
    public final /* synthetic */ void W4() {
    }

    @Override // X.InterfaceC313320C9v
    public final InterfaceC316240CLb Xa(String liveCoreSetting) {
        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
        return null;
    }

    @Override // X.InterfaceC316070CKk
    public final void Z1(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316070CKk
    public final void Z6(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316080CKl
    public final void ab(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC313320C9v
    public final void cb(long j, InterfaceC316240CLb client) {
        Intrinsics.checkNotNullParameter(client, "client");
    }

    @Override // X.InterfaceC316060CKj
    public final void e5(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316040CKh
    public final void ja(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
        C0C93.LIZ(interfaceC316240CLb, str);
    }

    @Override // X.InterfaceC316040CKh
    public final void n7(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void o0() {
    }

    @Override // X.InterfaceC316080CKl
    public final void oe(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316290CLg
    public final void p3(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void q0() {
    }

    @Override // X.C0CLA
    public final /* synthetic */ void q9() {
    }

    @Override // X.C0CLA
    public final void u(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CLA
    public final void LJJJJ() {
        Iterator<C0CLD> it = this.a.j.iterator();
        while (it.hasNext()) {
            it.next().LJIILIIL(2);
        }
    }

    @Override // X.C0CLA
    public final void LLLLLLLZIL() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe2;
        this.a.LJJZ("link success");
        C316200CKx c316200CKx = this.a;
        c316200CKx.getClass();
        if (C316200CKx.LJJIJLIJ()) {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
            if (interfaceC1702406epLJJ != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c316200CKx, 349), 170))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, c316200CKx.l);
            }
        } else if (C316200CKx.LJJJLL() && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(c316200CKx, 350), 170))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, c316200CKx.l);
        }
        C316200CKx c316200CKx2 = this.a;
        c316200CKx2.getClass();
        Disposable disposableObserveMultiChorusSwitchState = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).observeMultiChorusSwitchState(new AConsumerS94S0100000_6(c316200CKx2, 171));
        if (disposableObserveMultiChorusSwitchState != null) {
            RxUtilKt.LIZIZ(disposableObserveMultiChorusSwitchState, c316200CKx2.l);
        }
        Iterator<C0CLD> it = this.a.j.iterator();
        while (it.hasNext()) {
            it.next().LJIILIIL(1);
        }
    }

    public C0CJO(C316200CKx c316200CKx) {
        this.a = c316200CKx;
    }

    @Override // X.InterfaceC316260CLd
    public final void g1(Client client, String source) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a.LJJZ(source);
    }

    @Override // X.InterfaceC316290CLg
    public final void q1(long j, Client client) throws JSONException {
        Client clientLJFF;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C0CBI c0cbi;
        int iZk1;
        Intrinsics.checkNotNullParameter(client, "client");
        this.a.getClass();
        boolean z = false;
        if (C316200CKx.LJJIJLIJ()) {
            C641020OyP config = client.getConfig();
            if (config != null) {
                C0C9Z c0c9zLIZ = C0C92.LIZ();
                if (c0c9zLIZ != null) {
                    iZk1 = c0c9zLIZ.Zk1();
                } else {
                    iZk1 = 0;
                }
                config.LJIILJJIL = C314730CFg.LIZ(iZk1);
            }
            C314720CFf c314720CFf = this.a.g;
            if (!c314720CFf.LJFF && (c0cbi = c314720CFf.LIZ) != null) {
                c0cbi.LJJL(true);
            }
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            this.a.LJJII(c312290C5wLJJIII.LIZ, "startRtcEngine");
        }
        C316200CKx c316200CKx = this.a;
        c316200CKx.getClass();
        long jLJFF = ((C0CJP) C0Q6Y.LJIILIIL.getValue(null, C0Q6Y.LIZ[12])).LJFF();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("enable_sei_backup", true);
        if (jLJFF < 1000) {
            jLJFF = 1000;
        }
        jSONObject2.put("sei_callback_interval_ms", jLJFF);
        jSONObject.put("rtc.mix_sei_backup_config", jSONObject2);
        boolean z2 = C0C6V.LIZ;
        IRoom room = c316200CKx.b;
        boolean z3 = c316200CKx.c;
        Intrinsics.checkNotNullParameter(room, "room");
        boolean zLIZ = C0C6V.LIZ(room, z3);
        boolean zLJI = C0CJQ.LIZ.getValue().LJI();
        if (zLIZ && zLJI) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableServerMixStreamBackupSei, isAnchor = ");
        sb.append(c316200CKx.c);
        sb.append(", supported = ");
        sb.append(z);
        sb.append(", mClient = ");
        sb.append(c316200CKx.LJFF());
        sb.append(", parameters: ");
        sb.append(jSONObject);
        sb.append("， stack = ");
        sb.append(Log.getStackTraceString(new Exception()));
        ALogger.e("RtcManager", StringBuilderCache.release(sb));
        if (c316200CKx.c && z && (clientLJFF = c316200CKx.LJFF()) != null) {
            clientLJFF.LLLILZ(jSONObject);
        }
    }

    @Override // X.InterfaceC316350CLm
    public final void ha(final int i, int i2, int i3) {
        final C316200CKx c316200CKx = this.a;
        c316200CKx.h.post(new Runnable() { // from class: X.0CKa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int i4 = i;
                if (i4 != 30) {
                    switch (i4) {
                        case 4:
                            Iterator<C0CLD> it = c316200CKx.j.iterator();
                            while (it.hasNext()) {
                                it.next().LIZ(1);
                            }
                            break;
                        case 5:
                            InteractLinkFullLinkMonitor.LJJIIZ();
                            Iterator<C0CLD> it2 = c316200CKx.j.iterator();
                            while (it2.hasNext()) {
                                it2.next().LIZ(2);
                            }
                            break;
                        case 6:
                            Iterator<C0CLD> it3 = c316200CKx.j.iterator();
                            while (it3.hasNext()) {
                                it3.next().LIZ(4);
                            }
                            break;
                        case 7:
                            Iterator<C0CLD> it4 = c316200CKx.j.iterator();
                            while (it4.hasNext()) {
                                it4.next().LJIIJJI(1);
                            }
                            break;
                        case 8:
                            InteractLinkFullLinkMonitor.LJJII();
                            Iterator<C0CLD> it5 = c316200CKx.j.iterator();
                            while (it5.hasNext()) {
                                it5.next().LJIIJJI(2);
                            }
                            break;
                        case 9:
                            Iterator<C0CLD> it6 = c316200CKx.j.iterator();
                            while (it6.hasNext()) {
                                it6.next().LJIIJJI(3);
                            }
                            break;
                    }
                    return;
                }
                InteractLinkFullLinkMonitor.LJJIII();
                Iterator<C0CLD> it7 = c316200CKx.j.iterator();
                while (it7.hasNext()) {
                    it7.next().LIZ(3);
                }
            }
        });
    }

    @Override // X.InterfaceC316350CLm
    public final void T8(final int i, final int i2, final Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        final C316200CKx c316200CKx = this.a;
        c316200CKx.h.post(new Runnable() { // from class: X.0CKW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                String message = null;
                if (i3 != 2) {
                    if (i3 == 3) {
                        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                        int i4 = i2;
                        Exception exc = exception;
                        if (exc != null) {
                            message = exc.getMessage();
                        }
                        InteractLinkFullLinkMonitor.LJJJJL(i4, message);
                        Iterator<C0CLD> it = c316200CKx.j.iterator();
                        while (it.hasNext()) {
                            it.next().LJIIJJI(4);
                        }
                        return;
                    }
                    return;
                }
                int i5 = i2;
                Exception exc2 = exception;
                if (exc2 != null) {
                    message = exc2.getMessage();
                }
                InteractLinkFullLinkMonitor.LJJJLZIJ(i5, message);
                Iterator<C0CLD> it2 = c316200CKx.j.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(5);
                }
            }
        });
    }

    @Override // X.InterfaceC316280CLf
    public final void ue(Client client, final int i, final long j, final Exception exc) {
        final C316200CKx c316200CKx = this.a;
        c316200CKx.h.post(new Runnable() { // from class: X.0CJN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String message;
                String message2;
                int i2 = i;
                String message3 = null;
                if (i2 != -3) {
                    if (i2 != -2) {
                        if (i2 == -1) {
                            long j2 = j;
                            Exception exc2 = exc;
                            if (exc2 != null) {
                                message2 = exc2.getMessage();
                            } else {
                                message2 = null;
                            }
                            C0CB7.LJL(j2, c316200CKx.d, message2);
                            long j3 = j;
                            Exception exc3 = exc;
                            if (exc3 != null) {
                                message3 = exc3.getMessage();
                            }
                            C0CKR.LJJJI(j3, c316200CKx.d, message3);
                            CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet = c316200CKx.i;
                            long j4 = j;
                            Exception exc4 = exc;
                            Iterator<C0CL2> it = copyOnWriteArraySet.iterator();
                            while (it.hasNext()) {
                                C0CL2 next = it.next();
                                if (next != null) {
                                    next.LJII(j4, exc4);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    long j5 = j;
                    Exception exc5 = exc;
                    if (exc5 != null) {
                        message3 = exc5.getMessage();
                    }
                    C0CB7.LJJLIIIJL(j5, c316200CKx.d, message3);
                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet2 = c316200CKx.i;
                    long j6 = j;
                    Exception exc6 = exc;
                    Iterator<C0CL2> it2 = copyOnWriteArraySet2.iterator();
                    while (it2.hasNext()) {
                        C0CL2 next2 = it2.next();
                        if (next2 != null) {
                            next2.LLILIL(j6, exc6);
                        }
                    }
                    return;
                }
                long j7 = j;
                Exception exc7 = exc;
                if (exc7 != null) {
                    message = exc7.getMessage();
                } else {
                    message = null;
                }
                C0CB7.LJJLIIIJLLLLLLLZ(j7, c316200CKx.d, message);
                long j8 = j;
                Exception exc8 = exc;
                if (exc8 != null) {
                    message3 = exc8.getMessage();
                }
                C0CKR.LJJIL(j8, message3);
                CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet3 = c316200CKx.i;
                long j9 = j;
                Exception exc9 = exc;
                Iterator<C0CL2> it3 = copyOnWriteArraySet3.iterator();
                while (it3.hasNext()) {
                    C0CL2 next3 = it3.next();
                    if (next3 != null) {
                        next3.LJJI(j9, exc9);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC316280CLf
    public final void L2(final Client client, final int i, final long j, final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final C316200CKx c316200CKx = this.a;
        c316200CKx.h.post(new Runnable() { // from class: X.0CL0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AudioAEDType audioAEDType;
                int iIntValue;
                int iIntValue2;
                String str;
                String str2;
                String str3;
                String string;
                String str4;
                String str5;
                String str6;
                String str7;
                int iIntValue3;
                int iIntValue4;
                String str8;
                String roomId;
                RTCRoomEx rTCRoomExLLL;
                String str9;
                String roomId2;
                RTCRoomEx rTCRoomExLLL2;
                String roomId3;
                String interactId;
                RTCRoomEx rTCRoomExLLL3;
                String roomId4;
                RTCRoomEx rTCRoomExLLL4;
                String roomId5;
                String interactId2;
                RTCRoomEx rTCRoomExLLL5;
                String roomId6;
                RTCRoomEx rTCRoomExLLL6;
                int i2 = i;
                if (i2 == 1) {
                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet = c316200CKx.i;
                    long j2 = j;
                    Iterator<C0CL2> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().LJIILLIIL(j2);
                    }
                    return;
                }
                if (i2 == 2) {
                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet2 = c316200CKx.i;
                    long j3 = j;
                    Object[] objArr = params;
                    Iterator<C0CL2> it2 = copyOnWriteArraySet2.iterator();
                    while (it2.hasNext()) {
                        C0CL2 next = it2.next();
                        Intrinsics.checkNotNull(objArr[0], "null cannot be cast to non-null type kotlin.Int");
                        next.onPushStreamQuality(j3, ((Integer) r0).intValue());
                    }
                    return;
                }
                if (i2 == 22) {
                    Object obj = params[0];
                    if (obj instanceof Integer) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        if (((Integer) obj).intValue() > 0) {
                            Object obj2 = params[1];
                            if (obj2 instanceof Integer) {
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                if (((Integer) obj2).intValue() > 0) {
                                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet3 = c316200CKx.i;
                                    Object[] objArr2 = params;
                                    Iterator<C0CL2> it3 = copyOnWriteArraySet3.iterator();
                                    while (it3.hasNext()) {
                                        C0CL2 next2 = it3.next();
                                        Object obj3 = objArr2[0];
                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                                        int iIntValue5 = ((Integer) obj3).intValue();
                                        Object obj4 = objArr2[1];
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                        next2.Ed(iIntValue5, ((Integer) obj4).intValue());
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i2 == 32) {
                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet4 = c316200CKx.i;
                    Object[] objArr3 = params;
                    Iterator<C0CL2> it4 = copyOnWriteArraySet4.iterator();
                    while (it4.hasNext()) {
                        C0CL2 next3 = it4.next();
                        Object obj5 = objArr3[0];
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue6 = ((Integer) obj5).intValue();
                        Object obj6 = objArr3[1];
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = objArr3[2];
                        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
                        next3.Nb(iIntValue6, (String) obj6, ((Integer) obj7).intValue());
                    }
                    return;
                }
                if (i2 == 37) {
                    Iterator<C0CL2> it5 = c316200CKx.i.iterator();
                    while (it5.hasNext()) {
                        it5.next().C7();
                    }
                    return;
                }
                if (i2 == 105) {
                    Iterator<C0CLD> it6 = c316200CKx.j.iterator();
                    while (it6.hasNext()) {
                        it6.next().LJIIIZ(1);
                    }
                    return;
                }
                if (i2 == 202) {
                    InterfaceC316470CLy interfaceC316470CLy = c316200CKx.k;
                    if (interfaceC316470CLy != null) {
                        Object obj8 = params[0];
                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = params[1];
                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.String");
                        interfaceC316470CLy.LIZ((String) obj8, (String) obj9);
                        return;
                    }
                    return;
                }
                if (i2 == 204) {
                    InterfaceC316470CLy interfaceC316470CLy2 = c316200CKx.k;
                    if (interfaceC316470CLy2 != null) {
                        Object obj10 = params[0];
                        Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = params[1];
                        Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.String");
                        interfaceC316470CLy2.LLLI((String) obj10, (String) obj11);
                    }
                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet5 = c316200CKx.i;
                    Object[] objArr4 = params;
                    Iterator<C0CL2> it7 = copyOnWriteArraySet5.iterator();
                    while (it7.hasNext()) {
                        C0CL2 next4 = it7.next();
                        Object obj12 = objArr4[0];
                        Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = objArr4[1];
                        Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                        next4.LLLI((String) obj12, (String) obj13);
                    }
                    return;
                }
                if (i2 == 405) {
                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet6 = c316200CKx.i;
                    Object[] objArr5 = params;
                    Iterator<C0CL2> it8 = copyOnWriteArraySet6.iterator();
                    while (it8.hasNext()) {
                        C0CL2 next5 = it8.next();
                        Object obj14 = objArr5[0];
                        Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue7 = ((Integer) obj14).intValue();
                        Object obj15 = objArr5[1];
                        Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue8 = ((Integer) obj15).intValue();
                        Object obj16 = objArr5[2];
                        Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.String");
                        next5.Yd(iIntValue7, iIntValue8, (String) obj16);
                    }
                    return;
                }
                if (i2 != 25) {
                    if (i2 == 26) {
                        CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet7 = c316200CKx.i;
                        Object[] objArr6 = params;
                        Iterator<C0CL2> it9 = copyOnWriteArraySet7.iterator();
                        while (it9.hasNext()) {
                            C0CL2 next6 = it9.next();
                            Object obj17 = objArr6[0];
                            Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type com.ss.bytertc.engine.type.NetworkQualityStats");
                            Object obj18 = objArr6[1];
                            Intrinsics.checkNotNull(obj18, "null cannot be cast to non-null type kotlin.Array<com.ss.bytertc.engine.type.NetworkQualityStats>");
                            next6.mo7if((NetworkQualityStats) obj17, (NetworkQualityStats[]) obj18);
                        }
                        return;
                    }
                    if (i2 == 29) {
                        Object obj19 = params[0];
                        if ((obj19 instanceof AudioAEDType) && (audioAEDType = (AudioAEDType) obj19) != null) {
                            Iterator<C0CL2> it10 = c316200CKx.i.iterator();
                            while (it10.hasNext()) {
                                C0CL2 next7 = it10.next();
                                if (next7 != null) {
                                    next7.E7(audioAEDType.value());
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if (i2 == 30) {
                        CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet8 = c316200CKx.i;
                        Object[] objArr7 = params;
                        Iterator<C0CL2> it11 = copyOnWriteArraySet8.iterator();
                        while (it11.hasNext()) {
                            C0CL2 next8 = it11.next();
                            Object obj20 = objArr7[0];
                            Intrinsics.checkNotNull(obj20, "null cannot be cast to non-null type com.ss.bytertc.engine.type.NetworkDetectionLinkType");
                            Object obj21 = objArr7[1];
                            Intrinsics.checkNotNull(obj21, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue9 = ((Integer) obj21).intValue();
                            Object obj22 = objArr7[2];
                            Intrinsics.checkNotNull(obj22, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue10 = ((Integer) obj22).intValue();
                            Object obj23 = objArr7[3];
                            Intrinsics.checkNotNull(obj23, "null cannot be cast to non-null type kotlin.Double");
                            double dDoubleValue = ((Double) obj23).doubleValue();
                            Object obj24 = objArr7[4];
                            Intrinsics.checkNotNull(obj24, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue11 = ((Integer) obj24).intValue();
                            Object obj25 = objArr7[5];
                            Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type kotlin.Int");
                            next8.eg((NetworkDetectionLinkType) obj20, iIntValue9, iIntValue10, dDoubleValue, iIntValue11, ((Integer) obj25).intValue());
                        }
                        return;
                    }
                    switch (i2) {
                        case 4:
                            c316200CKx.LJIILL();
                            C316200CKx c316200CKx2 = c316200CKx;
                            C0CB7.LJLI(c316200CKx2.d, c316200CKx2.f1442m);
                            Iterator<C0CL2> it12 = c316200CKx.i.iterator();
                            while (it12.hasNext()) {
                                it12.next().LJFF();
                            }
                            C316200CKx c316200CKx3 = c316200CKx;
                            Iterator<C0CLD> it13 = c316200CKx3.j.iterator();
                            while (it13.hasNext()) {
                                it13.next().LJ(c316200CKx3.d.getInteractId());
                            }
                            c316200CKx.LJJIJIL();
                            break;
                        case 5:
                            Client clientLJFF = c316200CKx.LJFF();
                            if (clientLJFF != null) {
                                clientLJFF.LLJZ(null);
                            }
                            C316200CKx c316200CKx4 = c316200CKx;
                            C0CB7.LJJLIIIJLJLI(c316200CKx4.d, c316200CKx4.p);
                            C316200CKx c316200CKx5 = c316200CKx;
                            c316200CKx5.p = 0L;
                            Iterator<C0CLD> it14 = c316200CKx5.j.iterator();
                            while (it14.hasNext()) {
                                it14.next().LJIIL();
                            }
                            Iterator<C0CL2> it15 = c316200CKx.i.iterator();
                            while (it15.hasNext()) {
                                it15.next().LJJJJ();
                            }
                            break;
                        case 6:
                            CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet9 = c316200CKx.i;
                            Object[] objArr8 = params;
                            Iterator<C0CL2> it16 = copyOnWriteArraySet9.iterator();
                            while (it16.hasNext()) {
                                C0CL2 next9 = it16.next();
                                Object obj26 = objArr8[0];
                                Intrinsics.checkNotNull(obj26, "null cannot be cast to non-null type kotlin.String");
                                next9.LLLILZJ((String) obj26);
                            }
                            break;
                        case 7:
                            Object obj27 = params[0];
                            if (obj27 != null) {
                                C316200CKx c316200CKx6 = c316200CKx;
                                c316200CKx6.o.put(obj27.toString(), Long.valueOf(System.currentTimeMillis()));
                                C0CB7.LJLIL(c316200CKx6.d, obj27.toString());
                                InteractLinkFullLinkMonitor.LJJJ(obj27.toString());
                            }
                            CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet10 = c316200CKx.i;
                            Object[] objArr9 = params;
                            Iterator<C0CL2> it17 = copyOnWriteArraySet10.iterator();
                            while (it17.hasNext()) {
                                C0CL2 next10 = it17.next();
                                Object obj28 = objArr9[0];
                                Intrinsics.checkNotNull(obj28, "null cannot be cast to non-null type kotlin.String");
                                next10.onUserJoined((String) obj28);
                            }
                            Object obj29 = params[0];
                            if ((obj29 instanceof String) && (str4 = (String) obj29) != null) {
                                Iterator<C0CLD> it18 = c316200CKx.j.iterator();
                                while (it18.hasNext()) {
                                    it18.next().LJII(str4);
                                }
                                break;
                            }
                            break;
                        case 8:
                            Object obj30 = params[0];
                            if (obj30 != null) {
                                C316200CKx c316200CKx7 = c316200CKx;
                                C0CB7.LJLILLLLZI(c316200CKx7.d, obj30.toString());
                                String string2 = obj30.toString();
                                Long l = (Long) ((LinkedHashMap) c316200CKx7.o).get(obj30.toString());
                                InteractLinkFullLinkMonitor.LJJJI(System.currentTimeMillis() - (l != null ? l.longValue() : Long.MAX_VALUE), string2);
                            }
                            CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet11 = c316200CKx.i;
                            Object[] objArr10 = params;
                            long j4 = j;
                            Iterator<C0CL2> it19 = copyOnWriteArraySet11.iterator();
                            while (it19.hasNext()) {
                                C0CL2 next11 = it19.next();
                                Object obj31 = objArr10[0];
                                Intrinsics.checkNotNull(obj31, "null cannot be cast to non-null type kotlin.String");
                                next11.LJJIL((String) obj31, j4);
                            }
                            HashSet<String> hashSet = c316200CKx.f1443t;
                            Object obj32 = params[0];
                            Intrinsics.checkNotNull(obj32, "null cannot be cast to non-null type kotlin.String");
                            hashSet.remove(obj32);
                            HashSet<String> hashSet2 = c316200CKx.u;
                            Object obj33 = params[0];
                            Intrinsics.checkNotNull(obj33, "null cannot be cast to non-null type kotlin.String");
                            hashSet2.remove(obj33);
                            Object obj34 = params[0];
                            if ((obj34 instanceof String) && (str3 = (String) obj34) != null) {
                                Iterator<C0CLD> it20 = c316200CKx.j.iterator();
                                while (it20.hasNext()) {
                                    it20.next().LJIIJ(str3);
                                }
                            }
                            c316200CKx.LJIILL();
                            break;
                        case 9:
                            break;
                        case 10:
                            Object obj35 = params[0];
                            if (obj35 != null && (string = obj35.toString()) != null) {
                                C316200CKx c316200CKx8 = c316200CKx;
                                InteractLinkFullLinkMonitor.LJJIJL(string);
                                C0CB7.LJJLIIJ(c316200CKx8.f1442m, c316200CKx8.d, string);
                                C0CKR.LJJIZ(c316200CKx8.f1442m, c316200CKx8.d, string);
                                c316200CKx8.f1442m = 0L;
                                Iterator<C0CL2> it21 = c316200CKx8.i.iterator();
                                while (it21.hasNext()) {
                                    it21.next().onFirstRemoteAudioFrame(string);
                                }
                                break;
                            }
                            break;
                        case 11:
                            Object[] objArr11 = params;
                            Object obj36 = objArr11[0];
                            if (obj36 != null) {
                                C316200CKx c316200CKx9 = c316200CKx;
                                Object obj37 = objArr11[1];
                                if (obj37 instanceof SurfaceView) {
                                    str2 = "SurfaceView";
                                } else if (obj37 instanceof TextureView) {
                                    str2 = "TextureView";
                                } else {
                                    str2 = obj37 instanceof ILayerControl.ILayer ? "layer" : "null";
                                }
                                c316200CKx9.n.put(obj36.toString(), Long.valueOf(System.currentTimeMillis()));
                                InteractLinkFullLinkMonitor.LJJIJLIJ(obj36.toString());
                                C0CB7.LJJLIL(obj36.toString(), c316200CKx9.d, c316200CKx9.f1442m, str2);
                                c316200CKx9.f1442m = 0L;
                            }
                            Object[] objArr12 = params;
                            if (objArr12.length > 4) {
                                Object obj38 = objArr12[3];
                                Intrinsics.checkNotNull(obj38, "null cannot be cast to non-null type kotlin.Int");
                                iIntValue = ((Integer) obj38).intValue();
                                Object obj39 = params[4];
                                Intrinsics.checkNotNull(obj39, "null cannot be cast to non-null type kotlin.Int");
                                iIntValue2 = ((Integer) obj39).intValue();
                            } else {
                                iIntValue = 0;
                                iIntValue2 = 0;
                            }
                            Object[] objArr13 = params;
                            Object obj40 = objArr13[1];
                            if (!(obj40 instanceof SurfaceView)) {
                                if (!(obj40 instanceof TextureView)) {
                                    if (obj40 instanceof ILayerControl.ILayer) {
                                        Iterator<C0CL2> it22 = c316200CKx.i.iterator();
                                        while (it22.hasNext()) {
                                            C0CL2 next12 = it22.next();
                                            if (next12 != null) {
                                                Object obj41 = objArr13[0];
                                                String str10 = obj41 instanceof String ? (String) obj41 : null;
                                                Object obj42 = objArr13[1];
                                                next12.LJZ(str10, obj42 instanceof ILayerControl.ILayer ? (ILayerControl.ILayer) obj42 : null, iIntValue, iIntValue2);
                                            }
                                        }
                                        CopyOnWriteArrayList<C0CLD> copyOnWriteArrayList = c316200CKx.j;
                                        Object[] objArr14 = params;
                                        Iterator<C0CLD> it23 = copyOnWriteArrayList.iterator();
                                        while (it23.hasNext()) {
                                            C0CLD next13 = it23.next();
                                            Object obj43 = objArr14[0];
                                            if ((obj43 instanceof String) && (str = (String) obj43) != null) {
                                                next13.onFirstRemoteVideoFrame(str);
                                            }
                                        }
                                    }
                                } else {
                                    Iterator<C0CL2> it24 = c316200CKx.i.iterator();
                                    while (it24.hasNext()) {
                                        C0CL2 next14 = it24.next();
                                        if (next14 != null) {
                                            Object obj44 = objArr13[0];
                                            String str11 = obj44 instanceof String ? (String) obj44 : null;
                                            Object obj45 = objArr13[1];
                                            next14.LJIJI(str11, obj45 instanceof TextureView ? (TextureView) obj45 : null, iIntValue, iIntValue2);
                                        }
                                    }
                                }
                            } else {
                                Iterator<C0CL2> it25 = c316200CKx.i.iterator();
                                while (it25.hasNext()) {
                                    C0CL2 next15 = it25.next();
                                    Object obj46 = objArr13[0];
                                    String str12 = obj46 instanceof String ? (String) obj46 : null;
                                    Object obj47 = objArr13[1];
                                    next15.LJIJJ(str12, obj47 instanceof SurfaceView ? (SurfaceView) obj47 : null, iIntValue, iIntValue2);
                                }
                                Object[] objArr15 = params;
                                Object obj48 = objArr15[0];
                                String str13 = obj48 instanceof String ? (String) obj48 : null;
                                Object obj49 = objArr15[1];
                                View view = obj49 instanceof SurfaceView ? (View) obj49 : null;
                                C316200CKx c316200CKx10 = c316200CKx;
                                if (str13 != null && view != null) {
                                    Iterator<C0CLD> it26 = c316200CKx10.j.iterator();
                                    while (it26.hasNext()) {
                                        it26.next().LIZIZ(view, str13);
                                    }
                                }
                            }
                            c316200CKx.LJIILL();
                            break;
                        default:
                            switch (i2) {
                                case 14:
                                    Object obj50 = params[0];
                                    if (obj50 != null) {
                                        C316200CKx c316200CKx11 = c316200CKx;
                                        c316200CKx11.f1442m = 0L;
                                        String string3 = obj50.toString();
                                        Long l2 = (Long) ((LinkedHashMap) c316200CKx11.n).get(obj50.toString());
                                        InteractLinkFullLinkMonitor.LJJIL(System.currentTimeMillis() - (l2 != null ? l2.longValue() : Long.MAX_VALUE), string3);
                                    }
                                    Object[] objArr16 = params;
                                    if (objArr16.length > 5) {
                                        Object obj51 = objArr16[4];
                                        Intrinsics.checkNotNull(obj51, "null cannot be cast to non-null type kotlin.Int");
                                        iIntValue3 = ((Integer) obj51).intValue();
                                        Object obj52 = params[5];
                                        Intrinsics.checkNotNull(obj52, "null cannot be cast to non-null type kotlin.Int");
                                        iIntValue4 = ((Integer) obj52).intValue();
                                    } else {
                                        iIntValue3 = 0;
                                        iIntValue4 = 0;
                                    }
                                    Object[] objArr17 = params;
                                    Object obj53 = objArr17[1];
                                    if (!(obj53 instanceof SurfaceView)) {
                                        if (!(obj53 instanceof TextureView)) {
                                            if (obj53 instanceof ILayerControl.ILayer) {
                                                Iterator<C0CL2> it27 = c316200CKx.i.iterator();
                                                while (it27.hasNext()) {
                                                    C0CL2 next16 = it27.next();
                                                    if (next16 != null) {
                                                        Object obj54 = objArr17[0];
                                                        String str14 = obj54 instanceof String ? (String) obj54 : null;
                                                        Object obj55 = objArr17[1];
                                                        next16.LJJJ(str14, obj55 instanceof ILayerControl.ILayer ? (ILayerControl.ILayer) obj55 : null, iIntValue3, iIntValue4);
                                                    }
                                                }
                                                break;
                                            }
                                        } else {
                                            Iterator<C0CL2> it28 = c316200CKx.i.iterator();
                                            while (it28.hasNext()) {
                                                C0CL2 next17 = it28.next();
                                                if (next17 != null) {
                                                    Object obj56 = objArr17[0];
                                                    String str15 = obj56 instanceof String ? (String) obj56 : null;
                                                    Object obj57 = objArr17[1];
                                                    next17.LJJIFFI(str15, obj57 instanceof TextureView ? (TextureView) obj57 : null, iIntValue3, iIntValue4);
                                                }
                                            }
                                            break;
                                        }
                                    } else {
                                        Iterator<C0CL2> it29 = c316200CKx.i.iterator();
                                        while (it29.hasNext()) {
                                            C0CL2 next18 = it29.next();
                                            if (next18 != null) {
                                                Object obj58 = objArr17[0];
                                                String str16 = obj58 instanceof String ? (String) obj58 : null;
                                                Object obj59 = objArr17[1];
                                                next18.LJJIIZ(str16, obj59 instanceof SurfaceView ? (SurfaceView) obj59 : null, iIntValue3, iIntValue4);
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                case 15:
                                    Object[] objArr18 = params;
                                    Object obj60 = objArr18[0];
                                    if ((obj60 instanceof String) && (str7 = (String) obj60) != null) {
                                        C316200CKx c316200CKx12 = c316200CKx;
                                        C0C9E c0c9e = c316200CKx12.d;
                                        Object obj61 = objArr18[1];
                                        C0CB7.LJJZZI(str7, c0c9e, obj61 instanceof Boolean ? (Boolean) obj61 : null);
                                        Iterator<C0CL2> it30 = c316200CKx12.i.iterator();
                                        while (it30.hasNext()) {
                                            C0CL2 next19 = it30.next();
                                            if (next19 != null) {
                                                Object obj62 = objArr18[1];
                                                next19.LJIIIIZZ(str7, obj62 instanceof Boolean ? (Boolean) obj62 : null);
                                            }
                                        }
                                    }
                                    Object[] objArr19 = params;
                                    Object obj63 = objArr19[0];
                                    String str17 = obj63 instanceof String ? (String) obj63 : null;
                                    Object obj64 = objArr19[1];
                                    Boolean bool = obj64 instanceof Boolean ? (Boolean) obj64 : null;
                                    C316200CKx c316200CKx13 = c316200CKx;
                                    if (str17 != null && bool != null) {
                                        boolean zBooleanValue = bool.booleanValue();
                                        Iterator<C0CLD> it31 = c316200CKx13.j.iterator();
                                        while (it31.hasNext()) {
                                            it31.next().LJLLJ(str17, zBooleanValue);
                                        }
                                        break;
                                    }
                                    break;
                                case 16:
                                    Object[] objArr20 = params;
                                    Object obj65 = objArr20[0];
                                    if ((obj65 instanceof String) && (str6 = (String) obj65) != null) {
                                        C316200CKx c316200CKx14 = c316200CKx;
                                        C0C9E c0c9e2 = c316200CKx14.d;
                                        Object obj66 = objArr20[1];
                                        C0CB7.LJJZ(str6, c0c9e2, obj66 instanceof Boolean ? (Boolean) obj66 : null);
                                        Iterator<C0CL2> it32 = c316200CKx14.i.iterator();
                                        while (it32.hasNext()) {
                                            C0CL2 next20 = it32.next();
                                            if (next20 != null) {
                                                Object obj67 = objArr20[1];
                                                next20.LJJ(str6, obj67 instanceof Boolean ? (Boolean) obj67 : null);
                                            }
                                        }
                                    }
                                    Object[] objArr21 = params;
                                    Object obj68 = objArr21[0];
                                    String str18 = obj68 instanceof String ? (String) obj68 : null;
                                    Object obj69 = objArr21[1];
                                    Boolean bool2 = obj69 instanceof Boolean ? (Boolean) obj69 : null;
                                    C316200CKx c316200CKx15 = c316200CKx;
                                    if (str18 != null && bool2 != null) {
                                        boolean zBooleanValue2 = bool2.booleanValue();
                                        Iterator<C0CLD> it33 = c316200CKx15.j.iterator();
                                        while (it33.hasNext()) {
                                            it33.next().LJFF(str18, zBooleanValue2);
                                        }
                                        break;
                                    }
                                    break;
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet12 = c316200CKx.i;
                                    Object[] objArr22 = params;
                                    Iterator<C0CL2> it34 = copyOnWriteArraySet12.iterator();
                                    while (it34.hasNext()) {
                                        C0CL2 next21 = it34.next();
                                        Object obj70 = objArr22[0];
                                        Intrinsics.checkNotNull(obj70, "null cannot be cast to non-null type com.ss.bytertc.engine.data.RemoteStreamKey");
                                        Object obj71 = objArr22[1];
                                        Intrinsics.checkNotNull(obj71, "null cannot be cast to non-null type com.ss.bytertc.engine.data.StreamSycnInfoConfig.SyncInfoStreamType");
                                        Object obj72 = objArr22[2];
                                        Intrinsics.checkNotNull(obj72, "null cannot be cast to non-null type java.nio.ByteBuffer");
                                        next21.U5((RemoteStreamKey) obj70, (StreamSycnInfoConfig.SyncInfoStreamType) obj71, (ByteBuffer) obj72);
                                    }
                                    break;
                                case 18:
                                    CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet13 = c316200CKx.i;
                                    Object[] objArr23 = params;
                                    Iterator<C0CL2> it35 = copyOnWriteArraySet13.iterator();
                                    while (it35.hasNext()) {
                                        C0CL2 next22 = it35.next();
                                        Object obj73 = objArr23[0];
                                        Intrinsics.checkNotNull(obj73, "null cannot be cast to non-null type kotlin.String");
                                        Object obj74 = objArr23[1];
                                        Intrinsics.checkNotNull(obj74, "null cannot be cast to non-null type kotlin.Int");
                                        next22.n6((String) obj73, ((Integer) obj74).intValue());
                                    }
                                    break;
                                case 19:
                                    Object[] objArr24 = params;
                                    Object obj75 = objArr24[0];
                                    if ((obj75 instanceof String) && (str5 = (String) obj75) != null) {
                                        C316200CKx c316200CKx16 = c316200CKx;
                                        Object obj76 = objArr24[1];
                                        Intrinsics.checkNotNull(obj76, "null cannot be cast to non-null type kotlin.Int");
                                        int iIntValue12 = ((Integer) obj76).intValue();
                                        Object obj77 = objArr24[2];
                                        Intrinsics.checkNotNull(obj77, "null cannot be cast to non-null type kotlin.Int");
                                        int iIntValue13 = ((Integer) obj77).intValue();
                                        Iterator<C0CL2> it36 = c316200CKx16.i.iterator();
                                        while (it36.hasNext()) {
                                            C0CL2 next23 = it36.next();
                                            if (next23 != null) {
                                                next23.LJJIZ(str5, iIntValue12, iIntValue13);
                                            }
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    switch (i2) {
                                        case 1001:
                                            C316200CKx c316200CKx17 = c316200CKx;
                                            CopyOnWriteArrayList<C0CLD> copyOnWriteArrayList2 = c316200CKx17.j;
                                            Client client2 = client;
                                            Iterator<C0CLD> it37 = copyOnWriteArrayList2.iterator();
                                            while (it37.hasNext()) {
                                                C0CLD next24 = it37.next();
                                                if (client2 == null || (rTCRoomExLLL6 = client2.LLL()) == null || (roomId6 = rTCRoomExLLL6.getRoomId()) == null) {
                                                    roomId6 = "";
                                                }
                                                String interactId3 = c316200CKx17.d.getInteractId();
                                                if (interactId3 == null) {
                                                    interactId3 = "";
                                                }
                                                next24.LLIZLLLIL(roomId6, interactId3);
                                            }
                                            C316200CKx c316200CKx18 = c316200CKx;
                                            CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet14 = c316200CKx18.i;
                                            Client client3 = client;
                                            Iterator<C0CL2> it38 = copyOnWriteArraySet14.iterator();
                                            while (it38.hasNext()) {
                                                C0CL2 next25 = it38.next();
                                                if (client3 == null || (rTCRoomExLLL5 = client3.LLL()) == null || (roomId5 = rTCRoomExLLL5.getRoomId()) == null) {
                                                    roomId5 = "";
                                                }
                                                C0C9E c0c9e3 = c316200CKx18.d;
                                                if (c0c9e3 == null || (interactId2 = c0c9e3.getInteractId()) == null) {
                                                    interactId2 = "";
                                                }
                                                next25.LLIZLLLIL(roomId5, interactId2);
                                            }
                                            break;
                                        case 1002:
                                            C316200CKx c316200CKx19 = c316200CKx;
                                            CopyOnWriteArrayList<C0CLD> copyOnWriteArrayList3 = c316200CKx19.j;
                                            Client client4 = client;
                                            Iterator<C0CLD> it39 = copyOnWriteArrayList3.iterator();
                                            while (it39.hasNext()) {
                                                C0CLD next26 = it39.next();
                                                if (client4 == null || (rTCRoomExLLL4 = client4.LLL()) == null || (roomId4 = rTCRoomExLLL4.getRoomId()) == null) {
                                                    roomId4 = "";
                                                }
                                                String interactId4 = c316200CKx19.d.getInteractId();
                                                if (interactId4 == null) {
                                                    interactId4 = "";
                                                }
                                                next26.LLLLLZ(roomId4, interactId4);
                                            }
                                            C316200CKx c316200CKx20 = c316200CKx;
                                            CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet15 = c316200CKx20.i;
                                            Client client5 = client;
                                            Iterator<C0CL2> it40 = copyOnWriteArraySet15.iterator();
                                            while (it40.hasNext()) {
                                                C0CL2 next27 = it40.next();
                                                if (client5 == null || (rTCRoomExLLL3 = client5.LLL()) == null || (roomId3 = rTCRoomExLLL3.getRoomId()) == null) {
                                                    roomId3 = "";
                                                }
                                                C0C9E c0c9e4 = c316200CKx20.d;
                                                if (c0c9e4 == null || (interactId = c0c9e4.getInteractId()) == null) {
                                                    interactId = "";
                                                }
                                                next27.LLLLLZ(roomId3, interactId);
                                            }
                                            break;
                                        case 1003:
                                            Object obj78 = params[0];
                                            if ((obj78 instanceof String) && (str9 = (String) obj78) != null) {
                                                C316200CKx c316200CKx21 = c316200CKx;
                                                Client client6 = client;
                                                Iterator<C0CLD> it41 = c316200CKx21.j.iterator();
                                                while (it41.hasNext()) {
                                                    C0CLD next28 = it41.next();
                                                    if (client6 == null || (rTCRoomExLLL2 = client6.LLL()) == null || (roomId2 = rTCRoomExLLL2.getRoomId()) == null) {
                                                        roomId2 = "";
                                                    }
                                                    next28.LJIIIIZZ(roomId2, str9);
                                                }
                                                break;
                                            }
                                            break;
                                        case 1004:
                                            Object obj79 = params[0];
                                            if ((obj79 instanceof String) && (str8 = (String) obj79) != null) {
                                                C316200CKx c316200CKx22 = c316200CKx;
                                                Client client7 = client;
                                                Iterator<C0CLD> it42 = c316200CKx22.j.iterator();
                                                while (it42.hasNext()) {
                                                    C0CLD next29 = it42.next();
                                                    if (client7 == null || (rTCRoomExLLL = client7.LLL()) == null || (roomId = rTCRoomExLLL.getRoomId()) == null) {
                                                        roomId = "";
                                                    }
                                                    next29.LIZLLL(roomId, str8);
                                                }
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                    return;
                }
                CopyOnWriteArraySet<C0CL2> copyOnWriteArraySet16 = c316200CKx.i;
                Object[] objArr25 = params;
                Iterator<C0CL2> it43 = copyOnWriteArraySet16.iterator();
                while (it43.hasNext()) {
                    C0CL2 next30 = it43.next();
                    if (next30 != null) {
                        Object obj80 = objArr25[0];
                        String[] strArr = obj80 instanceof String[] ? (String[]) obj80 : null;
                        Object obj81 = objArr25[1];
                        boolean[] zArr = obj81 instanceof boolean[] ? (boolean[]) obj81 : null;
                        Object obj82 = objArr25[2];
                        next30.LJIIJJI(strArr, zArr, obj82 instanceof int[] ? (int[]) obj82 : null);
                    }
                }
                Object[] objArr26 = params;
                Object obj83 = objArr26[0];
                String[] strArr2 = obj83 instanceof String[] ? (String[]) obj83 : null;
                Object obj84 = objArr26[1];
                boolean[] zArr2 = obj84 instanceof boolean[] ? (boolean[]) obj84 : null;
                C316200CKx c316200CKx23 = c316200CKx;
                if (strArr2 != null && zArr2 != null) {
                    Iterator<C0CLD> it44 = c316200CKx23.j.iterator();
                    while (it44.hasNext()) {
                        it44.next().onTalkStateUpdated(strArr2, zArr2);
                    }
                }
            }
        });
    }
}
