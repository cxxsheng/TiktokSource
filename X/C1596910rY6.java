package X;

import com.bytedance.live.richcontent.model.style.ImageStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596910rY6 extends C1596880rY3 implements InterfaceC1589340rLt {
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final C961640b1T LJI;

    @Override // X.InterfaceC1589340rLt
    public final C961640b1T LIZ() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1596910rY6(int i, String text, int i2, C039O payload, ImageStyle imageStyle, C1587950rJe c1587950rJe, C961640b1T c961640b1T) {
        super(payload, imageStyle, c1587950rJe);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZLLL = i;
        this.LJ = text;
        this.LJFF = i2;
        this.LJI = c961640b1T;
    }
}
