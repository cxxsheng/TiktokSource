package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357360Dsx {
    public final Function0<C357350Dsw> LIZ;
    public final Function1<C357350Dsw, Unit> LIZIZ;
    public final Function0<C357350Dsw> LIZJ;
    public final Function1<C357350Dsw, Unit> LIZLLL;

    public C357360Dsx(Function0 getExpandProductCard, Function0 getFirstTouchProductCard, Function1 setExpandProductCard, Function1 setFirstTouchProductCard) {
        Intrinsics.checkNotNullParameter(getExpandProductCard, "getExpandProductCard");
        Intrinsics.checkNotNullParameter(setExpandProductCard, "setExpandProductCard");
        Intrinsics.checkNotNullParameter(getFirstTouchProductCard, "getFirstTouchProductCard");
        Intrinsics.checkNotNullParameter(setFirstTouchProductCard, "setFirstTouchProductCard");
        this.LIZ = getExpandProductCard;
        this.LIZIZ = setExpandProductCard;
        this.LIZJ = getFirstTouchProductCard;
        this.LIZLLL = setFirstTouchProductCard;
    }
}
