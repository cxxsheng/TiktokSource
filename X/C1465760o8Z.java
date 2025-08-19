package X;

import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.network.outer.IOpenNetworkApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0o8Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465760o8Z implements InterfaceC1474990oNS {
    public final /* synthetic */ C1428370nAG LIZ;
    public final C1525450pgq LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public final ConcurrentHashMap<Long, InterfaceC1430280nDL<HttpResponse>> LJ;
    public final AtomicLong LJFF;
    public final ConcurrentHashMap<String, IOpenNetworkApi> LJI;

    @Override // X.InterfaceC1474990oNS
    public final boolean LIZJ() {
        if (this.LJ.size() >= this.LIZJ) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        this.LIZ.LIZIZ();
        this.LIZIZ.LIZJ.clear();
        Iterator<Map.Entry<Long, InterfaceC1430280nDL<HttpResponse>>> it = this.LJ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
        }
        this.LJ.clear();
    }

    public final void LJI(long j) {
        if (1 <= j && j < 60001) {
            this.LIZLLL = j;
        } else {
            this.LIZLLL = 60000L;
        }
    }

    public C1465760o8Z(C1525450pgq retrofitProvider) {
        Intrinsics.checkNotNullParameter(retrofitProvider, "retrofitProvider");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = retrofitProvider;
        this.LIZJ = 10;
        this.LIZLLL = 60000L;
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new AtomicLong(1L);
        this.LJI = new ConcurrentHashMap<>();
    }

    public final IOpenNetworkApi LJ(String str) {
        IOpenNetworkApi iOpenNetworkApi = this.LJI.get(str);
        if (iOpenNetworkApi == null) {
            iOpenNetworkApi = (IOpenNetworkApi) this.LIZIZ.getRetrofitInstance(str).create(IOpenNetworkApi.class);
            this.LJI.put(str, iOpenNetworkApi);
        }
        Intrinsics.checkNotNull(iOpenNetworkApi);
        return iOpenNetworkApi;
    }

    public final void LIZLLL(Call<?> call, long j, Function3<? super Integer, ? super JSONObject, ? super String, Unit> function3, Function1<? super Throwable, Unit> function1, boolean z) {
        Observable observableEmpty;
        long j2 = j;
        C19779012Kb c19779012Kb = new C19779012Kb(call);
        long andIncrement = this.LJFF.getAndIncrement();
        this.LJ.put(Long.valueOf(andIncrement), c19779012Kb);
        if (j2 > 60000) {
            j2 = 60000;
        } else if (j2 <= 0) {
            j2 = this.LIZLLL;
        }
        if (z) {
            observableEmpty = Observable.never();
        } else {
            observableEmpty = Observable.empty();
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS775S0100000_30(c19779012Kb, 2)).delaySubscription(observableEmpty).timeout(j2, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30((Function3) function3, (Function3<? super Integer, ? super JSONObject, ? super String, Unit>) this, (C1465760o8Z) andIncrement, 6L), 249), new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30((Function1) function1, (Function1<? super Throwable, Unit>) this, (C1465760o8Z) andIncrement, 7L), 249));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZ.LIZ(disposableSubscribe);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6 A[Catch: all -> 0x00ae, TryCatch #0 {all -> 0x00ae, blocks: (B:5:0x003c, B:6:0x0041, B:7:0x0044, B:8:0x004f, B:10:0x0057, B:22:0x00a6, B:11:0x0064, B:13:0x006c, B:14:0x0079, B:16:0x0081, B:17:0x008e, B:19:0x0096), top: B:27:0x003c }] */
    @Override // X.InterfaceC1474990oNS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.util.Map<java.lang.String, java.lang.String> r17, java.util.Map<java.lang.String, java.lang.String> r18, long r19, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super org.json.JSONObject, ? super java.lang.String, kotlin.Unit> r21, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r22, boolean r23) {
        /*
            r13 = this;
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "method"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "relativeUrl"
            r3 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "headerMap"
            r4 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "queryMap"
            r5 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "onSuccess"
            r10 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "onError"
            r11 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.0OqD r0 = X.C635940OqD.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3c
            return
        L3c:
            int r0 = r15.hashCode()     // Catch: java.lang.Throwable -> Lae
            r6 = r13
            switch(r0) {
                case -531492226: goto L4f;
                case 70454: goto L64;
                case 2213344: goto L79;
                case 2012838315: goto L8e;
                default: goto L44;
            }     // Catch: java.lang.Throwable -> Lae
        L44:
            java.lang.Throwable r1 = new java.lang.Throwable     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "http method error."
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lae
            r11.invoke(r1)     // Catch: java.lang.Throwable -> Lae
            goto La3
        L4f:
            java.lang.String r0 = "OPTIONS"
            boolean r0 = r15.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L44
            com.bytedance.android.live.broadcastgame.opengame.network.outer.IOpenNetworkApi r0 = r6.LJ(r14)     // Catch: java.lang.Throwable -> Lae
            r1 = 0
            r2 = 2147483647(0x7fffffff, float:NaN)
            com.bytedance.retrofit2.Call r7 = r0.doOptions(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lae
            goto La4
        L64:
            java.lang.String r0 = "GET"
            boolean r0 = r15.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L44
            com.bytedance.android.live.broadcastgame.opengame.network.outer.IOpenNetworkApi r0 = r6.LJ(r14)     // Catch: java.lang.Throwable -> Lae
            r1 = 0
            r2 = 2147483647(0x7fffffff, float:NaN)
            com.bytedance.retrofit2.Call r7 = r0.doGet(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lae
            goto La4
        L79:
            java.lang.String r0 = "HEAD"
            boolean r0 = r15.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L44
            com.bytedance.android.live.broadcastgame.opengame.network.outer.IOpenNetworkApi r0 = r6.LJ(r14)     // Catch: java.lang.Throwable -> Lae
            r1 = 0
            r2 = 2147483647(0x7fffffff, float:NaN)
            com.bytedance.retrofit2.Call r7 = r0.doHead(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lae
            goto La4
        L8e:
            java.lang.String r0 = "DELETE"
            boolean r0 = r15.equals(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L44
            com.bytedance.android.live.broadcastgame.opengame.network.outer.IOpenNetworkApi r0 = r6.LJ(r14)     // Catch: java.lang.Throwable -> Lae
            r1 = 0
            r2 = 2147483647(0x7fffffff, float:NaN)
            com.bytedance.retrofit2.Call r7 = r0.doDelete(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lae
            goto La4
        La3:
            return
        La4:
            if (r7 == 0) goto Lc4
            r12 = r23
            r8 = r19
            r6.LIZLLL(r7, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> Lae
            return
        Lae:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro2.ope.n.ou.ope60"
            java.lang.String r2 = "dorewqma"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r11.invoke(r4)
            java.lang.String r1 = "OpenNetworkExecutor"
            java.lang.String r0 = "doRequestWithQueryMap"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0, r4)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1465760o8Z.LIZIZ(java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.util.Map, long, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, boolean):void");
    }

    @Override // X.InterfaceC1474990oNS
    public final void LIZ(String domain, String method, String relativeUrl, Map<String, String> headerMap, byte[] bArr, String mimeType, long j, Function3<? super Integer, ? super JSONObject, ? super String, Unit> onSuccess, Function1<? super Throwable, Unit> onError, boolean z) {
        Call<TypedInput> callDoPut;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(relativeUrl, "relativeUrl");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (!C635940OqD.LIZ.getValue().booleanValue()) {
            return;
        }
        try {
            if (Intrinsics.areEqual(method, "POST")) {
                callDoPut = LJ(domain).doPost(false, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, new TypedByteArray(mimeType, bArr, new String[0]));
            } else if (Intrinsics.areEqual(method, "PUT")) {
                callDoPut = LJ(domain).doPut(false, UserPublishActiveness.INVALID_VALUE, relativeUrl, headerMap, new TypedByteArray(mimeType, bArr, new String[0]));
            } else {
                onError.invoke(new Throwable("http method error."));
                return;
            }
            if (callDoPut != null) {
                LIZLLL(callDoPut, j, onSuccess, onError, z);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.n.ou.ope60", "dorewbo", "java/lang/Throwable", ProfileManager.VERSION);
            onError.invoke(th);
            ALogger.e("OpenNetworkExecutor", "doRequestWithBody", th);
        }
    }
}
