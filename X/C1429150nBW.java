package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429150nBW implements InterfaceC618002Ml {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Context LIZ;
    public final Uri LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final C1538380q1h LJ;
    public final Map<String, Object> LJFF;
    public final Map<String, IDataProvider<?>> LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC618002Ml
    public final Map<String, Object> getGlobalProps() {
        return (Map) this.LJII.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r1 == null) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    @Override // X.InterfaceC618002Ml
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.LJFF
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r9)
            if (r0 == 0) goto L10
            return r0
        L10:
            com.bytedance.android.annie.service.data.DataProviderService$ImitateRedisEngine r0 = com.bytedance.android.annie.service.data.DataProviderService.LJI
            kotlin.Pair r0 = X.C1428860nB3.LIZIZ(r9)
            r7 = 0
            if (r0 != 0) goto L1a
            return r7
        L1a:
            java.lang.Object r3 = r0.getFirst()
            java.lang.Object r2 = r0.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            java.util.Map<java.lang.String, com.bytedance.android.annie.api.data.subscribe.IDataProvider<?>> r0 = r8.LJI
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r3)
            com.bytedance.android.annie.api.data.subscribe.IDataProvider r1 = (com.bytedance.android.annie.api.data.subscribe.IDataProvider) r1
            if (r1 != 0) goto L48
            java.util.Map<java.lang.String, com.bytedance.android.annie.api.data.subscribe.IDataProvider<?>> r0 = X.C1428430nAM.LIZIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r3)
            com.bytedance.android.annie.api.data.subscribe.IDataProvider r0 = (com.bytedance.android.annie.api.data.subscribe.IDataProvider) r0
            if (r0 == 0) goto L47
            com.bytedance.android.annie.api.data.subscribe.IDataProvider r1 = r0.LJFF()
            java.util.Map<java.lang.String, com.bytedance.android.annie.api.data.subscribe.IDataProvider<?>> r0 = r8.LJI
            r0.put(r3, r1)
            if (r1 != 0) goto L48
        L47:
            return r7
        L48:
            com.google.gson.JsonElement r1 = r1.LIZ(r2)
            boolean r0 = r1 instanceof com.google.gson.JsonPrimitive
            if (r0 == 0) goto L97
            com.google.gson.JsonPrimitive r1 = (com.google.gson.JsonPrimitive) r1
            boolean r0 = r1.isString()
            if (r0 == 0) goto L64
            java.lang.String r1 = r1.getAsString()
        L5c:
            if (r1 == 0) goto Lad
            java.util.Map<java.lang.String, java.lang.Object> r0 = r8.LJFF
            r0.put(r9, r1)
            return r1
        L64:
            boolean r0 = r1.isNumber()
            if (r0 == 0) goto L88
            double r3 = r1.getAsDouble()
            double r0 = java.lang.Math.floor(r3)
            double r5 = r3 - r0
            r1 = 4457293557087583675(0x3ddb7cdfd9d7bdbb, double:1.0E-10)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L83
            long r0 = (long) r3
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L5c
        L83:
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            goto L5c
        L88:
            boolean r0 = r1.isBoolean()
            if (r0 == 0) goto Lad
            boolean r0 = r1.getAsBoolean()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            goto L5c
        L97:
            boolean r0 = r1 instanceof com.google.gson.JsonObject
            if (r0 == 0) goto La2
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            com.bytedance.android.annie.param.GsonMap r1 = com.bytedance.android.annie.param.UtilsKt.LJIIIIZZ(r1)
            goto L5c
        La2:
            boolean r0 = r1 instanceof com.google.gson.JsonArray
            if (r0 == 0) goto Lad
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.toList(r1)
            goto L5c
        Lad:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1429150nBW.LIZ(java.lang.String):java.lang.Object");
    }

    public C1429150nBW(Context context, Uri schema, String url, Long l) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = context;
        this.LIZIZ = schema;
        this.LIZJ = url;
        this.LIZLLL = l;
        this.LJ = null;
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 3));
    }
}
