package X;

import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19875712iu implements IBuilder {
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Object LIZLLL;
    public int LJ;
    public Gson LJFF;
    public List<Interceptor> LJI = new ArrayList();
    public List<Converter.Factory> LJII = null;
    public final List<CallAdapter.Factory> LJIIIIZZ = RetrofitFactory.allCommonCallAdapters();
    public final NetworkPartnerGroup LJIIIZ = new NetworkPartnerGroup();
    public ICacheServer LJIIJ = null;

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder skipCommonBusiness() {
        this.LIZJ = true;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final NetworkPartnerGroup getPartnerGroup() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IRetrofit build() {
        if (this.LJII == null) {
            this.LJII = RetrofitFactory.allCommonConvertFactories(this.LJFF);
        }
        return new C19875612it(this);
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1 : 0)) * 31) + (this.LIZJ ? 1 : 0);
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder cacheServer(ICacheServer iCacheServer) {
        this.LJIIJ = iCacheServer;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder customGson(Gson gson) {
        this.LJFF = gson;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder setCommonExtraInfo(Object obj) {
        this.LIZLLL = obj;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder setInterceptors(List<Interceptor> list) {
        this.LJI = list;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder useOkHttp(boolean z) {
        this.LIZIZ = z;
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder addCallAdapterFactory(CallAdapter.Factory factory) {
        this.LJIIIIZZ.add(factory);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder addInterceptor(Interceptor interceptor) {
        this.LJI.add(interceptor);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder addInterceptors(List<Interceptor> list) {
        this.LJI.addAll(list);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder addPreferCallAdapterFactory(CallAdapter.Factory factory) {
        this.LJIIIIZZ.add(0, factory);
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder needCommonParams(boolean z) {
        if (!z) {
            this.LIZJ = true;
        }
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder needInterceptor(boolean z) {
        if (!z) {
            this.LIZJ = true;
        }
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder retry(int i) {
        if (i > 0) {
            this.LJ = i;
        }
        return this;
    }

    public C19875712iu(String str) {
        this.LIZ = str;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IBuilder
    public final IBuilder addConverterFactory(Converter.Factory factory) {
        if (this.LJII == null) {
            this.LJII = RetrofitFactory.allCommonConvertFactories(this.LJFF);
        }
        this.LJII.add(0, factory);
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19875712iu.class != obj.getClass()) {
            return false;
        }
        C19875712iu c19875712iu = (C19875712iu) obj;
        if (this.LIZIZ != c19875712iu.LIZIZ || this.LIZJ != c19875712iu.LIZJ) {
            return false;
        }
        return this.LIZ.equals(c19875712iu.LIZ);
    }
}
