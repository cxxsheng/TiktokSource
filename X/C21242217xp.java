package X;

import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.format.ProfitFormatLoaderServiceKt;
import com.bytedance.android.live.profit.format.ProfitFormatScope;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* renamed from: X.17xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21242217xp {
    public final InterfaceC21243017xx LIZ;
    public final C21242317xq LIZIZ;
    public C834360WhT LIZJ;
    public C21242817xv LIZLLL;
    public boolean LJ;
    public String LJFF;
    public InterfaceC21243317y0 LJI;
    public Disposable LJII;
    public boolean LJIIIIZZ;

    public final void LIZIZ() {
        String rtcRoomId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopRoom, roomId: ");
        C21242817xv c21242817xv = this.LIZLLL;
        if (c21242817xv != null) {
            rtcRoomId = c21242817xv.LIZLLL.getRtcRoomId();
        } else {
            rtcRoomId = null;
        }
        sb.append(rtcRoomId);
        C0P9R.LIZLLL(this, StringBuilderCache.release(sb), null);
        this.LIZLLL = null;
        this.LJI = null;
        this.LJFF = null;
        this.LIZJ = null;
        this.LJ = false;
        this.LJIIIIZZ = false;
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.17xq] */
    public C21242217xp() {
        C17QZ c17qz = (C17QZ) ProfitFormatLoaderServiceKt.LIZ.getValue();
        Intrinsics.checkNotNullParameter(c17qz, "<this>");
        KClass serviceType = Reflection.getOrCreateKotlinClass(InterfaceC21243017xx.class);
        c17qz.getClass();
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        ScopeManager scopeManager = ScopeManager.LIZ;
        ProfitFormatScope profitFormatScope = c17qz.a;
        if (profitFormatScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profitFormatScope");
            profitFormatScope = null;
        }
        Class javaClass = JvmClassMappingKt.getJavaClass(serviceType);
        scopeManager.getClass();
        InterfaceC21244017y7 interfaceC21244017y7 = (InterfaceC21244017y7) ScopeManager.LJFF(profitFormatScope, javaClass);
        if (interfaceC21244017y7 != null) {
            this.LIZ = (InterfaceC21243017xx) interfaceC21244017y7;
            C0QE9.LIZJ.getValue(null, C0QE9.LIZ[1]).getClass();
            this.LIZIZ = new C0P9Q() { // from class: X.17xq
                @Override // X.C0P9P
                public final void LIZIZ(String str) {
                    InterfaceC21243317y0 interfaceC21243317y0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUserLeaved, id: ");
                    sb.append(str);
                    sb.append(", reason: ");
                    sb.append(0L);
                    C0P9R.LIZLLL(this, StringBuilderCache.release(sb), "rtcListener");
                    if (Intrinsics.areEqual(this.LIZ.LJFF, str) && (interfaceC21243317y0 = this.LIZ.LJI) != null) {
                        interfaceC21243317y0.LIZJ("aiLeave");
                    }
                }

                @Override // X.C0P9P
                public final void LIZLLL(long j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError, code: ");
                    sb.append(j);
                    C0P9R.LIZIZ(this, StringBuilderCache.release(sb), "rtcListener", null);
                    InterfaceC21243317y0 interfaceC21243317y0 = this.LIZ.LJI;
                    if (interfaceC21243317y0 != null) {
                        interfaceC21243317y0.LIZJ("rtcError");
                    }
                }

                @Override // X.C0P9P
                public final void onFirstRemoteAudioFrame(String str) throws JSONException {
                    long jCurrentTimeMillis;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C21242817xv c21242817xv = this.LIZ.LIZLLL;
                    if (c21242817xv != null) {
                        jCurrentTimeMillis = c21242817xv.LJ;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFirstRemoteAudioFrame, id: ");
                    sb.append(str);
                    C0P9R.LIZLLL(this, StringBuilderCache.release(sb), "rtcListener");
                    C21233017wL.LIZIZ(VoiceChatTraceStep.FIRST_FRAME, UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("duration", String.valueOf(j))), UtilityKotlinExtentionsKt.json(), 0);
                    C17O0.LIZ("format_call_first_audio_frame", MapsKt__MapsKt.plus(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(j))), C21233017wL.LIZIZ));
                }

                @Override // X.C0P9P
                public final void onUserJoined(String interactId) throws JSONException {
                    Intrinsics.checkNotNullParameter(interactId, "interactId");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onUserJoined, id: ");
                    sb.append(interactId);
                    C0P9R.LIZLLL(this, StringBuilderCache.release(sb), "rtcListener");
                    C21242817xv c21242817xv = this.LIZ.LIZLLL;
                    String str = null;
                    if (c21242817xv != null) {
                        str = c21242817xv.LIZIZ;
                    }
                    if (Intrinsics.areEqual(interactId, str)) {
                        C21242217xp c21242217xp = this.LIZ;
                        if (!c21242217xp.LJIIIIZZ) {
                            c21242217xp.LIZ.LJFF();
                        }
                        C21233017wL.LIZIZ(VoiceChatTraceStep.JOIN_ROOM, UtilityKotlinExtentionsKt.json(), UtilityKotlinExtentionsKt.json(), 1);
                        return;
                    }
                    this.LIZ.LJFF = interactId;
                    MapsKt__MapsKt.putAll(C21233017wL.LIZIZ, new Pair[]{TuplesKt.to("ai_id", interactId)});
                    Disposable disposable = this.LIZ.LJII;
                    if (disposable == null) {
                        return;
                    }
                    disposable.dispose();
                }

                @Override // X.C0P9P
                public final void LJII(long j, Exception exc) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStartFailed, code: ");
                    sb.append(j);
                    C0P9R.LIZIZ(this, StringBuilderCache.release(sb), "rtcListener", exc);
                    C21233017wL.LIZIZ(VoiceChatTraceStep.JOIN_ROOM, UtilityKotlinExtentionsKt.json(), UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("error_code", String.valueOf(j)), TuplesKt.to("error_msg", ExceptionsKt__ExceptionsKt.stackTraceToString(exc))), -1);
                    InterfaceC21243317y0 interfaceC21243317y0 = this.LIZ.LJI;
                    if (interfaceC21243317y0 != null) {
                        interfaceC21243317y0.LIZJ("userJoinError");
                    }
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
                
                    r4 = new org.json.JSONObject(r9.optString("data"));
                    kotlin.Result.m1866constructorimpl(r4);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
                
                    r0 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.l.pro9.for.voi1.mes.RtcRoomMessageFactory", "pame", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    r4 = kotlin.ResultKt.createFailure(r0);
                    kotlin.Result.m1866constructorimpl(r4);
                 */
                @Override // X.C0P9P
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onRoomMessageReceived(java.lang.String r13, java.lang.String r14) {
                    /*
                        Method dump skipped, instructions count: 311
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21242317xq.onRoomMessageReceived(java.lang.String, java.lang.String):void");
                }
            };
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Required service ");
            sb.append(serviceType);
            sb.append(" not found");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }

    public final void LIZ(C21242817xv sessionInfo, C21242117xo callback) throws JSONException {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL = sessionInfo;
        this.LJI = callback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRoom, roomID: ");
        sb.append(sessionInfo.LIZLLL.getRtcRoomId());
        C0P9R.LIZLLL(this, StringBuilderCache.release(sb), null);
        this.LIZ.LIZJ(this.LIZIZ);
        this.LIZ.LIZLLL(sessionInfo.LIZ, sessionInfo.LIZLLL.getRtcAppId(), sessionInfo.LIZLLL.getRtcToken(), sessionInfo.LIZLLL.getRtcRoomId(), sessionInfo.LIZIZ, sessionInfo.LIZJ, sessionInfo.LIZLLL.getRtcBusinessId());
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observableTimer = Observable.timer(((Number) C0QE9.LIZLLL.getValue(null, C0QE9.LIZ[2])).longValue(), TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        this.LJII = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, callback, 22), 112));
        C21233017wL.LIZIZ(VoiceChatTraceStep.JOIN_ROOM, UtilityKotlinExtentionsKt.json(), UtilityKotlinExtentionsKt.json(), 0);
    }
}
