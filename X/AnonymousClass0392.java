package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0392, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0392 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("page_disable_list")
    public final List<String> LIZIZ;

    @SerializedName("biz_disable_config")
    public final Map<String, List<String>> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0392) {
            return CheckNpe.checkEqual(((AnonymousClass0392) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMCrashReportSettings$Config:%s,%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LIZJ;
    }

    public AnonymousClass0392() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnonymousClass0392(boolean z, List<String> disablePages, Map<String, ? extends List<String>> pageBizDisable) {
        Intrinsics.checkNotNullParameter(disablePages, "disablePages");
        Intrinsics.checkNotNullParameter(pageBizDisable, "pageBizDisable");
        this.LIZ = z;
        this.LIZIZ = disablePages;
        this.LIZJ = pageBizDisable;
    }
}
