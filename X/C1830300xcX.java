package X;

import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS129S1000000_36;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0xcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830300xcX {
    public static final /* synthetic */ int LIZIZ = 0;
    public String LIZ = "YataLogHelper";

    public final void LJ() {
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        yaTaLog.d(this.LIZ, AFLambdaS334S0000000_36.get$arr$(2));
        yaTaLog.d(this.LIZ, AFLambdaS334S0000000_36.get$arr$(3));
    }

    public final void LIZLLL(Map map) {
        String string;
        JSONObject jSONObjectLIZIZ = C599502Fi.LIZIZ(map);
        if (jSONObjectLIZIZ == null || (string = jSONObjectLIZIZ.toString(3)) == null) {
            string = "null";
        }
        LIZ("", string);
    }

    public final void LJFF(String str, String str2) {
        this.LIZ = str;
        YaTaLog.INSTANCE.d(str, new ALambdaS105S1000000_7(str2, 38));
    }

    public final void LIZIZ(String str, List list) {
        String string;
        JSONArray jSONArrayLIZ = C599502Fi.LIZ(list);
        if (jSONArrayLIZ == null || (string = jSONArrayLIZ.toString(3)) == null) {
            string = "null";
        }
        LIZ(str, string);
    }

    public final void LIZJ(String str, Map map) {
        String string;
        JSONObject jSONObjectLIZIZ = C599502Fi.LIZIZ(map);
        if (jSONObjectLIZIZ == null || (string = jSONObjectLIZIZ.toString(3)) == null) {
            string = "null";
        }
        LIZ(str, string);
    }

    public final void LIZ(String str, String str2) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            YaTaLog.INSTANCE.d(this.LIZ, new ALambdaS102S1000000_1(str, 1));
        }
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        yaTaLog.d(this.LIZ, new ALambdaS129S1000000_36(str2, 0));
        yaTaLog.d(this.LIZ, AFLambdaS334S0000000_36.get$arr$(1));
    }
}
