package X;

import android.util.Pair;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C813030VoA extends C813080VoF {

    @SerializedName("host")
    public final String LJFF;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LJI;

    @SerializedName("logid")
    public final String LJII;

    @SerializedName("request_csr")
    public final String LJIIIIZZ;

    @SerializedName("request_client_cert")
    public final String LJIIIZ;

    @SerializedName("request_ree_public_key")
    public final String LJIIJ;

    @SerializedName("request_iteration_version")
    public final String LJIIJJI;

    @SerializedName("request_version")
    public final String LJIIL;

    public C813030VoA(C813170VoO<?> c813170VoO) {
        C813150VoM c813150VoM;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        List<Pair<String, String>> list;
        String str;
        String str2;
        P p = c813170VoO.LIZ;
        C813230VoU c813230VoU = null;
        if (p != 0) {
            c813150VoM = p.LIZ;
            if (c813150VoM != null) {
                c813230VoU = c813150VoM.LIZ;
            }
        } else {
            c813150VoM = null;
        }
        this.LJII = c813170VoO.LIZIZ;
        this.LJFF = (c813230VoU == null || (str2 = c813230VoU.LIZ) == null) ? "" : str2;
        this.LJI = (c813230VoU == null || (str = c813230VoU.LIZIZ) == null) ? "" : str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c813150VoM != null && (list = c813150VoM.LIZIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = pair.first;
                Intrinsics.checkExpressionValueIsNotNull(obj, "it.first");
                Object obj2 = pair.second;
                Intrinsics.checkExpressionValueIsNotNull(obj2, "it.second");
                linkedHashMap.put(obj, obj2);
            }
        }
        String str3 = (String) linkedHashMap.get("bd-ticket-guard-client-csr");
        this.LJIIIIZZ = (str3 == null || (strLIZ3 = C813260VoX.LIZ(str3)) == null) ? "" : strLIZ3;
        String str4 = (String) linkedHashMap.get("bd-ticket-guard-client-cert");
        this.LJIIIZ = (str4 == null || (strLIZ2 = C813260VoX.LIZ(str4)) == null) ? "" : strLIZ2;
        String str5 = (String) linkedHashMap.get("bd-ticket-guard-ree-public-key");
        this.LJIIJ = (str5 == null || (strLIZ = C813260VoX.LIZ(str5)) == null) ? "" : strLIZ;
        String str6 = (String) linkedHashMap.get("bd-ticket-guard-iteration-version");
        this.LJIIJJI = str6 == null ? "" : str6;
        String str7 = (String) linkedHashMap.get("bd-ticket-guard-version");
        this.LJIIL = str7 != null ? str7 : "";
    }
}
