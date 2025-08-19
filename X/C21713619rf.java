package X;

/* renamed from: X.19rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713619rf implements InterfaceC21714219rl {
    public final String LIZ(String str) {
        if (str.startsWith("lib") && str.endsWith(".so")) {
            return str;
        }
        return System.mapLibraryName(str);
    }
}
