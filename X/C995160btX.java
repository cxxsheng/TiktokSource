package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995160btX extends C995320btn {

    @SerializedName("nearby_dialog_open_session_id")
    public final String LIZIZ;

    @SerializedName("action")
    public final String LIZJ;

    @SerializedName("style")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C995160btX)) {
            return false;
        }
        C995160btX c995160btX = (C995160btX) obj;
        return Intrinsics.areEqual(this.LIZIZ, c995160btX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c995160btX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c995160btX.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonDialogImpressionModel(sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C995160btX() {
        this(null, null, null);
    }

    public C995160btX(String str, String str2, String str3) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
