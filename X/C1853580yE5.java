package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yE5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853580yE5 extends AbstractC1853600yE7 {
    public final String LIZJ;
    public final String LIZLLL;
    public final Function1<View, Unit> LJ;

    @Override // X.AbstractC1853600yE7
    public final Function1<View, Unit> LIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1853600yE7
    public final String LIZIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1853580yE5(String text, String iconUrl, Function1<? super View, Unit> clickAction) {
        super(text, clickAction);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.LIZJ = text;
        this.LIZLLL = iconUrl;
        this.LJ = clickAction;
    }
}
