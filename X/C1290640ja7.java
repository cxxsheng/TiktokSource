package X;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.Message;

/* renamed from: X.0ja7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290640ja7<P extends Message, J> implements InterfaceC1331780keT, InterfaceC1290660ja9 {
    public final J a;

    @SerializedName("rid")
    public String b;

    @Override // X.InterfaceC1290660ja9
    public final void setNetworkInfoKey(Long l) {
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.b;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.b = str;
    }

    public static C1290640ja7 LIZ(Object obj) {
        return new C1290640ja7(obj, null);
    }

    public static <T extends Message> C1290640ja7 LIZIZ(T t2) {
        return new C1290640ja7(null, t2);
    }

    public C1290640ja7(J j, P p) {
        if (j == null && p == null) {
            throw new IllegalArgumentException("wrong args");
        }
        this.a = j;
    }
}
