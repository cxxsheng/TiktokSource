package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244510Am {

    @SerializedName("header_type")
    public final Integer LIZ;

    @SerializedName("header_data")
    public final InterfaceC19245210At LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19244510Am)) {
            return false;
        }
        C19244510Am c19244510Am = (C19244510Am) obj;
        return Intrinsics.areEqual(this.LIZ, c19244510Am.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19244510Am.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        InterfaceC19245210At interfaceC19245210At = this.LIZIZ;
        return iHashCode + (interfaceC19245210At != null ? interfaceC19245210At.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionHeader(headerType=");
        sb.append(this.LIZ);
        sb.append(", headerData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC19245210At LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C19244510Am() {
        this(null, null);
    }

    public C19244510Am(Integer num, InterfaceC19245210At interfaceC19245210At) {
        this.LIZ = num;
        this.LIZIZ = interfaceC19245210At;
    }
}
