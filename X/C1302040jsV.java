package X;

import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0jsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1302040jsV {

    @SerializedName("crashType")
    public int LIZ;

    @SerializedName("crashStack")
    public String LIZIZ;

    public final String LIZLLL() {
        return GsonProtectorUtils.toJson(C2370771HkW.LIZ, this);
    }

    public static C1302040jsV LIZ(ExceptionManager.ExceptionRecord exceptionRecord) {
        if (exceptionRecord == null) {
            return new C1302040jsV(0, "null stack");
        }
        return LIZIZ(exceptionRecord.getCrashType(), exceptionRecord.getCrashReason());
    }

    public static C1302040jsV[] LIZJ(Iterable<ExceptionManager.ExceptionRecord> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<ExceptionManager.ExceptionRecord> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ(it.next()));
        }
        return (C1302040jsV[]) arrayList.toArray(new C1302040jsV[arrayList.size()]);
    }

    public C1302040jsV(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }

    public static C1302040jsV LIZIZ(String str, String str2) {
        int i;
        if ("java".equals(str)) {
            i = 1;
        } else {
            i = 2;
        }
        return new C1302040jsV(i, str2);
    }
}
