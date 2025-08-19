package com.bytedance.android.ecom.arch.slice.render.bindinfo;

import X.C0CS8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class SlcBindForConfig {
    public static final C0CS8 LJFF = new Object() { // from class: X.0CS8
    };

    @SerializedName("index")
    public final String LIZ;

    @SerializedName("item")
    public final String LIZIZ;

    @SerializedName("items")
    public final String LIZJ;

    @SerializedName("start")
    public final String LIZLLL;

    @SerializedName("end")
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcBindForConfig) {
            return CheckNpe.checkEqual(((SlcBindForConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcBindForConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public SlcBindForConfig(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
