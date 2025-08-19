package com.bytedance.android.ecom.arch.slice.slices.template;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class TemplateNode {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("raw")
    public final SlcElement LIZIZ;

    @SerializedName("ref")
    public final String LIZJ;

    @SerializedName("url")
    public final String LIZLLL;

    @SerializedName("version")
    public final String LJ;

    @SerializedName("name")
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateNode) {
            return CheckNpe.checkEqual(((TemplateNode) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateNode:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final SlcElement LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String getName() {
        return this.LJFF;
    }

    public final String getType() {
        return this.LIZ;
    }

    public final String getUrl() {
        return this.LIZLLL;
    }

    public TemplateNode() {
        this(null, null, null, null, null, null);
    }

    public TemplateNode(String str, SlcElement slcElement, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = slcElement;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
