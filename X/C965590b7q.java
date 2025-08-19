package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965590b7q {

    @SerializedName("teen_species_baike_url")
    public final String LIZ;

    @SerializedName("teen_protect_eye_remind_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965590b7q)) {
            return false;
        }
        C965590b7q c965590b7q = (C965590b7q) obj;
        return Intrinsics.areEqual(this.LIZ, c965590b7q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965590b7q.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenFEUrlModel(teenSpeciesBaikeUrl=");
        sb.append(this.LIZ);
        sb.append(", teenProtectEyeRemindUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C965590b7q() {
        this("https://web.byteky.com/ky/web/h5/species-baike", "https://web.byteky.com/ky/web/h5/protect-eye-remind?enter_method=click_learn_more");
    }

    public C965590b7q(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
