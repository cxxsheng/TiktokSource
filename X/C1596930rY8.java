package X;

import com.bytedance.live.richcontent.model.style.ImageStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596930rY8 extends C1596880rY3 implements InterfaceC1589340rLt {
    public final C039O LIZLLL;
    public final ImageStyle LJ;
    public final InterfaceC1586960rI3 LJFF;
    public final C961640b1T LJI;

    @Override // X.InterfaceC1589340rLt
    public final C961640b1T LIZ() {
        return this.LJI;
    }

    @Override // X.C1596880rY3
    public final InterfaceC1586960rI3 LIZIZ() {
        return this.LJFF;
    }

    @Override // X.C1596880rY3
    public final C039O LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.C1596880rY3
    public final ImageStyle LIZLLL() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1596930rY8(C039O payload, ImageStyle imageStyle, InterfaceC1586960rI3 interfaceC1586960rI3, C961640b1T c961640b1T) {
        super(payload, imageStyle, interfaceC1586960rI3);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZLLL = payload;
        this.LJ = imageStyle;
        this.LJFF = interfaceC1586960rI3;
        this.LJI = c961640b1T;
    }
}
