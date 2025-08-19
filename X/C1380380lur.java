package X;

import com.ss.android.ugc.aweme.sticker.CustomSticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380380lur {
    public final Function0<Unit> LIZ;
    public final Function2<String, InterfaceC1380650lvI, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function9<String, String, String, Integer, Boolean, String, String, String, Boolean, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function3<Integer, String, Boolean, Unit> LJFF;
    public final Function1<Function1<? super String, Unit>, Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function5<CustomSticker, Boolean, Integer, Integer, Function0<Unit>, Unit> LJIIIIZZ;
    public final Function4<C1380230luc, Boolean, Integer, Function0<Unit>, Unit> LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1380380lur(Function0<Unit> onScroll, Function2<? super String, ? super InterfaceC1380650lvI, Unit> onDelete, Function0<Unit> onViewCreated, Function9<? super String, ? super String, ? super String, ? super Integer, ? super Boolean, ? super String, ? super String, ? super String, ? super Boolean, Unit> onItemExposure, Function0<Unit> onCustomStickerHeaderClick, Function3<? super Integer, ? super String, ? super Boolean, Unit> onCustomStickerEntranceClick, Function1<? super Function1<? super String, Unit>, Unit> getFirstImage, Function0<Unit> clickErrorView, Function5<? super CustomSticker, ? super Boolean, ? super Integer, ? super Integer, ? super Function0<Unit>, Unit> onCustomStickerClick, Function4<? super C1380230luc, ? super Boolean, ? super Integer, ? super Function0<Unit>, Unit> onLruStickerClick) {
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(onViewCreated, "onViewCreated");
        Intrinsics.checkNotNullParameter(onItemExposure, "onItemExposure");
        Intrinsics.checkNotNullParameter(onCustomStickerHeaderClick, "onCustomStickerHeaderClick");
        Intrinsics.checkNotNullParameter(onCustomStickerEntranceClick, "onCustomStickerEntranceClick");
        Intrinsics.checkNotNullParameter(getFirstImage, "getFirstImage");
        Intrinsics.checkNotNullParameter(clickErrorView, "clickErrorView");
        Intrinsics.checkNotNullParameter(onCustomStickerClick, "onCustomStickerClick");
        Intrinsics.checkNotNullParameter(onLruStickerClick, "onLruStickerClick");
        this.LIZ = onScroll;
        this.LIZIZ = onDelete;
        this.LIZJ = onViewCreated;
        this.LIZLLL = onItemExposure;
        this.LJ = onCustomStickerHeaderClick;
        this.LJFF = onCustomStickerEntranceClick;
        this.LJI = getFirstImage;
        this.LJII = clickErrorView;
        this.LJIIIIZZ = onCustomStickerClick;
        this.LJIIIZ = onLruStickerClick;
    }
}
