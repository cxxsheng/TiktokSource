package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Eju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377230Eju {

    @SerializedName("table_name")
    public final String LIZ;

    @SerializedName("table_meta")
    public final String LIZIZ;

    @SerializedName("row_datas")
    public final List<JsonObject> LIZJ;

    @SerializedName("params")
    public final Map<String, Object> LIZLLL;

    public C377230Eju() {
        this(null, null, null, null);
    }

    public C377230Eju(String str, String str2, List<JsonObject> list, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = map;
    }
}
