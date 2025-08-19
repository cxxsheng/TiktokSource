package X;

import android.util.JsonReader;

/* renamed from: X.1Hg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368031Hg6 implements InterfaceC2368101HgD<Integer> {
    public static final C2368031Hg6 LIZ = new C2368031Hg6();

    @Override // X.InterfaceC2368101HgD
    public final Integer LIZ(JsonReader jsonReader, float f) {
        return Integer.valueOf(Math.round(C2367911Hfu.LIZLLL(jsonReader) * f));
    }
}
