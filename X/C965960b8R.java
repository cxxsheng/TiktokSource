package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965960b8R {

    @SerializedName("nid")
    public final Long LIZ;

    @SerializedName("template_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965960b8R)) {
            return false;
        }
        C965960b8R c965960b8R = (C965960b8R) obj;
        return Intrinsics.areEqual(this.LIZ, c965960b8R.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965960b8R.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptionNotice(noticeId=");
        sb.append(this.LIZ);
        sb.append(", templateId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C965960b8R() {
        this(null, null);
    }

    public C965960b8R(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
