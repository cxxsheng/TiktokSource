package X;

import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180121ADv<Item, Response, RequestParam> {
    public final ListCache<Item> LIZ;
    public final ListCache<Item> LIZIZ;
    public final C2180131ADw<Response, RequestParam> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2180121ADv)) {
            return false;
        }
        C2180121ADv c2180121ADv = (C2180121ADv) obj;
        if (!Intrinsics.areEqual(this.LIZ, c2180121ADv.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c2180121ADv.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c2180121ADv.LIZJ)) {
            return false;
        }
        c2180121ADv.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listCache: ");
        sb.append(this.LIZ);
        sb.append("   uiListCache: ");
        sb.append(this.LIZIZ);
        sb.append("   dataSourceInfo: ");
        sb.append(this.LIZJ);
        sb.append("   subDataSourceInfo: ");
        sb.append((Object) null);
        return StringBuilderCache.release(sb);
    }

    public C2180121ADv(ListCache listCache, ListCache uiListCache, C2180131ADw dataSourceInfo) {
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        Intrinsics.checkNotNullParameter(uiListCache, "uiListCache");
        Intrinsics.checkNotNullParameter(dataSourceInfo, "dataSourceInfo");
        this.LIZ = listCache;
        this.LIZIZ = uiListCache;
        this.LIZJ = dataSourceInfo;
    }
}
