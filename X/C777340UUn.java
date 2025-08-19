package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777340UUn {

    @SerializedName("search_id")
    public final String LIZ;

    @SerializedName("doc_id")
    public final String LIZIZ;

    @SerializedName("doc_type")
    public final Integer LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowActionData(search_id=");
        sb.append(this.LIZ);
        sb.append(", doc_id=");
        sb.append(this.LIZIZ);
        sb.append(", doc_type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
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
        if (!Intrinsics.areEqual(C777340UUn.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.utils.actionrecord.ShowActionData");
        C777340UUn c777340UUn = (C777340UUn) obj;
        if (Intrinsics.areEqual(this.LIZ, c777340UUn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777340UUn.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C777340UUn(String search_id, String doc_id, Integer num) {
        Intrinsics.checkNotNullParameter(search_id, "search_id");
        Intrinsics.checkNotNullParameter(doc_id, "doc_id");
        this.LIZ = search_id;
        this.LIZIZ = doc_id;
        this.LIZJ = num;
    }
}
