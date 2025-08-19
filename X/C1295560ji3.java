package X;

import com.bytedance.android.annie.depend.IRetrofit;
import com.bytedance.retrofit2.Retrofit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ji3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295560ji3 implements IRetrofit {
    public final Retrofit LIZ;

    public C1295560ji3(Retrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        this.LIZ = retrofit;
    }

    @Override // com.bytedance.android.annie.depend.IRetrofit
    public final <T> T create(Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return (T) this.LIZ.create(service);
    }
}
