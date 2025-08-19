package X;

/* renamed from: X.0I8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465860I8n implements InterfaceC465830I8k<String[]> {
    public final /* synthetic */ AbstractC465820I8j LIZ;

    @Override // X.InterfaceC465830I8k
    public final String[] getCache() {
        return this.LIZ.LJFF();
    }

    public C465860I8n(AbstractC465820I8j abstractC465820I8j) {
        this.LIZ = abstractC465820I8j;
    }

    @Override // X.InterfaceC465830I8k
    public final void LIZJ(String[] strArr) {
        this.LIZ.LIZLLL(strArr);
    }

    @Override // X.InterfaceC465830I8k
    public final boolean LIZ(String[] strArr) {
        String[] strArr2 = strArr;
        if (strArr2 != null && strArr2.length > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC465830I8k
    public final boolean LIZIZ(String[] strArr, String[] strArr2) {
        String[] strArr3 = strArr;
        String[] strArr4 = strArr2;
        if (strArr3 == strArr4) {
            return true;
        }
        if (strArr3 != null && strArr4 != null && strArr3.length == strArr4.length) {
            for (String str : strArr3) {
                boolean z = false;
                for (String str2 : strArr4) {
                    if (!C440250H8a.LJFF(str2, str) && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.String[]] */
    @Override // X.InterfaceC465830I8k
    public final String[] LIZLLL(String[] strArr, String[] strArr2, AbstractC465820I8j abstractC465820I8j) {
        return abstractC465820I8j.LJI(strArr, strArr2, new C465860I8n(abstractC465820I8j));
    }
}
