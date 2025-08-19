package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608702Iw<T> {
    public final Function1<Aweme, T> LIZ;
    public final HashMap<String, Function1<Aweme, T>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608702Iw)) {
            return false;
        }
        C608702Iw c608702Iw = (C608702Iw) obj;
        return Intrinsics.areEqual(this.LIZ, c608702Iw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608702Iw.LIZIZ);
    }

    public final int hashCode() {
        Function1<Aweme, T> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        HashMap<String, Function1<Aweme, T>> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionModelTransformerConfig(defaultTransformer=");
        sb.append(this.LIZ);
        sb.append(", sectionModelTransformers=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C608702Iw() {
        this(null, null);
    }

    public final Function1<Aweme, T> LIZ(String cardType) {
        Function1<Aweme, T> function1;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        HashMap<String, Function1<Aweme, T>> map = this.LIZIZ;
        if (map == null || (function1 = map.get(cardType)) == null) {
            return this.LIZ;
        }
        return function1;
    }

    public C608702Iw(HashMap map, Function1 function1) {
        this.LIZ = function1;
        this.LIZIZ = map;
    }
}
