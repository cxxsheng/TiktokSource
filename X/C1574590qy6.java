package X;

/* renamed from: X.0qy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574590qy6 {
    public static final C1791940wcf<String, byte[]> LIZ = new C1791940wcf<>();

    public static void LIZ(String str, byte[] bArr) {
        C1791940wcf<String, byte[]> c1791940wcf = LIZ;
        synchronized (c1791940wcf) {
            c1791940wcf.LIZ.put(str, bArr);
        }
    }
}
