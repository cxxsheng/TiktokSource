package Y;

import X.C350090DhE;
import X.C350120DhH;
import X.C350130DhI;
import X.C350230DhS;
import X.C350350Dhe;
import X.C350500Dht;
import X.InterfaceC337280D3z;
import X.InterfaceC349950Dh0;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.data.remote.LogPB;
import com.bytedance.android.shopping.buynow.data.repo.BuyNowRepository;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowFirstScreenNode;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public class AOSubscribeS16S0500000_7 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Unit> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS16S0500000_7 aOSubscribeS16S0500000_7, final ObservableEmitter emitter) {
        C350120DhH c350120DhH;
        Observable observableLIZLLL;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Observable observableLIZ;
        C350130DhI c350130DhI;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C350230DhS c350230DhS = (C350230DhS) aOSubscribeS16S0500000_7.l0;
        InterfaceC349950Dh0 interfaceC349950Dh0 = c350230DhS.LIZ;
        if ((interfaceC349950Dh0 instanceof C350130DhI) && (c350130DhI = (C350130DhI) interfaceC349950Dh0) != null) {
            observableLIZLLL = BuyNowRepository.LIZJ(c350130DhI, c350230DhS.LIZIZ, c350230DhS.LIZJ, c350230DhS.LIZLLL);
        } else if (!(interfaceC349950Dh0 instanceof C350120DhH) || (c350120DhH = (C350120DhH) interfaceC349950Dh0) == null) {
            return;
        } else {
            observableLIZLLL = BuyNowRepository.LIZLLL(c350120DhH, c350230DhS.LIZIZ, c350230DhS.LIZJ, c350230DhS.LIZLLL, false);
        }
        if (observableLIZLLL != null && (observableSubscribeOn = observableLIZLLL.subscribeOn(Schedulers.newThread())) != null && (observableObserveOn = observableSubscribeOn.observeOn(Schedulers.io())) != null && (observableLIZ = C350350Dhe.LIZ(observableObserveOn, (InterfaceC337280D3z) aOSubscribeS16S0500000_7.l1)) != null) {
            final UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper = (UltimateBuyCacheQueryHelper) aOSubscribeS16S0500000_7.l2;
            final C350500Dht c350500Dht = (C350500Dht) aOSubscribeS16S0500000_7.l3;
            final C350090DhE c350090DhE = (C350090DhE) aOSubscribeS16S0500000_7.l4;
            observableLIZ.subscribe(new Observer<SsResponse<String>>() { // from class: X.0Dha
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    emitter.onComplete();
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper2 = ultimateBuyCacheQueryHelper;
                    if (ultimateBuyCacheQueryHelper2 != null && ultimateBuyCacheQueryHelper2.LJI) {
                        return;
                    }
                    emitter.onError(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(SsResponse<String> ssResponse) throws JSONException {
                    Boolean boolValueOf;
                    C350460Dhp c350460Dhp;
                    C350460Dhp c350460Dhp2;
                    C350460Dhp c350460Dhp3;
                    UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper2;
                    C350460Dhp c350460Dhp4;
                    LogPB logPBLIZJ;
                    Map<String, Long> serverTiming;
                    C350460Dhp c350460Dhp5;
                    C350460Dhp c350460Dhp6;
                    C350460Dhp c350460Dhp7;
                    C350460Dhp c350460Dhp8;
                    SsResponse<String> retrofitResponse = ssResponse;
                    Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
                    UltimateBuyCacheQueryHelper ultimateBuyCacheQueryHelper3 = ultimateBuyCacheQueryHelper;
                    if (ultimateBuyCacheQueryHelper3 != null && ultimateBuyCacheQueryHelper3.LJI) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C350500Dht c350500Dht2 = c350500Dht;
                    if (c350500Dht2 != null && (c350460Dhp8 = c350500Dht2.LIZ) != null) {
                        c350460Dhp8.LIZ(BuyNowFirstScreenNode.NATIVE_NET_END, jCurrentTimeMillis);
                    }
                    C350500Dht c350500Dht3 = c350500Dht;
                    if (c350500Dht3 != null && (c350460Dhp7 = c350500Dht3.LIZ) != null) {
                        c350460Dhp7.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_START, System.currentTimeMillis());
                    }
                    C350410Dhk c350410Dhk = (C350410Dhk) GsonProtectorUtils.fromJson(GsonHelper.get(), retrofitResponse.body(), C350410Dhk.class);
                    String strLIZ = C357760Dtb.LIZ(retrofitResponse);
                    C350500Dht c350500Dht4 = c350500Dht;
                    if (c350500Dht4 != null && (c350460Dhp6 = c350500Dht4.LIZ) != null) {
                        c350460Dhp6.LIZ(BuyNowFirstScreenNode.PARSE_RESPONSE_END, System.currentTimeMillis());
                    }
                    if (c350410Dhk != null && (logPBLIZJ = c350410Dhk.LIZJ()) != null && (serverTiming = logPBLIZJ.getServerTiming()) != null) {
                        C350500Dht c350500Dht5 = c350500Dht;
                        for (Map.Entry<String, Long> entry : serverTiming.entrySet()) {
                            if (c350500Dht5 != null && (c350460Dhp5 = c350500Dht5.LIZ) != null) {
                                String node = entry.getKey();
                                long jLJII = C337620D5h.LJII(entry.getValue());
                                Intrinsics.checkNotNullParameter(node, "node");
                                c350460Dhp5.LIZJ(jLJII, node);
                            }
                        }
                    }
                    C350500Dht c350500Dht6 = c350500Dht;
                    if (c350500Dht6 != null && (c350460Dhp4 = c350500Dht6.LIZ) != null) {
                        c350460Dhp4.LIZ(BuyNowFirstScreenNode.REQUEST_END, System.currentTimeMillis());
                    }
                    if (c350410Dhk != null) {
                        boolValueOf = Boolean.valueOf(c350410Dhk.isSuccess());
                    } else {
                        boolValueOf = null;
                    }
                    if (C337620D5h.LJIIIIZZ(boolValueOf)) {
                        C350340Dhd.LIZ(jCurrentTimeMillis, retrofitResponse, BuyNowRepository.LIZ(c350090DhE.LIZ));
                        if (c350090DhE.LIZ.LIZIZ() && (ultimateBuyCacheQueryHelper2 = ultimateBuyCacheQueryHelper) != null) {
                            ultimateBuyCacheQueryHelper2.LIZ();
                        }
                    }
                    C350500Dht c350500Dht7 = c350500Dht;
                    if (c350500Dht7 != null && (c350460Dhp3 = c350500Dht7.LIZ) != null) {
                        c350460Dhp3.LIZ(BuyNowFirstScreenNode.FETCH_END, System.currentTimeMillis());
                    }
                    C350500Dht c350500Dht8 = c350500Dht;
                    if (c350500Dht8 != null && (c350460Dhp2 = c350500Dht8.LIZ) != null) {
                        c350460Dhp2.LIZ(BuyNowFirstScreenNode.RENDER_START, System.currentTimeMillis());
                    }
                    C350500Dht c350500Dht9 = c350500Dht;
                    if (c350500Dht9 != null && (c350460Dhp = c350500Dht9.LIZ) != null) {
                        c350460Dhp.LIZ(BuyNowFirstScreenNode.STANDARD_RENDER_START, System.currentTimeMillis());
                    }
                    emitter.onNext(new C350240DhT(c350410Dhk, strLIZ, retrofitResponse.body().length(), 0));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x031b A[PHI: r33
      0x031b: PHI (r33v1 int) = (r33v0 int), (r33v15 int) binds: [B:170:0x0317, B:117:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0321 A[PHI: r29 r33
      0x0321: PHI (r29v1 java.lang.String) = (r29v0 java.lang.String), (r29v13 java.lang.String) binds: [B:173:0x031d, B:120:0x01fe] A[DONT_GENERATE, DONT_INLINE]
      0x0321: PHI (r33v2 int) = (r33v1 int), (r33v14 int) binds: [B:173:0x031d, B:120:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0327 A[PHI: r29 r30 r33
      0x0327: PHI (r29v2 java.lang.String) = (r29v1 java.lang.String), (r29v12 java.lang.String) binds: [B:176:0x0323, B:123:0x0208] A[DONT_GENERATE, DONT_INLINE]
      0x0327: PHI (r30v1 java.lang.Boolean) = (r30v0 java.lang.Boolean), (r30v11 java.lang.Boolean) binds: [B:176:0x0323, B:123:0x0208] A[DONT_GENERATE, DONT_INLINE]
      0x0327: PHI (r33v3 int) = (r33v2 int), (r33v13 int) binds: [B:176:0x0323, B:123:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x032d A[PHI: r29 r30 r31 r33
      0x032d: PHI (r29v3 java.lang.String) = (r29v2 java.lang.String), (r29v11 java.lang.String) binds: [B:179:0x0329, B:126:0x0212] A[DONT_GENERATE, DONT_INLINE]
      0x032d: PHI (r30v2 java.lang.Boolean) = (r30v1 java.lang.Boolean), (r30v10 java.lang.Boolean) binds: [B:179:0x0329, B:126:0x0212] A[DONT_GENERATE, DONT_INLINE]
      0x032d: PHI (r31v1 java.lang.Integer) = (r31v0 java.lang.Integer), (r31v9 java.lang.Integer) binds: [B:179:0x0329, B:126:0x0212] A[DONT_GENERATE, DONT_INLINE]
      0x032d: PHI (r33v4 int) = (r33v3 int), (r33v12 int) binds: [B:179:0x0329, B:126:0x0212] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0333 A[PHI: r29 r30 r31 r32 r33
      0x0333: PHI (r29v4 java.lang.String) = (r29v3 java.lang.String), (r29v10 java.lang.String) binds: [B:182:0x032f, B:129:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x0333: PHI (r30v3 java.lang.Boolean) = (r30v2 java.lang.Boolean), (r30v9 java.lang.Boolean) binds: [B:182:0x032f, B:129:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x0333: PHI (r31v2 java.lang.Integer) = (r31v1 java.lang.Integer), (r31v8 java.lang.Integer) binds: [B:182:0x032f, B:129:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x0333: PHI (r32v1 java.util.List<java.lang.String>) = (r32v0 java.util.List<java.lang.String>), (r32v7 java.util.List<java.lang.String>) binds: [B:182:0x032f, B:129:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x0333: PHI (r33v5 int) = (r33v4 int), (r33v11 int) binds: [B:182:0x032f, B:129:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0339 A[PHI: r29 r30 r31 r32 r33 r35
      0x0339: PHI (r29v5 java.lang.String) = (r29v4 java.lang.String), (r29v9 java.lang.String) binds: [B:185:0x0335, B:132:0x0226] A[DONT_GENERATE, DONT_INLINE]
      0x0339: PHI (r30v4 java.lang.Boolean) = (r30v3 java.lang.Boolean), (r30v8 java.lang.Boolean) binds: [B:185:0x0335, B:132:0x0226] A[DONT_GENERATE, DONT_INLINE]
      0x0339: PHI (r31v3 java.lang.Integer) = (r31v2 java.lang.Integer), (r31v7 java.lang.Integer) binds: [B:185:0x0335, B:132:0x0226] A[DONT_GENERATE, DONT_INLINE]
      0x0339: PHI (r32v2 java.util.List<java.lang.String>) = (r32v1 java.util.List<java.lang.String>), (r32v6 java.util.List<java.lang.String>) binds: [B:185:0x0335, B:132:0x0226] A[DONT_GENERATE, DONT_INLINE]
      0x0339: PHI (r33v6 int) = (r33v5 int), (r33v10 int) binds: [B:185:0x0335, B:132:0x0226] A[DONT_GENERATE, DONT_INLINE]
      0x0339: PHI (r35v1 java.lang.String) = (r35v0 java.lang.String), (r35v5 java.lang.String) binds: [B:185:0x0335, B:132:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x033f A[PHI: r29 r30 r31 r32 r33 r34 r35
      0x033f: PHI (r29v6 java.lang.String) = (r29v5 java.lang.String), (r29v8 java.lang.String) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r30v5 java.lang.Boolean) = (r30v4 java.lang.Boolean), (r30v7 java.lang.Boolean) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r31v4 java.lang.Integer) = (r31v3 java.lang.Integer), (r31v6 java.lang.Integer) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r32v3 java.util.List<java.lang.String>) = (r32v2 java.util.List<java.lang.String>), (r32v5 java.util.List<java.lang.String>) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r33v7 int) = (r33v6 int), (r33v9 int) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r34v1 java.lang.Integer) = (r34v0 java.lang.Integer), (r34v3 java.lang.Integer) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]
      0x033f: PHI (r35v2 java.lang.String) = (r35v1 java.lang.String), (r35v4 java.lang.String) binds: [B:188:0x033b, B:135:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x036e A[PHI: r24
      0x036e: PHI (r24v1 boolean) = (r24v0 boolean), (r24v3 boolean), (r24v3 boolean) binds: [B:204:0x036a, B:96:0x01b1, B:201:0x0363] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$0(Y.AOSubscribeS16S0500000_7 r42, io.reactivex.ObservableEmitter r43) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS16S0500000_7.subscribe$0(Y.AOSubscribeS16S0500000_7, io.reactivex.ObservableEmitter):void");
    }

    public AOSubscribeS16S0500000_7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
    }
}
