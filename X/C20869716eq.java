package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20869716eq extends AbstractC20869616ep<Object> {
    public final InterfaceC20901816k1 b;
    public final IRoom c;
    public final C20903816kL d;
    public final InterfaceC20920216mz e;

    public C20869716eq(InterfaceC20901816k1 interfaceC20901816k1, IRoom mRoom) {
        C20903816kL c20903816kLN;
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.b = interfaceC20901816k1;
        this.c = mRoom;
        if (interfaceC20901816k1 != null) {
            c20903816kLN = interfaceC20901816k1.N();
        } else {
            c20903816kLN = null;
        }
        this.d = c20903816kLN;
        this.e = interfaceC20901816k1 != null ? interfaceC20901816k1.LJZ() : null;
    }
}
