package com.bytedance.android.anniex.web.model;

import android.net.Uri;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXWebModel implements IServiceToken {
    public final String a;
    public final String b;
    public final Uri c;
    public final String d;
    public final boolean e;
    public final Map<String, Object> f;
    public final Map<String, Object> g;
    public final SchemaModelUnion h;
    public final String i;
    public final boolean j;
    public final Lazy k;
    public final BulletContext l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5282m;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnieXWebModel)) {
            return false;
        }
        AnnieXWebModel annieXWebModel = (AnnieXWebModel) obj;
        return Intrinsics.areEqual(this.a, annieXWebModel.a) && Intrinsics.areEqual(this.b, annieXWebModel.b) && Intrinsics.areEqual(this.c, annieXWebModel.c) && Intrinsics.areEqual(this.d, annieXWebModel.d) && this.e == annieXWebModel.e && Intrinsics.areEqual(this.f, annieXWebModel.f) && Intrinsics.areEqual(this.g, annieXWebModel.g) && Intrinsics.areEqual(this.h, annieXWebModel.h) && Intrinsics.areEqual(this.i, annieXWebModel.i) && this.j == annieXWebModel.j;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + (this.e ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.f;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.g;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        SchemaModelUnion schemaModelUnion = this.h;
        return ((((iHashCode3 + (schemaModelUnion != null ? schemaModelUnion.hashCode() : 0)) * 31) + this.i.hashCode()) * 31) + (this.j ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieXWebModel(businessId=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", originalUri=");
        sb.append(this.c);
        sb.append(", sessionId=");
        sb.append(this.d);
        sb.append(", enablePIA=");
        sb.append(this.e);
        sb.append(", injectData=");
        sb.append(this.f);
        sb.append(", globalProps=");
        sb.append(this.g);
        sb.append(", schemaModelUnion=");
        sb.append(this.h);
        sb.append(", enterFrom=");
        sb.append(this.i);
        sb.append(", needSccDelegate=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final String getBid() {
        return this.a;
    }

    public final Map<String, Object> getGlobalProps() {
        return this.g;
    }

    public final Map<String, Object> getInjectData() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final Map<Class<?>, Object> getAllDependency() {
        return IServiceToken.DefaultImpls.getAllDependency(this);
    }

    public final Map<String, String> LIZ() {
        return (Map) this.k.getValue();
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final IServiceContext getServiceContext() {
        return (IServiceContext) this.f5282m.getValue();
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final <T> T getDependency(Class<T> cls) {
        return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public final <T extends IBulletService> T getService(Class<T> cls) {
        return (T) IServiceToken.DefaultImpls.getService(this, cls);
    }

    public AnnieXWebModel(String businessId, String url, Uri originalUri, String sessionId, boolean z, Map<String, Object> map, Map<String, Object> map2, SchemaModelUnion schemaModelUnion, String enterFrom, boolean z2) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originalUri, "originalUri");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = businessId;
        this.b = url;
        this.c = originalUri;
        this.d = sessionId;
        this.e = z;
        this.f = map;
        this.g = map2;
        this.h = schemaModelUnion;
        this.i = enterFrom;
        this.j = z2;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(2));
        BulletContext bulletContext = new BulletContext(sessionId);
        bulletContext.setBid(businessId);
        bulletContext.setSimpleCard(true);
        this.l = bulletContext;
        this.f5282m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS329S0000000_31.get$arr$(55));
    }
}
