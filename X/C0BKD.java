package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0BKD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKD {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("word")
    public String LIZIZ;

    @SerializedName("words_type")
    public String LIZJ;

    @SerializedName("icon")
    public String LIZLLL;

    @SerializedName("source")
    public String LJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BKD) {
            return CheckNpe.checkEqual(((C0BKD) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenSearchGuessWord:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0BKD() {
        this("", "", "", "", "");
    }

    public final int LIZLLL() {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(this.LIZLLL);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public C0BKD(String id, String word, String _wordType, String _wordIcon, String _wordSource) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(_wordType, "_wordType");
        Intrinsics.checkNotNullParameter(_wordIcon, "_wordIcon");
        Intrinsics.checkNotNullParameter(_wordSource, "_wordSource");
        this.LIZ = id;
        this.LIZIZ = word;
        this.LIZJ = _wordType;
        this.LIZLLL = _wordIcon;
        this.LJ = _wordSource;
    }
}
