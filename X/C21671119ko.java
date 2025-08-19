package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: X.19ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21671119ko implements InterfaceC21672819l5 {
    public final CopyOnWriteArraySet<InterfaceC21672819l5> a = new CopyOnWriteArraySet<>();

    @Override // X.InterfaceC21672819l5
    public final void LJ(long j, String str) {
        Iterator<InterfaceC21672819l5> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJ(j, str);
        }
    }

    @Override // X.InterfaceC21672819l5
    public final void LIZLLL(long j, String str, JSONObject jSONObject) {
        Iterator<InterfaceC21672819l5> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(j, str, jSONObject);
        }
    }

    @Override // X.InterfaceC21672819l5
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        Iterator<InterfaceC21672819l5> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onSessionBatchEvent(j, str, jSONObject);
        }
    }
}
