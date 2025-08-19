package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C360101Lg {

    @SerializedName("content_languages")
    public final List<Object> LIZ;

    @SerializedName("content_lang_dialog")
    public final C360001Lf LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C360101Lg)) {
            return false;
        }
        C360101Lg c360101Lg = (C360101Lg) obj;
        return Intrinsics.areEqual(this.LIZ, c360101Lg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c360101Lg.LIZIZ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C360001Lf c360001Lf = this.LIZIZ;
        return iHashCode + (c360001Lf != null ? c360001Lf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JourneyContentLanguageWrapper(content_languages=");
        sb.append(this.LIZ);
        sb.append(", content_lang_dialog=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C360101Lg(List<Object> list, C360001Lf c360001Lf) {
        this.LIZ = list;
        this.LIZIZ = c360001Lf;
    }
}
