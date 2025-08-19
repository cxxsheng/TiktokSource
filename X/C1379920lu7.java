package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379920lu7 {
    public final Function2<String, Integer, Unit> LIZ;
    public final Function4<C1379050lsi, Integer, Integer, Function0<Unit>, Unit> LIZIZ;
    public final Function3<C1379050lsi, Integer, Integer, Unit> LIZJ;
    public final Function9<String, String, String, Integer, Boolean, String, String, String, Boolean, Unit> LIZLLL;
    public final Function4<C1379050lsi, Integer, Integer, Function0<Unit>, Unit> LJ;
    public final Function1<Function1<? super String, Unit>, Unit> LJFF;
    public final Function6<C1379050lsi, Effect, C1380200luZ, String, Integer, Function0<Unit>, Unit> LJI;
    public final Function2<Integer, String, Unit> LJII;
    public final Function4<Boolean, String, Long, String, Unit> LJIIIIZZ;
    public final Function1<C1380200luZ, Boolean> LJIIIZ;
    public final Function6<Boolean, C1379050lsi, C1380200luZ, Integer, String, Function0<Unit>, Unit> LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1379920lu7(Function2<? super String, ? super Integer, Unit> onScroll, Function4<? super C1379050lsi, ? super Integer, ? super Integer, ? super Function0<Unit>, Unit> onViewInit, Function3<? super C1379050lsi, ? super Integer, ? super Integer, Unit> onClickErrorView, Function9<? super String, ? super String, ? super String, ? super Integer, ? super Boolean, ? super String, ? super String, ? super String, ? super Boolean, Unit> onItemExposure, Function4<? super C1379050lsi, ? super Integer, ? super Integer, ? super Function0<Unit>, Unit> loadMore, Function1<? super Function1<? super String, Unit>, Unit> getFirstImage, Function6<? super C1379050lsi, ? super Effect, ? super C1380200luZ, ? super String, ? super Integer, ? super Function0<Unit>, Unit> functionStickerClick, Function2<? super Integer, ? super String, Unit> onLoadImageSuccess, Function4<? super Boolean, ? super String, ? super Long, ? super String, Unit> onLoadCover, Function1<? super C1380200luZ, Boolean> filterEffect, Function6<? super Boolean, ? super C1379050lsi, ? super C1380200luZ, ? super Integer, ? super String, ? super Function0<Unit>, Unit> clickDefaultSticker) {
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        Intrinsics.checkNotNullParameter(onViewInit, "onViewInit");
        Intrinsics.checkNotNullParameter(onClickErrorView, "onClickErrorView");
        Intrinsics.checkNotNullParameter(onItemExposure, "onItemExposure");
        Intrinsics.checkNotNullParameter(loadMore, "loadMore");
        Intrinsics.checkNotNullParameter(getFirstImage, "getFirstImage");
        Intrinsics.checkNotNullParameter(functionStickerClick, "functionStickerClick");
        Intrinsics.checkNotNullParameter(onLoadImageSuccess, "onLoadImageSuccess");
        Intrinsics.checkNotNullParameter(onLoadCover, "onLoadCover");
        Intrinsics.checkNotNullParameter(filterEffect, "filterEffect");
        Intrinsics.checkNotNullParameter(clickDefaultSticker, "clickDefaultSticker");
        this.LIZ = onScroll;
        this.LIZIZ = onViewInit;
        this.LIZJ = onClickErrorView;
        this.LIZLLL = onItemExposure;
        this.LJ = loadMore;
        this.LJFF = getFirstImage;
        this.LJI = functionStickerClick;
        this.LJII = onLoadImageSuccess;
        this.LJIIIIZZ = onLoadCover;
        this.LJIIIZ = filterEffect;
        this.LJIIJ = clickDefaultSticker;
    }
}
