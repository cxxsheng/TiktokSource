package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;

/* renamed from: X.12Ri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19797912Ri implements IRetrofit {
    public static final C19797912Ri LIZIZ = new C19797912Ri();
    public final /* synthetic */ IRetrofit LIZ = RetrofitFactoryExtKt.createRetrofitBuilder("https://vassets-backend.douyin.com/").build();

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofit
    public final <T> T create(Class<T> cls) {
        return (T) this.LIZ.create(cls);
    }
}
