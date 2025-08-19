package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0plv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528600plv {
    public final String LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForestPreloadKey(url='");
        sb.append(this.LIZ);
        sb.append("', key='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1528600plv(String str) {
        int iIndexOf$default;
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        if (GeckoXAdapter.Companion.canParsed(url) && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) url, "?", 0, false, 6, (Object) null)) != -1) {
            url = url.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(url, "substring(...)");
        }
        this.LIZIZ = url;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1528600plv.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.bullet.forest.ForestPreloadKey");
        if (Intrinsics.areEqual(this.LIZIZ, ((C1528600plv) obj).LIZIZ)) {
            return true;
        }
        return false;
    }
}
