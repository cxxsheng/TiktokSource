package X;

/* renamed from: X.19rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713719rg implements InterfaceC21714419rn {
    public final String LIZ(String str) {
        if (str.startsWith("lib") && str.endsWith(".so")) {
            return str;
        }
        return System.mapLibraryName(str);
    }
}
