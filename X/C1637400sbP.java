package X;

import java.util.concurrent.Executor;
import okhttp3.Request;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: X.0sbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637400sbP<T> implements Call<T> {
    public final Executor a;
    public final Call<T> b;

    @Override // retrofit2.Call
    public final void cancel() {
        this.b.cancel();
    }

    @Override // retrofit2.Call
    public final Response<T> execute() {
        return this.b.execute();
    }

    @Override // retrofit2.Call
    public final boolean isCanceled() {
        return this.b.isCanceled();
    }

    @Override // retrofit2.Call
    public final Request request() {
        return this.b.request();
    }

    @Override // retrofit2.Call
    public final Call<T> clone() {
        return new C1637400sbP(this.a, this.b.clone());
    }

    @Override // retrofit2.Call
    public final void enqueue(Callback<T> callback) {
        C19882112jw.LIZ(callback, "callback == null");
        this.b.enqueue(new C1637410sbQ(this, callback));
    }

    public C1637400sbP(Executor executor, Call<T> call) {
        this.a = executor;
        this.b = call;
    }
}
