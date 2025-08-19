package X;

import java.util.Locale;

/* renamed from: X.0FJ1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJ1 implements C0FJI {
    public final Locale LIZ;

    @Override // X.C0FJI
    public final String LIZ() {
        return this.LIZ.toLanguageTag();
    }

    public C0FJ1(Locale locale) {
        this.LIZ = locale;
    }
}
