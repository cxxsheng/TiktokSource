package X;

import X.C0G80;
import X.InterfaceC2239708jI;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0W3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C821400W3z<T extends C0G80, K extends InterfaceC2239708jI> extends C2244551CmQ<T, K> {
    public List<Object> a;

    @Override // X.C2244551CmQ
    public boolean sendRequest(Object... objArr) {
        this.a = new ArrayList();
        for (Object obj : objArr) {
            this.a.add(obj);
        }
        return super.sendRequest(objArr);
    }
}
