package com.bytedance.android.ecom.arch.slice.render;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class SlcTemplateConfig {

    @SerializedName("disable_scale")
    public final boolean LIZ;

    @SerializedName("version")
    public final Integer LIZIZ;

    @SerializedName("custom_scale_key")
    public final String LIZJ;

    @SerializedName("disable_adapt_screen")
    public final boolean LIZLLL;

    @SerializedName("enable_filter_display_none")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcTemplateConfig) {
            return CheckNpe.checkEqual(((SlcTemplateConfig) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcTemplateConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public SlcTemplateConfig() {
        this(false, null, null, false, false);
    }

    public SlcTemplateConfig(boolean z, Integer num, String str, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
