package X;

import com.bytedance.live.richcontent.model.style.ImageStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596890rY4 extends C1596880rY3 implements InterfaceC1589340rLt {
    public final String LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final C961640b1T LJI;

    @Override // X.InterfaceC1589340rLt
    public final C961640b1T LIZ() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1596890rY4(String text, int i, float f, C039Q payload, ImageStyle imageStyle, C1587950rJe c1587950rJe, C961640b1T c961640b1T) {
        super(payload, imageStyle, c1587950rJe);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZLLL = text;
        this.LJ = i;
        this.LJFF = f;
        this.LJI = c961640b1T;
    }
}
