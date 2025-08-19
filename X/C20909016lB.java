package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20909016lB implements InterfaceC20873516fS {
    public final InterfaceC1487320ohL a;
    public final InterfaceC20901816k1 b;
    public final InterfaceC20951616s3 c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public IAnchorLinkUser g;
    public final C20888316hq h;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    public C20909016lB(InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 linkInstanceService, InterfaceC20951616s3 interfaceC20951616s3) {
        boolean zQv;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = interfaceC1487320ohL;
        this.b = linkInstanceService;
        this.c = interfaceC20951616s3;
        this.h = new C20888316hq();
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        this.d = zQv;
    }
}
