package X;

import android.text.TextUtils;

/* renamed from: X.0I8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465780I8f implements InterfaceC465830I8k<String> {
    public final /* synthetic */ AbstractC465820I8j LIZ;

    @Override // X.InterfaceC465830I8k
    public final String getCache() {
        return this.LIZ.LIZ("serial_number");
    }

    public C465780I8f(AbstractC465820I8j abstractC465820I8j) {
        this.LIZ = abstractC465820I8j;
    }

    @Override // X.InterfaceC465830I8k
    public final void LIZJ(String str) {
        this.LIZ.LIZIZ("serial_number", str);
    }

    @Override // X.InterfaceC465830I8k
    public final boolean LIZ(String str) {
        String str2 = str;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, "unknown")) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC465830I8k
    public final boolean LIZIZ(String str, String str2) {
        return C440250H8a.LJFF(str, str2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.String] */
    @Override // X.InterfaceC465830I8k
    public final String LIZLLL(String str, String str2, AbstractC465820I8j abstractC465820I8j) {
        return abstractC465820I8j.LJI(str, str2, new C465780I8f(abstractC465820I8j));
    }
}
