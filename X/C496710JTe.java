package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496710JTe {
    public final C496730JTg LIZ = new C496730JTg();
    public final C496720JTf LIZIZ = new C496720JTf();
    public final C496750JTi LIZJ = new C496750JTi();
    public final C496740JTh LIZLLL = new C496740JTh();
    public final C496760JTj LJ = new C496760JTj();
    public final C473870IbO LJFF = new C473870IbO();
    public int LJI;

    public final synchronized void LIZ(String reason, JSONObject params) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual("close", reason)) {
            C496760JTj c496760JTj = this.LJ;
            c496760JTj.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("block_type", c496760JTj.LIZIZ);
            if (c496760JTj.LIZ == 1) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_first_time", i);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                params.put(next, jSONObject.get(next));
            }
            JSONObject jSONObjectLIZ = this.LJFF.LIZ();
            Iterator<String> itKeys2 = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "this.keys()");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                params.put(next2, jSONObjectLIZ.get(next2));
            }
        }
        JSONObject jSONObjectLIZ2 = this.LIZ.LIZ();
        Iterator<String> itKeys3 = jSONObjectLIZ2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys3, "this.keys()");
        while (itKeys3.hasNext()) {
            String next3 = itKeys3.next();
            params.put(next3, jSONObjectLIZ2.get(next3));
        }
        JSONObject jSONObjectLIZ3 = this.LIZIZ.LIZ();
        Iterator<String> itKeys4 = jSONObjectLIZ3.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys4, "this.keys()");
        while (itKeys4.hasNext()) {
            String next4 = itKeys4.next();
            params.put(next4, jSONObjectLIZ3.get(next4));
        }
        JSONObject jSONObjectLIZ4 = this.LIZLLL.LIZ();
        Iterator<String> itKeys5 = jSONObjectLIZ4.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys5, "this.keys()");
        while (itKeys5.hasNext()) {
            String next5 = itKeys5.next();
            params.put(next5, jSONObjectLIZ4.get(next5));
        }
        JSONObject jSONObjectLIZ5 = this.LIZJ.LIZ();
        Iterator<String> itKeys6 = jSONObjectLIZ5.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys6, "this.keys()");
        while (itKeys6.hasNext()) {
            String next6 = itKeys6.next();
            params.put(next6, jSONObjectLIZ5.get(next6));
        }
        int i2 = this.LJI + 1;
        this.LJI = i2;
        params.put("collect_times", i2);
    }
}
