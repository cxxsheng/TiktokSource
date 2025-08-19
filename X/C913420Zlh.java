package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0Zlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913420Zlh implements C0ZTI {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2284211EMe b;

    @Override // X.C0ZTI
    public final Map<String, Object> getLogInfo() {
        String strLJIIIIZZ;
        String strLJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = this.a;
        C2284211EMe c2284211EMe = this.b;
        linkedHashMap.put("position", Integer.valueOf(i));
        Long lValueOf = null;
        if (c2284211EMe != null) {
            strLJIIIIZZ = c2284211EMe.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        linkedHashMap.put("tab_name", strLJIIIIZZ);
        if (c2284211EMe != null) {
            strLJ = c2284211EMe.LJ();
        } else {
            strLJ = null;
        }
        linkedHashMap.put("tab_event", strLJ);
        if (c2284211EMe != null) {
            lValueOf = Long.valueOf(c2284211EMe.LJFF());
        }
        linkedHashMap.put("tab_id", lValueOf);
        return linkedHashMap;
    }

    public C913420Zlh(int i, C2284211EMe c2284211EMe) {
        this.a = i;
        this.b = c2284211EMe;
    }
}
