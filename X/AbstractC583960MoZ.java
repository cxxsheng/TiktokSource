package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC583960MoZ<T> {
    public final Type LIZ;
    public final CopyOnWriteArrayList<Pair<String, T>> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC583980Mob<T>> LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile Boolean LJFF;
    public volatile String LJI;
    public volatile ECHybridNetworkVO LJII;
    public volatile Throwable LJIIIIZZ;

    public abstract Object LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, Object obj, String str);

    public abstract HomePageDTO LIZJ(List list);

    public AbstractC583960MoZ(Type typeOfT) {
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        this.LIZ = typeOfT;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    public final void LIZ(InterfaceC583980Mob<T> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridChunkedDataProcessor#addCallback()@");
            sb.append(hashCode());
            sb.append(", return because is released, currentDataListSize = ");
            sb.append(this.LIZIZ.size());
            sb.append(", currentCallbackListSize = ");
            sb.append(this.LIZJ.size());
            sb.append(", isFinished = ");
            sb.append(this.LJ);
            sb.append(", isSuccess = ");
            sb.append(this.LJFF);
            sb.append(", error = ");
            sb.append(this.LJIIIIZZ);
            sb.append(", apiKey = ");
            sb.append(this.LJI);
            sb.append(", networkVO = ");
            sb.append(this.LJII);
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ECHybridChunkedDataProcessor#addCallback()@");
        sb2.append(hashCode());
        sb2.append(", start");
        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
        synchronized (this.LIZIZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ECHybridChunkedDataProcessor#addCallback()@");
            sb3.append(hashCode());
            sb3.append(", currentDataListSize = ");
            sb3.append(this.LIZIZ.size());
            sb3.append(", currentCallbackListSize = ");
            sb3.append(this.LIZJ.size());
            sb3.append(", isFinished = ");
            sb3.append(this.LJ);
            sb3.append(", isSuccess = ");
            sb3.append(this.LJFF);
            ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb3));
            Iterator<Pair<String, T>> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                Pair<String, T> next = it.next();
                String str = this.LJI;
                if (str == null) {
                    str = "";
                }
                callback.LIZIZ(str, this.LJII, next.getFirst(), next.getSecond());
            }
            if (this.LJ) {
                if (Intrinsics.areEqual(this.LJFF, Boolean.TRUE)) {
                    String str2 = this.LJI;
                    if (str2 == null) {
                        str2 = "";
                    }
                    CopyOnWriteArrayList<Pair<String, T>> copyOnWriteArrayList = this.LIZIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
                    Iterator<Pair<String, T>> it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next().getSecond());
                    }
                    callback.onSuccess(LIZJ(arrayList), str2);
                } else {
                    String str3 = this.LJI;
                    if (str3 == null) {
                        str3 = "";
                    }
                    ECHybridNetworkVO eCHybridNetworkVO = this.LJII;
                    Throwable th = this.LJIIIIZZ;
                    if (th == null) {
                        th = new Throwable();
                    }
                    callback.LIZ(str3, th, eCHybridNetworkVO);
                }
            } else {
                this.LIZJ.add(callback);
            }
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz3 = C588560Mvz.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ECHybridChunkedDataProcessor#addCallback()@");
        sb4.append(hashCode());
        sb4.append(", end");
        ECMallLogUtil.LIZLLL(c588560Mvz3, StringBuilderCache.release(sb4));
    }

    public final void LJFF(String apiKey, ECHybridNetworkVO networkVO) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        if (this.LIZLLL) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridChunkedDataProcessor#onSuccess()@");
            sb.append(hashCode());
            sb.append(", return because is released, currentDataListSize = ");
            sb.append(this.LIZIZ.size());
            sb.append(", currentCallbackListSize = ");
            sb.append(this.LIZJ.size());
            sb.append(", isFinished = ");
            sb.append(this.LJ);
            sb.append(", isSuccess = ");
            sb.append(this.LJFF);
            sb.append(", error = ");
            sb.append(this.LJIIIIZZ);
            sb.append(", apiKey = ");
            sb.append(apiKey);
            sb.append(", networkVO = ");
            sb.append(networkVO);
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ECHybridChunkedDataProcessor#onSuccess()@");
        sb2.append(hashCode());
        sb2.append(", start");
        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
        this.LJI = apiKey;
        this.LJII = networkVO;
        synchronized (this.LIZIZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ECHybridChunkedDataProcessor#onSuccess()@");
            sb3.append(hashCode());
            sb3.append(", currentDataListSize = ");
            sb3.append(this.LIZIZ.size());
            sb3.append(", currentCallbackListSize = ");
            sb3.append(this.LIZJ.size());
            ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb3));
            CopyOnWriteArrayList<Pair<String, T>> copyOnWriteArrayList = this.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
            Iterator<Pair<String, T>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getSecond());
            }
            HomePageDTO homePageDTOLIZJ = LIZJ(arrayList);
            Iterator<InterfaceC583980Mob<T>> it2 = this.LIZJ.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess(homePageDTOLIZJ, apiKey);
            }
            this.LJ = true;
            this.LJFF = Boolean.TRUE;
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C588560Mvz.LIZIZ, "ECHybridChunkedDataProcessor#onSuccess()@" + hashCode() + ", end");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(ECHybridNetworkVO networkVO, String apiKey, String result) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.LIZLLL) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridChunkedDataProcessor#onChunkedResult()@");
            sb.append(hashCode());
            sb.append(", return because is released, currentDataListSize = ");
            sb.append(this.LIZIZ.size());
            sb.append(", currentCallbackListSize = ");
            sb.append(this.LIZJ.size());
            sb.append(", isFinished = ");
            sb.append(this.LJ);
            sb.append(", isSuccess = ");
            sb.append(this.LJFF);
            sb.append(", error = ");
            sb.append(this.LJIIIIZZ);
            sb.append(", apiKey = ");
            sb.append(apiKey);
            sb.append(", networkVO = ");
            sb.append(networkVO);
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ECHybridChunkedDataProcessor#onChunkedResult()@");
        sb2.append(hashCode());
        sb2.append(", start");
        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
        this.LJI = apiKey;
        this.LJII = networkVO;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            objCreateFailure = new Gson().fromJson(result, this.LIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.dat.ut.ech29", "ochu2res", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Object objLIZIZ = LIZIZ(networkVO, objCreateFailure, result);
        Lazy lazy3 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZ(C588570Mw0.LIZIZ, "ECHybridChunkedDataProcessor#onChunkedResult()@" + hashCode() + ", parse " + apiKey + " chunked data finished, duration = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        synchronized (this.LIZIZ) {
            C588560Mvz c588560Mvz3 = C588560Mvz.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ECHybridChunkedDataProcessor#onChunkedResult()@");
            sb3.append(hashCode());
            sb3.append(", currentDataListSize = ");
            sb3.append(this.LIZIZ.size());
            sb3.append(", currentCallbackListSize = ");
            sb3.append(this.LIZJ.size());
            ECMallLogUtil.LIZLLL(c588560Mvz3, StringBuilderCache.release(sb3));
            this.LIZIZ.add(TuplesKt.to(result, objLIZIZ));
            Iterator<InterfaceC583980Mob<T>> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(apiKey, networkVO, result, objLIZIZ);
            }
        }
        Lazy lazy4 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz4 = C588560Mvz.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ECHybridChunkedDataProcessor#onChunkedResult()@");
        sb4.append(hashCode());
        sb4.append(", end");
        ECMallLogUtil.LIZLLL(c588560Mvz4, StringBuilderCache.release(sb4));
    }

    public final void LJ(String apiKey, Throwable error, ECHybridNetworkVO networkVO) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.LIZLLL) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridChunkedDataProcessor#onError()@");
            sb.append(hashCode());
            sb.append(", return because is released, currentDataListSize = ");
            sb.append(this.LIZIZ.size());
            sb.append(", currentCallbackListSize = ");
            sb.append(this.LIZJ.size());
            sb.append(", isFinished = ");
            sb.append(this.LJ);
            sb.append(", isSuccess = ");
            sb.append(this.LJFF);
            sb.append(", error = ");
            sb.append(error);
            sb.append(", apiKey = ");
            sb.append(apiKey);
            sb.append(", networkVO = ");
            sb.append(networkVO);
            ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz2 = C588560Mvz.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ECHybridChunkedDataProcessor#onError()@");
        sb2.append(hashCode());
        sb2.append(", start");
        ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb2));
        this.LJI = apiKey;
        this.LJII = networkVO;
        this.LJIIIIZZ = error;
        synchronized (this.LIZIZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ECHybridChunkedDataProcessor#onError()@");
            sb3.append(hashCode());
            sb3.append(", currentDataListSize = ");
            sb3.append(this.LIZIZ.size());
            sb3.append(", currentCallbackListSize = ");
            sb3.append(this.LIZJ.size());
            ECMallLogUtil.LIZLLL(c588560Mvz2, StringBuilderCache.release(sb3));
            Iterator<InterfaceC583980Mob<T>> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(apiKey, error, networkVO);
            }
            this.LJ = true;
            this.LJFF = Boolean.FALSE;
        }
        Lazy lazy3 = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz3 = C588560Mvz.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ECHybridChunkedDataProcessor#onError()@");
        sb4.append(hashCode());
        sb4.append(", end");
        ECMallLogUtil.LIZLLL(c588560Mvz3, StringBuilderCache.release(sb4));
    }
}
