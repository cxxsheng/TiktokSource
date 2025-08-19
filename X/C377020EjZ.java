package X;

import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377020EjZ {
    public String LIZ = "";
    public String LIZIZ = "";
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public long LJI;

    public final void LIZ() {
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", this.LIZ), TuplesKt.to("request_count", Integer.valueOf(this.LIZLLL)), TuplesKt.to("has_full_sync", Integer.valueOf(this.LJFF ? 1 : 0)), TuplesKt.to("duration", Long.valueOf(this.LJI)));
        if (Intrinsics.areEqual(this.LIZ, "sync_plan")) {
            mapMutableMapOf.put("table_count", Integer.valueOf(this.LIZJ));
        } else {
            mapMutableMapOf.put("table", this.LIZIZ);
            mapMutableMapOf.put("row_count", Integer.valueOf(this.LJ));
        }
        OutAbilityKt.LIZ().LIZJ("uc_data_sync_monitor", mapMutableMapOf);
    }
}
