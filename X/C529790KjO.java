package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529790KjO extends C02QB {

    @SerializedName("conversation_id")
    public String LIZJ;

    @SerializedName("brief")
    public C529880KjX LIZLLL;

    @SerializedName("sync_update_time")
    public HashMap<String, Long> LJ;

    @SerializedName("force_replace")
    public List<String> LJFF;

    @SerializedName("force_sync")
    public List<String> LJI;

    @SerializedName("sync_data")
    public C529480Kit LJII;

    public final C529880KjX LIZIZ() {
        return this.LIZLLL;
    }

    public final C529480Kit LIZJ() {
        return this.LJII;
    }

    public final HashMap<String, Long> LIZLLL() {
        return this.LJ;
    }

    public final void LJI(C529880KjX c529880KjX) {
        this.LIZLLL = c529880KjX;
    }

    public final void LJII(String str) {
        this.LIZJ = str;
    }

    public final void LJIIIIZZ(List<String> list) {
        this.LJFF = list;
    }

    public final void LJIIIZ(List<String> list) {
        this.LJI = list;
    }

    public final void LJIIJ(C529480Kit c529480Kit) {
        this.LJII = c529480Kit;
    }

    public final void LJIIJJI(HashMap<String, Long> map) {
        this.LJ = map;
    }

    public final boolean LJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<String> list = this.LJFF;
        if (list == null || !list.contains(type)) {
            return false;
        }
        return true;
    }

    public final boolean LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<String> list = this.LJI;
        if (list == null || !list.contains(type)) {
            return false;
        }
        return true;
    }
}
