package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ctB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033380ctB {

    @SerializedName("ent_anchor_suffix")
    public final String LIZ;

    @SerializedName("ent_comment_anchor_text")
    public final C625602Pj LIZIZ;

    @SerializedName("type_text")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1033380ctB) {
            return CheckNpe.checkEqual(((C1033380ctB) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YSZExtraData:%s,%s,%s", LIZIZ());
    }

    public final C625602Pj LIZ() {
        return this.LIZIZ;
    }

    public C1033380ctB(String ent_anchor_suffix, C625602Pj ent_comment_anchor_text, String type_text) {
        Intrinsics.checkNotNullParameter(ent_anchor_suffix, "ent_anchor_suffix");
        Intrinsics.checkNotNullParameter(ent_comment_anchor_text, "ent_comment_anchor_text");
        Intrinsics.checkNotNullParameter(type_text, "type_text");
        this.LIZ = ent_anchor_suffix;
        this.LIZIZ = ent_comment_anchor_text;
        this.LIZJ = type_text;
    }
}
