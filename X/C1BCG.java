package X;

import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.support.SupportOldArcComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BCG implements InterfaceC21284918Bg {
    public final /* synthetic */ SupportOldArcComponent LIZIZ;

    @Override // X.InterfaceC21284918Bg
    public final InterfaceC21285018Bh LIZ() {
        return null;
    }

    @Override // X.InterfaceC21284918Bg
    public final String getEventType() {
        return this.LIZIZ.b.LJ.getValue();
    }

    @Override // X.C18BV
    public final String getId() {
        String name = C1BCG.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public C1BCG(SupportOldArcComponent supportOldArcComponent) {
        this.LIZIZ = supportOldArcComponent;
    }

    public final InterfaceC2205231BCk LIZIZ(InterfaceC2205021BBp context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1BCH(this.LIZIZ);
    }
}
