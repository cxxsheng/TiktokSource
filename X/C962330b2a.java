package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962330b2a {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("additional_type")
    public final int LIZ;

    @SerializedName("additional_model")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962330b2a)) {
            return false;
        }
        C962330b2a c962330b2a = (C962330b2a) obj;
        return this.LIZ == c962330b2a.LIZ && Intrinsics.areEqual(this.LIZIZ, c962330b2a.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdditionalDescription(additionalType=");
        sb.append(this.LIZ);
        sb.append(", additionalModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C962330b2a() {
        this(0, null);
    }

    public C962330b2a(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
