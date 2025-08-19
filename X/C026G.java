package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.026G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026G {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("scene_flag")
    public int LIZIZ = NitaOptAB.OPEN_ALL;

    @SerializedName("anchor_scene_flag")
    public int LIZJ = NitaOptAB.OPEN_ALL;

    @SerializedName("timeout")
    public long LIZLLL = 100;

    @SerializedName("is_force")
    public boolean LJ = true;

    @SerializedName("config")
    public Map<String, C546801xv> LJFF = MapsKt__MapsKt.emptyMap();

    @SerializedName("anchor_config")
    public Map<String, C546801xv> LJI = MapsKt__MapsKt.emptyMap();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final String toString() {
        String str = "LinkWindowDegradeStrategy{config=" + this.LJFF + ",enable=" + this.LIZ + "}";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final boolean LJFF(int i, boolean z) {
        Map<String, C546801xv> map;
        if (this.LIZ) {
            if (z) {
                map = this.LJI;
            } else {
                map = this.LJFF;
            }
            if (map != null && map.get(String.valueOf(i)) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI(int i, boolean z) {
        if (!this.LIZ) {
            return false;
        }
        if (z) {
            if ((this.LIZJ & i) != i) {
                return false;
            }
        } else if ((this.LIZIZ & i) != i) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL(int i, String page, boolean z) {
        Map<String, C546801xv> map;
        C546801xv c546801xv;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!LJFF(i, z)) {
            return false;
        }
        if (z) {
            map = this.LJI;
        } else {
            map = this.LJFF;
        }
        if (map == null || (c546801xv = map.get(String.valueOf(i))) == null || !c546801xv.LIZ(page)) {
            return false;
        }
        return true;
    }

    public final boolean LJ(int i, String page, boolean z) {
        Map<String, C546801xv> map;
        C546801xv c546801xv;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!LJFF(i, z)) {
            return false;
        }
        if (z) {
            map = this.LJI;
        } else {
            map = this.LJFF;
        }
        if (map == null || (c546801xv = map.get(String.valueOf(i))) == null || !c546801xv.LIZIZ(page)) {
            return false;
        }
        return true;
    }
}
