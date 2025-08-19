package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608202Ir {

    @SerializedName("life_service_icon")
    public final UrlStruct LIZ;

    @SerializedName("schema_url")
    public final String LIZIZ;

    @SerializedName("life_service_title")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608202Ir)) {
            return false;
        }
        C608202Ir c608202Ir = (C608202Ir) obj;
        return Intrinsics.areEqual(this.LIZ, c608202Ir.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608202Ir.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c608202Ir.LIZJ);
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeServiceEntryStruct(icon=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C608202Ir() {
        this(null, "", "");
    }

    public C608202Ir(UrlStruct urlStruct, String str, String str2) {
        this.LIZ = urlStruct;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
