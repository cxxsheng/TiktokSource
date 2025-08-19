package X;

import com.bytedance.android.chainlog.ChainLogLevel;
import com.bytedance.android.chainlog.ChainLogScopeType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0tJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664430tJ0 {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public String LIZIZ;
    public ChainLogLevel LIZJ;
    public final ArrayList<String> LIZLLL;
    public final ArrayList<String> LJ;
    public final C2034407rH LJFF;
    public String LJI;
    public final InterfaceC1664450tJ2 LJII;

    public final void LIZJ() {
        LJ(ChainLogScopeType.END);
    }

    public final void LIZLLL() {
        LJ(ChainLogScopeType.NONE);
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZLLL.add(msg);
    }

    public final void LJ(ChainLogScopeType chainLogScopeType) {
        this.LJII.LIZ(new C1670340tSX(this.LIZJ, this.LIZIZ, chainLogScopeType, this.LJI, this.LJ, this.LIZLLL, this.LJFF, this.LIZ));
    }

    public C1664430tJ0(InterfaceC1664450tJ2 interfaceC1664450tJ2) {
        this.LJII = interfaceC1664450tJ2;
        char[] cArr = C1664440tJ1.LIZ;
        StringBuilder sb = new StringBuilder(8);
        int i = 0;
        do {
            Random.Default r2 = Random.Default;
            char[] cArr2 = C1664440tJ1.LIZ;
            sb.append(cArr2[r2.nextInt(cArr2.length)]);
            i++;
        } while (i < 8);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        this.LIZ = string;
        this.LIZIZ = "";
        this.LIZJ = ChainLogLevel.INFO;
        this.LIZLLL = new ArrayList<>(10);
        this.LJ = new ArrayList<>(5);
        this.LJFF = new C2034407rH(null);
        this.LJI = "";
    }

    public static void LIZ(C1664430tJ0 c1664430tJ0, String key, Object obj) {
        c1664430tJ0.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        C2034407rH c2034407rH = c1664430tJ0.LJFF;
        c2034407rH.getClass();
        if (c2034407rH.LIZ.get(key) == null) {
            Map<String, Object> destMap = c2034407rH.LIZ;
            Intrinsics.checkNotNullParameter(destMap, "destMap");
            if (obj != null && !(obj instanceof String) && !(obj instanceof Number) && !(obj instanceof Boolean)) {
                if (!(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                    if (obj instanceof Enum) {
                        destMap.put(key, ((Enum) obj).name());
                        return;
                    } else {
                        destMap.put(key, obj.toString());
                        return;
                    }
                }
                destMap.put(key, obj.toString());
                return;
            }
            destMap.put(key, obj);
        }
    }
}
