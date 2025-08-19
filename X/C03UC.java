package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UC {
    public final List<String> LIZ;
    public String LIZIZ;

    public C03UC() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add("");
    }

    public final String LIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                sb.append('/');
                sb.append(str2);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            this.LIZIZ = string;
            return string;
        }
        return str;
    }
}
