package com.bytedance.android.ec.hybrid.card.cache.view;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CreateKitViewCacheParams {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<Object> LIZLLL;
    public final boolean LJ;
    public final Long LJFF;
    public final int LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public CreateKitViewCacheParams() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateKitViewCacheParams)) {
            return false;
        }
        CreateKitViewCacheParams createKitViewCacheParams = (CreateKitViewCacheParams) obj;
        return Intrinsics.areEqual(this.LIZ, createKitViewCacheParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, createKitViewCacheParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, createKitViewCacheParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, createKitViewCacheParams.LIZLLL) && this.LJ == createKitViewCacheParams.LJ && Intrinsics.areEqual(this.LJFF, createKitViewCacheParams.LJFF) && this.LJI == createKitViewCacheParams.LJI && this.LJII == createKitViewCacheParams.LJII && Intrinsics.areEqual(this.LJIIIIZZ, createKitViewCacheParams.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, createKitViewCacheParams.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Long l = this.LJFF;
        int iHashCode3 = (((((((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str2 = this.LJIIIZ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateKitViewCacheParams(context=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", initData=");
        sb.append(this.LIZJ);
        sb.append(", behaviors=");
        sb.append(this.LIZLLL);
        sb.append(", enableSyncFlush=");
        sb.append(this.LJ);
        sb.append(", timeoutThreshold=");
        sb.append(this.LJFF);
        sb.append(", schemaType=");
        sb.append(this.LJI);
        sb.append(", enableCommonMonitor=");
        sb.append(this.LJII);
        sb.append(", pageName=");
        sb.append(this.LJIIIIZZ);
        sb.append(", sceneId=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CreateKitViewCacheParams(Context context, String schema, String str, List behaviors, boolean z, Long l, int i, boolean z2, String pageName, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i2 & 16) != 0 ? false : z;
        l = (i2 & 32) != 0 ? null : l;
        i = (i2 & 64) != 0 ? 0 : i;
        z2 = (i2 & 128) != 0 ? false : z2;
        str2 = (i2 & 512) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = context;
        this.LIZIZ = schema;
        this.LIZJ = str;
        this.LIZLLL = behaviors;
        this.LJ = z;
        this.LJFF = l;
        this.LJI = i;
        this.LJII = z2;
        this.LJIIIIZZ = pageName;
        this.LJIIIZ = str2;
    }
}
