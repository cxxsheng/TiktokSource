package X;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321430Cc6 {

    @SerializedName("raw")
    public final SlcElement LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C321430Cc6) && Intrinsics.areEqual(this.LIZ, ((C321430Cc6) obj).LIZ);
    }

    public final int hashCode() {
        SlcElement slcElement = this.LIZ;
        if (slcElement == null) {
            return 0;
        }
        return slcElement.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SliceTemplateWrapper(raw=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SlcElement LIZ() {
        return this.LIZ;
    }

    public C321430Cc6() {
        this(null);
    }

    public C321430Cc6(SlcElement slcElement) {
        this.LIZ = slcElement;
    }
}
