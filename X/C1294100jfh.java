package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294100jfh implements XIRetrofit {
    public final IRetrofit LIZ;

    public C1294100jfh(IRetrofit retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        this.LIZ = retrofit;
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.XIRetrofit
    public final <T> T create(Class<T> service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return (T) this.LIZ.create(service);
    }
}
