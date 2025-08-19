package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.RetrofitHelper;
import java.lang.reflect.Method;

/* renamed from: X.12it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19875612it implements IRetrofit, InterfaceC1268470j0M {
    public final Retrofit LIZ;

    @Override // X.InterfaceC1268470j0M
    public final void LIZ(Method method) {
        RetrofitHelper.loadServiceMethod(this.LIZ, method);
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofit
    public final <T> T create(Class<T> cls) {
        return (T) this.LIZ.create(cls);
    }

    public C19875612it(C19875712iu c19875712iu) {
        this.LIZ = RetrofitFactory.createRetrofit(c19875712iu);
    }
}
