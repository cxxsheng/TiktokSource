package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* renamed from: X.122Q, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C122Q extends C123Y implements InterfaceC197468127r {
    public final TokenCert b;
    public boolean c;

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    public C122Q() {
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-gcp_request_current_location");
        tokenCertWith.auth("wwac");
        this.b = tokenCertWith;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.122w] */
    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        C197347123a.LIZLLL("CGLocationProvider", "CGLocationProvider onInitSuccess");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != 0) {
            iXPlayApiForLive.LJII(new AnonymousClass1236() { // from class: X.122w
                @Override // X.AnonymousClass1236
                public final void LIZ(final C959210axY requestResultCallback) {
                    C197326122f c197326122f;
                    C197407125i c197407125i;
                    C197344122x c197344122x;
                    Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
                    C19758012Bz c19758012Bz2 = this.LIZ.a;
                    if (c19758012Bz2 != null && (c197407125i = (C197407125i) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null && (c197344122x = c197407125i.k) != null) {
                        boolean z = this.LIZ.c;
                        C197407125i c197407125i2 = c197344122x.a;
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            Result.m1866constructorimpl(jSONObject2.put("is_locating", z));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGLocationMonitor", "monitorLocationRequest", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        c197407125i2.LJIILIIL("location", "location_request", null, null, jSONObject, jSONObject2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRequestCurrentLocation isLocating=");
                    sb.append(this.LIZ.c);
                    C197347123a.LIZLLL("CGLocationProvider", StringBuilderCache.release(sb));
                    final C122Q c122q = this.LIZ;
                    if (!c122q.c) {
                        c122q.c = true;
                        Function4<Integer, C959200axX, String, String, Unit> function4 = new Function4<Integer, C959200axX, String, String, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLocationProvider$onInitSuccess$1$onRequestCurrentLocation$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(4);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
                            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                            @Override // kotlin.jvm.functions.Function4
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r19, X.C959200axX r20, java.lang.String r21, java.lang.String r22) {
                                /*
                                    r18 = this;
                                    r0 = r19
                                    r15 = r22
                                    r3 = r21
                                    r4 = r20
                                    java.lang.Number r0 = (java.lang.Number) r0
                                    int r5 = r0.intValue()
                                    X.0axX r4 = (X.C959200axX) r4
                                    java.lang.String r3 = (java.lang.String) r3
                                    java.lang.String r15 = (java.lang.String) r15
                                    r6 = r18
                                    X.122Q r0 = r2
                                    r10 = 0
                                    r0.c = r10
                                    X.12Bz r1 = r0.a
                                    if (r1 == 0) goto L80
                                    java.lang.Class<X.125i> r0 = X.C197407125i.class
                                    kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                                    com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZ(r0)
                                    X.125i r0 = (X.C197407125i) r0
                                    if (r0 == 0) goto L80
                                    X.122x r1 = r0.k
                                    if (r1 == 0) goto L80
                                    java.lang.String r9 = "1"
                                    java.lang.String r8 = "java/lang/Throwable"
                                    java.lang.String r7 = "monitorLocationResult"
                                    java.lang.String r2 = "c.b.g.cl.pro6.mon.CGLocationMonitor"
                                    if (r3 == 0) goto L4b
                                    int r0 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L44
                                    java.lang.Integer r14 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L44
                                    goto L4c
                                L44:
                                    r0 = move-exception
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r7, r8, r9)
                                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                                L4b:
                                    r14 = 0
                                L4c:
                                    X.125i r11 = r1.a
                                    org.json.JSONObject r16 = new org.json.JSONObject
                                    r16.<init>()
                                    org.json.JSONObject r1 = new org.json.JSONObject
                                    r1.<init>()
                                    java.lang.String r0 = "status"
                                    r1.put(r0, r5)     // Catch: java.lang.Throwable -> L6c
                                    java.lang.String r0 = "location_is_null"
                                    if (r4 != 0) goto L62
                                    r10 = 1
                                L62:
                                    org.json.JSONObject r0 = r1.put(r0, r10)     // Catch: java.lang.Throwable -> L6c
                                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6c
                                    goto L77
                                L6a:
                                    r0 = move-exception
                                    goto L6d
                                L6c:
                                    r0 = move-exception
                                L6d:
                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r7, r8, r9)
                                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                                    kotlin.Result.m1866constructorimpl(r0)
                                L77:
                                    java.lang.String r12 = "location"
                                    java.lang.String r13 = "location_result"
                                    r17 = r1
                                    r11.LJIILIIL(r12, r13, r14, r15, r16, r17)
                                L80:
                                    kotlin.jvm.functions.Function4<java.lang.Integer, X.0axX, java.lang.String, java.lang.String, kotlin.Unit> r1 = r3
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                                    r1.invoke(r0, r4, r3, r15)
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGLocationProvider$onInitSuccess$1$onRequestCurrentLocation$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        };
                        C197347123a.LIZLLL("CGLocationProvider", "requestCurrentLocationInfo");
                        C19758012Bz c19758012Bz3 = c122q.a;
                        if (c19758012Bz3 != null && (c197326122f = (C197326122f) c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(C197326122f.class))) != null) {
                            c197326122f.LJJJLZIJ(CollectionsKt__CollectionsJVMKt.listOf("LOCATION"), new ALambdaS512S0200000_39((Function4) function4, (Function4<? super Integer, ? super C959200axX, ? super String, ? super String, Unit>) c122q, (C122Q) 148));
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
