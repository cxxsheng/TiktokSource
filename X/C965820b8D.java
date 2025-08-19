package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965820b8D {

    @SerializedName("leading_word")
    public final C958970axA LIZ;

    @SerializedName("card_data")
    public final JsonObject LIZIZ;

    @SerializedName("raw_config")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965820b8D)) {
            return false;
        }
        C965820b8D c965820b8D = (C965820b8D) obj;
        return Intrinsics.areEqual(this.LIZ, c965820b8D.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965820b8D.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965820b8D.LIZJ);
    }

    public final int hashCode() {
        C958970axA c958970axA = this.LIZ;
        int iHashCode = (c958970axA == null ? 0 : c958970axA.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageDynamicData(leadingWord=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(", rawConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final C958970axA LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C965820b8D() {
        this(null, null, null);
    }

    public C965820b8D(C958970axA c958970axA, JsonObject jsonObject, String str) {
        this.LIZ = c958970axA;
        this.LIZIZ = jsonObject;
        this.LIZJ = str;
    }
}
