package androidx.lifecycle;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class MethodCallsLogger {
    public final Map<String, Integer> calledMethods = new HashMap();

    public boolean approveCall(String name, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(name, "name");
        Integer num = this.calledMethods.get(name);
        boolean z = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if ((iIntValue & i) != 0) {
            z = true;
        }
        this.calledMethods.put(name, Integer.valueOf(i | iIntValue));
        return !z;
    }
}
