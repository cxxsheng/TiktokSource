package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1247104na {
    public final Function1<View, Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1247104na(Function1<? super View, Unit> textStickerViewClick, Function0<Unit> topRightIconClick) {
        Intrinsics.checkNotNullParameter(textStickerViewClick, "textStickerViewClick");
        Intrinsics.checkNotNullParameter(topRightIconClick, "topRightIconClick");
        this.LIZ = textStickerViewClick;
        this.LIZIZ = topRightIconClick;
    }
}
