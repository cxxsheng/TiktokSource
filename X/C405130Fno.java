package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405130Fno {

    @SerializedName("lynx_url")
    public final String LIZ;

    @SerializedName("setting_keys")
    public final List<C434301fm> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C405130Fno)) {
            return false;
        }
        C405130Fno c405130Fno = (C405130Fno) obj;
        return Intrinsics.areEqual(this.LIZ, c405130Fno.LIZ) && Intrinsics.areEqual(this.LIZIZ, c405130Fno.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C434301fm> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromoteLynxConfig(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", settingKeys=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C434301fm> LIZIZ() {
        return this.LIZIZ;
    }

    public C405130Fno() {
        this(null, new ArrayList());
    }

    public C405130Fno(String str, List<C434301fm> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
