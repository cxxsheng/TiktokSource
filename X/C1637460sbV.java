package X;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;

/* renamed from: X.0sbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637460sbV extends AbstractC1637480sbX {
    public static final C1637460sbV LIZ = new C1637460sbV();

    @Override // X.AbstractC1637480sbX
    public final InterfaceC1637510sba LIZ(Type type, Annotation[] annotationArr) {
        if (C19882112jw.LJFF(type) != CompletableFuture.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            final Type typeLJ = C19882112jw.LJ(0, (ParameterizedType) type);
            if (C19882112jw.LJFF(typeLJ) != Response.class) {
                return new InterfaceC1637510sba<R, CompletableFuture<R>>(typeLJ) { // from class: X.0sbK
                    public final Type LIZ;

                    @Override // X.InterfaceC1637510sba
                    public final Type responseType() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = typeLJ;
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.0sbN, java.lang.Object] */
                    @Override // X.InterfaceC1637510sba
                    public final Object LIZ(final C19881312jo c19881312jo) {
                        final ?? r1 = new CompletableFuture<Object>() { // from class: X.0sbN
                            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
                            public final boolean cancel(boolean z) {
                                if (z) {
                                    c19881312jo.cancel();
                                }
                                return super.cancel(z);
                            }
                        };
                        c19881312jo.enqueue(new Callback<Object>() { // from class: X.0sbI
                            @Override // retrofit2.Callback
                            public final void onFailure(Call<Object> call, Throwable th) {
                                r1.completeExceptionally(th);
                            }

                            @Override // retrofit2.Callback
                            public final void onResponse(Call<Object> call, Response<Object> response) {
                                if (response.LIZ.isSuccessful()) {
                                    r1.complete(response.LIZIZ);
                                } else {
                                    r1.completeExceptionally(new HttpException(response));
                                }
                            }
                        });
                        return r1;
                    }
                };
            }
            if (typeLJ instanceof ParameterizedType) {
                final Type typeLJ2 = C19882112jw.LJ(0, (ParameterizedType) typeLJ);
                return new InterfaceC1637510sba<R, CompletableFuture<Response<R>>>(typeLJ2) { // from class: X.0sbL
                    public final Type LIZ;

                    @Override // X.InterfaceC1637510sba
                    public final Type responseType() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = typeLJ2;
                    }

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.0sbM, java.lang.Object] */
                    @Override // X.InterfaceC1637510sba
                    public final Object LIZ(final C19881312jo c19881312jo) {
                        final ?? r1 = new CompletableFuture<Response<Object>>() { // from class: X.0sbM
                            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
                            public final boolean cancel(boolean z) {
                                if (z) {
                                    c19881312jo.cancel();
                                }
                                return super.cancel(z);
                            }
                        };
                        c19881312jo.enqueue(new Callback<Object>() { // from class: X.0sbJ
                            @Override // retrofit2.Callback
                            public final void onFailure(Call<Object> call, Throwable th) {
                                r1.completeExceptionally(th);
                            }

                            @Override // retrofit2.Callback
                            public final void onResponse(Call<Object> call, Response<Object> response) {
                                r1.complete(response);
                            }
                        });
                        return r1;
                    }
                };
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
