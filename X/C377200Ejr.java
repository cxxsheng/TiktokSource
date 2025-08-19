package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.model.LocalizeNetRequestType;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ejr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C377200Ejr {

    @SerializedName("address_book_access")
    public int LIZ;

    @SerializedName("gps_access")
    public int LIZIZ;

    @SerializedName("params")
    public final Map<String, Object> LIZJ = new LinkedHashMap();

    public final Map<String, Object> LIZLLL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("address_book_access", Integer.valueOf(this.LIZ)), TuplesKt.to("gps_access", Integer.valueOf(this.LIZIZ)), TuplesKt.to("params", this.LIZJ));
    }

    public final void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZJ.put(key, value);
    }

    public final void LIZIZ(String table, LocalizeNetRequestType type) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = OutAbilityKt.LIZ().LJI();
        this.LIZIZ = OutAbilityKt.LIZ().getLocationPermissionParam();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OutAbilityKt.LIZ().LIZLLL(type, linkedHashMap);
        ILocalizeTableDefineService iLocalizeTableDefineServiceLIZ = TableConfigHelper.LIZ(table);
        if (iLocalizeTableDefineServiceLIZ != null) {
            iLocalizeTableDefineServiceLIZ.LIZLLL(type, linkedHashMap);
        }
        this.LIZJ.putAll(linkedHashMap);
    }

    public final void LIZJ(List<String> tables, LocalizeNetRequestType type) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = OutAbilityKt.LIZ().LJI();
        this.LIZIZ = OutAbilityKt.LIZ().getLocationPermissionParam();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        OutAbilityKt.LIZ().LIZLLL(type, linkedHashMap);
        Iterator<T> it = tables.iterator();
        while (it.hasNext()) {
            ILocalizeTableDefineService iLocalizeTableDefineServiceLIZ = TableConfigHelper.LIZ((String) it.next());
            if (iLocalizeTableDefineServiceLIZ != null) {
                iLocalizeTableDefineServiceLIZ.LIZLLL(type, linkedHashMap);
            }
        }
        this.LIZJ.putAll(linkedHashMap);
    }
}
