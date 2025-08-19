package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21128117fQ implements C07VH, InterfaceC1610706Cg {
    public static final /* synthetic */ int p = 0;
    public final String a = "keva_delete";
    public String b = "";
    public final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();
    public InterfaceC21128617fV d;
    public boolean e;
    public boolean f;
    public final Lazy g;
    public long h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final BehaviorSubject<Boolean> f4434m;
    public String n;
    public final Lazy o;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        InterfaceC21128617fV interfaceC21128617fV = this.d;
        if (interfaceC21128617fV != null) {
            interfaceC21128617fV.LIZ();
        }
    }

    public final InterfaceC21128017fP LJIIIZ() {
        return (InterfaceC21128017fP) this.o.getValue();
    }

    public final InterfaceC21128917fY LJIIJ() {
        return (InterfaceC21128917fY) this.g.getValue();
    }

    public final String LIZLLL() {
        String strLIZ;
        InterfaceC21216617th interfaceC21216617thLIZIZ;
        String str = this.n;
        if (str == null || str.length() == 0) {
            if (C21201217rD.LIZ().getEnable()) {
                this.n = new C1642030sis().LIZJ();
            } else {
                InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                if (interfaceC1645930spALIZ != null && (interfaceC21216617thLIZIZ = interfaceC1645930spALIZ.LIZIZ()) != null) {
                    strLIZ = interfaceC21216617thLIZIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                this.n = strLIZ;
            }
        }
        return this.n;
    }

    public C21128117fQ() {
        new ConcurrentHashMap();
        this.g = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(105));
        this.h = -1L;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.f4434m = behaviorSubjectCreateDefault;
        this.o = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(106));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.17fR] */
    public final void LJIILIIL() {
        String strLIZLLL;
        if (!LJIIJ().getEnable()) {
            C21223317um.LIZJ(4, "GiftAssetClean", "setting未开启", null);
            this.f4434m.onNext(Boolean.TRUE);
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        StringBuilder sb = StringBuilderCache.get();
        String strLIZLLL2 = LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "";
        }
        sb.append(C604902Hk.LIZ(strLIZLLL2));
        sb.append("zip");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("makeDownloadDir, ");
        sb2.append(strRelease);
        C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb2));
        if (LJIIIZ().r1(strRelease) || ((InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class)).LJLLILLLL(strRelease)) {
            this.b = strRelease;
        }
        if (LJIIJ().getEnableWatch() && (strLIZLLL = LIZLLL()) != null && strLIZLLL.length() != 0 && LJIIIZ().r1(strLIZLLL)) {
            C21128317fS c21128317fSLJLJJI = LJIIIZ().LJLJJI(strLIZLLL, new InterfaceC21128717fW() { // from class: X.17fR
                @Override // X.InterfaceC21128717fW
                public void onEvent(int i, String str) {
                    if ((i & 4095) == 512 && str != null && str.length() != 0) {
                        this.LIZ.c.remove(str);
                    }
                }
            });
            c21128317fSLJLJJI.LIZIZ();
            this.d = c21128317fSLJLJJI;
        }
        Single singleCreate = Single.create(new SingleOnSubscribe<Boolean>() { // from class: X.17fO
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Boolean> emitter) {
                String strLIZLLL3;
                boolean z;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.LIZ.c.isEmpty() && (strLIZLLL3 = this.LIZ.LIZLLL()) != null && strLIZLLL3.length() != 0) {
                    C21128117fQ c21128117fQ = this.LIZ;
                    c21128117fQ.k = C21127017fF.LIZ.LJIIIZ(c21128117fQ.a);
                    List<String> listLJJI = this.LIZ.LJIIIZ().LJJI(strLIZLLL3);
                    if (listLJJI != null) {
                        C21128117fQ c21128117fQ2 = this.LIZ;
                        for (String str : listLJJI) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("collectAssetFile, localDirectory foreach, filePath = ");
                            sb3.append(str);
                            C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb3));
                            if (!c21128117fQ2.k) {
                                List<String> listLJJI2 = c21128117fQ2.LJIIIZ().LJJI(str);
                                if (listLJJI2 != null) {
                                    z = false;
                                    for (String str2 : listLJJI2) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("collectAssetFile, localDirectory subForeach, filePath = ");
                                        sb4.append(str2);
                                        C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb4));
                                        InterfaceC21215417tV interfaceC21215417tV = C1645910sp8.LIZ;
                                        if (Intrinsics.areEqual(".fetched", C604902Hk.LIZIZ(str2))) {
                                            z = true;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                String strLIZIZ = C604902Hk.LIZIZ(str);
                                if (strLIZIZ != null) {
                                    if (z) {
                                        c21128117fQ2.c.put(strLIZIZ, str);
                                    } else if (!Intrinsics.areEqual("zip", strLIZIZ)) {
                                        c21128117fQ2.LJIIIZ().LLLLII(str);
                                        c21128117fQ2.j++;
                                    }
                                }
                            } else {
                                String strLIZIZ2 = C604902Hk.LIZIZ(str);
                                if (strLIZIZ2 != null) {
                                    c21128117fQ2.c.put(strLIZIZ2, str);
                                }
                            }
                        }
                    }
                    C21128117fQ c21128117fQ3 = this.LIZ;
                    c21128117fQ3.f = true;
                    c21128117fQ3.h = System.currentTimeMillis() - jCurrentTimeMillis;
                    C21128117fQ c21128117fQ4 = this.LIZ;
                    c21128117fQ4.i = c21128117fQ4.c.size();
                    C21128117fQ c21128117fQ5 = this.LIZ;
                    if (c21128117fQ5.j == 0) {
                        C21127017fF.LIZ.LIZJ(c21128117fQ5.a);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("===========collectSize=");
                    sb5.append(this.LIZ.i);
                    sb5.append(", collectTime=");
                    sb5.append(this.LIZ.h);
                    sb5.append(", deleteSize=");
                    sb5.append(this.LIZ.j);
                    sb5.append(", completeDelete=");
                    sb5.append(this.LIZ.k);
                    sb5.append(", mAssetsFileArray=");
                    String json = GsonProtectorUtils.toJson(Json.getGson(), this.LIZ.c);
                    Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                    sb5.append(json);
                    C21223317um.LIZ("GiftAssetClean", StringBuilderCache.release(sb5));
                    emitter.onSuccess(Boolean.TRUE);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(source)");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Single singleSubscribeOn = singleCreate.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 60), 204), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(40), 205));
    }

    public final String LIZ(C21215217tT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C604902Hk.LIZ(this.b));
        sb.append(request.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
