package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01JQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JQ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("guarantee_list")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01JQ) {
            return CheckNpe.checkEqual(((C01JQ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockRequestConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C01JQ() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01JQ(boolean z, List<String> guaranteeList) {
        Intrinsics.checkNotNullParameter(guaranteeList, "guaranteeList");
        this.LIZ = z;
        this.LIZIZ = guaranteeList;
    }
}
