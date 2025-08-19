package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C387501Vu {

    @SerializedName("b_uid")
    public final long LIZ;

    @SerializedName("enter_conversation_ext")
    public final Map<String, String> LIZIZ;

    @SerializedName("ad_title")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C387501Vu) {
            return CheckNpe.checkEqual(((C387501Vu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("B2CSuggestQuestionRequest:%s,%s,%s", LIZ());
    }

    public C387501Vu() {
        this(0L, new LinkedHashMap(), "");
    }

    public C387501Vu(long j, Map<String, String> extra, String title) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = j;
        this.LIZIZ = extra;
        this.LIZJ = title;
    }
}
