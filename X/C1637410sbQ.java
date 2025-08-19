package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0sbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1637410sbQ<T> implements Callback<T> {
    public final /* synthetic */ Callback a;
    public final /* synthetic */ C1637400sbP b;

    public C1637410sbQ(C1637400sbP c1637400sbP, Callback callback) {
        this.b = c1637400sbP;
        this.a = callback;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call<T> call, final Throwable th) {
        this.b.a.execute(new Runnable() { // from class: X.0sbS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1637410sbQ c1637410sbQ = this.b;
                c1637410sbQ.a.onFailure(c1637410sbQ.b, th);
            }
        });
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call<T> call, final Response<T> response) {
        this.b.a.execute(new Runnable() { // from class: X.0sbR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.b.b.isCanceled()) {
                    C1637410sbQ c1637410sbQ = this.b;
                    c1637410sbQ.a.onFailure(c1637410sbQ.b, new IOException("Canceled"));
                } else {
                    C1637410sbQ c1637410sbQ2 = this.b;
                    c1637410sbQ2.a.onResponse(c1637410sbQ2.b, response);
                }
            }
        });
    }
}
