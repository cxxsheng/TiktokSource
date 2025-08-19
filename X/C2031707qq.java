package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2031707qq {

    @SerializedName("button_list")
    public final List<String> LIZ;

    @SerializedName("highlight_btn")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2031707qq)) {
            return false;
        }
        C2031707qq c2031707qq = (C2031707qq) obj;
        return Intrinsics.areEqual(this.LIZ, c2031707qq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2031707qq.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarBottomBtnConfig(btnList=");
        sb.append(this.LIZ);
        sb.append(", highlightBtn=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C2031707qq() {
        this(new ArrayList(), "");
    }

    public final boolean LIZJ() {
        if (this.LIZ != null) {
            return !r0.isEmpty();
        }
        return false;
    }

    public C2031707qq(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
