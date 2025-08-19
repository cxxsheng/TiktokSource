package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0IAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466410IAq implements InterfaceC466530IBc {
    public final CopyOnWriteArraySet<InterfaceC466530IBc> LIZ = new CopyOnWriteArraySet<>();

    @Override // X.InterfaceC466530IBc
    public final void onIdLoaded(String str, String str2, String str3) {
        Iterator<InterfaceC466530IBc> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onIdLoaded(str, str2, str3);
        }
    }

    @Override // X.InterfaceC466530IBc
    public final void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<InterfaceC466530IBc> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
        }
    }
}
