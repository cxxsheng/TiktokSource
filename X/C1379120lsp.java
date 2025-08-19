package X;

import com.ss.android.ugc.aweme.sticker.CustomSticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379120lsp {
    public final Function0<Unit> LIZ;
    public final Function6<CustomSticker, Integer, Integer, String, String, Function0<Unit>, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function2<String, String, Unit> LJ;
    public final Function9<String, String, String, Integer, Boolean, String, String, String, Boolean, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1379120lsp(Function0<Unit> onViewInit, Function6<? super CustomSticker, ? super Integer, ? super Integer, ? super String, ? super String, ? super Function0<Unit>, Unit> onClickContent, Function0<Unit> onScroll, Function0<Unit> onClickErrorView, Function2<? super String, ? super String, Unit> onClickExtend, Function9<? super String, ? super String, ? super String, ? super Integer, ? super Boolean, ? super String, ? super String, ? super String, ? super Boolean, Unit> onItemExposure) {
        Intrinsics.checkNotNullParameter(onViewInit, "onViewInit");
        Intrinsics.checkNotNullParameter(onClickContent, "onClickContent");
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        Intrinsics.checkNotNullParameter(onClickErrorView, "onClickErrorView");
        Intrinsics.checkNotNullParameter(onClickExtend, "onClickExtend");
        Intrinsics.checkNotNullParameter(onItemExposure, "onItemExposure");
        this.LIZ = onViewInit;
        this.LIZIZ = onClickContent;
        this.LIZJ = onScroll;
        this.LIZLLL = onClickErrorView;
        this.LJ = onClickExtend;
        this.LJFF = onItemExposure;
    }
}
