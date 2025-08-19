package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Wf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832920Wf9 {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("tokens")
    public final List<String> LIZJ;

    @SerializedName("pages")
    public final List<String> LIZLLL;

    @SerializedName("permissions")
    public final List<String> LJ;

    @SerializedName("hints")
    public final Map<String, String> LJFF;

    @SerializedName("parent")
    public final String LJI;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C832920Wf9) {
            return CheckNpe.checkEqual(((C832920Wf9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionKeeperManager$Config$Scene:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final Map<String, String> LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final List<String> LJI() {
        return this.LIZJ;
    }

    public C832920Wf9() {
        this("", "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null);
    }

    public C832920Wf9(String str, String str2, List<String> list, List<String> list2, List<String> list3, Map<String, String> map, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = map;
        this.LJI = str3;
    }
}
