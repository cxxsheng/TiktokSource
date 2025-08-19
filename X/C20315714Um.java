package X;

/* renamed from: X.14Um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20315714Um implements InterfaceC21342018Xf {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC21342018Xf
    public final String getDownloadUrl() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21342018Xf
    public final String getKey() {
        String str = this.LIZIZ;
        if (str != null && str.length() != 0) {
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public C20315714Um(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
