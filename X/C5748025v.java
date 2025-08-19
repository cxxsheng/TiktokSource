package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.025v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5748025v {

    @SerializedName("cel")
    public final Map<String, String> LIZ;

    @SerializedName("need_params")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5748025v) {
            return CheckNpe.checkEqual(((C5748025v) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LabelRule:%s,%s", LIZJ());
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C5748025v() {
        this(MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C5748025v(Map<String, String> map, List<String> list) {
        this.LIZ = map;
        this.LIZIZ = list;
    }
}
