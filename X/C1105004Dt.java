package X;

import android.content.Context;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.04Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C1105004Dt {
    public final Context LIZ;
    public Paint LIZIZ;
    public Paint LIZJ;
    public List<String> LIZLLL = new ArrayList();
    public Map<String, C1105104Du> LJ = new HashMap();

    public C1105004Dt() {
    }

    public final void LIZ(List list) {
        List<String> list2 = this.LIZLLL;
        if (list2 != null) {
            list2.addAll(list);
        } else {
            this.LIZLLL = list;
        }
    }

    public C1105004Dt(Context context) {
        this.LIZ = context;
    }
}
