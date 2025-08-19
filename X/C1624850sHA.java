package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.0sHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1624850sHA<T> implements Observer<T> {
    public final String a;
    public final LiveTracingMonitor.EventModule b;
    public final Observer<T> c;
    public long d;
    public Map<String, String> e;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Observer<T> observer = this.c;
        if (observer != null) {
            observer.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.d = System.currentTimeMillis();
        Observer<T> observer = this.c;
        if (observer != null) {
            observer.onSubscribe(disposable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.d;
        if (j > 0) {
            C1624730sGy c1624730sGy = new C1624730sGy();
            if (t2 instanceof C1430760nE7) {
                C1430760nE7 c1430760nE7 = (C1430760nE7) t2;
                c1624730sGy.LIZIZ = c1430760nE7.logId;
                c1624730sGy.LIZ = c1430760nE7.statusCode;
                RequestError requestError = c1430760nE7.error;
                if (requestError != null) {
                    c1624730sGy.LIZJ = requestError.message;
                }
            }
            C944720aaB c944720aaB = new C944720aaB(this.a, this.b);
            c944720aaB.LJIIIZ(jCurrentTimeMillis - j);
            c944720aaB.LJIILIIL(c1624730sGy.LIZ);
            c944720aaB.LJIIIIZZ(c1624730sGy.LIZJ, "status_msg");
            c944720aaB.LJIIIIZZ(c1624730sGy.LIZIZ, "log_id");
            c944720aaB.LJIIIIZZ(Integer.valueOf(c1624730sGy.LIZ), "status_code");
            c944720aaB.LJIIIIZZ(Long.valueOf(jCurrentTimeMillis - this.d), "duration");
            Map<String, String> map = this.e;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        c944720aaB.LJIIIIZZ(entry.getValue(), entry.getKey());
                    }
                }
            }
            c944720aaB.LIZ().LIZ();
        }
        Observer<T> observer = this.c;
        if (observer != null) {
            observer.onNext(t2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        C1624730sGy c1624730sGy = new C1624730sGy();
        c1624730sGy.LIZ = -1;
        if (th instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            c1624730sGy.LIZ = customApiServerException.getErrorCode();
            c1624730sGy.LIZIZ = customApiServerException.getXTtLogId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CustomApiServerException(");
            sb.append(customApiServerException.getErrorMsg());
            sb.append(")");
            c1624730sGy.LIZJ = StringBuilderCache.release(sb);
        } else if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ApiServerException(");
            sb2.append(apiServerException.getErrorMsg());
            sb2.append(")");
            c1624730sGy.LIZJ = StringBuilderCache.release(sb2);
            c1624730sGy.LIZ = apiServerException.getErrorCode();
        } else if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            c1624730sGy.LIZ = apiException.getErrorCode();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ApiException(");
            sb3.append(apiException.getMessage());
            sb3.append(")");
            c1624730sGy.LIZJ = StringBuilderCache.release(sb3);
        } else if (th instanceof IOException) {
            c1624730sGy.LIZ = 103;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IOException(");
            sb4.append(th.getMessage());
            sb4.append(")");
            c1624730sGy.LIZJ = StringBuilderCache.release(sb4);
        } else if (th != null) {
            c1624730sGy.LIZJ = th.getMessage();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.d;
        if (j > 0) {
            C944720aaB c944720aaB = new C944720aaB(this.a, this.b);
            c944720aaB.LJIIIZ(jCurrentTimeMillis - j);
            c944720aaB.LJIILIIL(c1624730sGy.LIZ);
            c944720aaB.LJIIIIZZ(c1624730sGy.LIZJ, "status_msg");
            c944720aaB.LJIIIIZZ(c1624730sGy.LIZIZ, "log_id");
            c944720aaB.LJIIIIZZ(Integer.valueOf(c1624730sGy.LIZ), "status_code");
            c944720aaB.LJIIIIZZ(Long.valueOf(jCurrentTimeMillis - this.d), "duration");
            Map<String, String> map = this.e;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        c944720aaB.LJIIIIZZ(entry.getValue(), entry.getKey());
                    }
                }
            }
            c944720aaB.LIZ().LIZ();
        }
        Observer<T> observer = this.c;
        if (observer != null) {
            observer.onError(th);
        }
    }

    public C1624850sHA(String str, LiveTracingMonitor.EventModule eventModule) {
        this.a = str;
        this.b = eventModule;
    }

    public C1624850sHA(String str, LiveTracingMonitor.EventModule eventModule, C07SD c07sd) {
        this.a = str;
        this.b = eventModule;
        this.c = c07sd;
    }
}
