package X;

import android.os.LocaleList;
import java.util.Locale;

/* renamed from: X.1Bnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219861Bnh implements InterfaceC2219881Bnj {
    public final LocaleList LIZ;

    @Override // X.InterfaceC2219881Bnj
    public final Object LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2219881Bnj
    public final Locale get() {
        return this.LIZ.get(0);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // X.InterfaceC2219881Bnj
    public final boolean isEmpty() {
        return this.LIZ.isEmpty();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    public C2219861Bnh(Object obj) {
        this.LIZ = (LocaleList) obj;
    }

    public final boolean equals(Object obj) {
        return this.LIZ.equals(((InterfaceC2219881Bnj) obj).LIZ());
    }
}
