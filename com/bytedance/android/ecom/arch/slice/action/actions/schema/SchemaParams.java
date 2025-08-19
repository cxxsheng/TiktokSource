package com.bytedance.android.ecom.arch.slice.action.actions.schema;

import X.C329280Col;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class SchemaParams {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("schema")
    public String LIZ;

    @SerializedName("btm_id")
    public final String LIZIZ;

    @SerializedName("btm_fields")
    public final C329280Col LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SchemaParams) {
            return CheckNpe.checkEqual(((SchemaParams) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchemaParams:%s,%s,%s", LIZJ());
    }

    public final C329280Col LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String getUrl() {
        return this.LIZ;
    }

    public SchemaParams() {
        this(null, null, null);
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public SchemaParams(String str, String str2, C329280Col c329280Col) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c329280Col;
    }
}
