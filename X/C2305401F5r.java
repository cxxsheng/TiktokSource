package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.1F5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305401F5r {
    public int LIZ;
    public int LJII;
    public int LJIIIZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public final JSONArray LJIIIIZZ = new JSONArray();
    public final String LJIIJ = "RTS";
    public String LJIIJJI = "";

    public final String LIZ() {
        Integer numValueOf = Integer.valueOf(this.LIZ);
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        String str3 = this.LIZLLL;
        String str4 = this.LJ;
        String str5 = this.LJFF;
        String str6 = this.LJI;
        String str7 = this.LJIIJ;
        Integer numValueOf2 = Integer.valueOf(this.LJII);
        JSONArray jsonArray = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        String string = jsonArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
        return O.C("{\"status_code\": ", numValueOf, ",\"origin_schema\": \"", str, "\",\"resolved_schema\": \"", str2, "\",\"config_type\": \"", str3, "\",\"config_version\": \"", str4, "\",\"entry\": \"", str5, "\",\"default_schema\": \"", str6, "\",\"code_type\": \"", str7, "\",\"loop_index\": ", numValueOf2, ",\"rule_types\": ", string, ",\"error_code\": ", Integer.valueOf(this.LJIIIZ), ",\"error_message\": \"", this.LJIIJJI, "\"}");
    }
}
