package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768010Txk {
    public final Function2<Integer, C767620Tx7, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<InfiniClipOriginalData, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C768010Txk(Function2<? super Integer, ? super C767620Tx7, Unit> onRatioIndexClickListener, Function0<Unit> resetAction, Function0<Unit> playControlAction, Function0<Unit> switchToNext, Function0<Unit> switchToLast, Function1<? super InfiniClipOriginalData, Unit> onRatioThumbnailClick) {
        Intrinsics.checkNotNullParameter(onRatioIndexClickListener, "onRatioIndexClickListener");
        Intrinsics.checkNotNullParameter(resetAction, "resetAction");
        Intrinsics.checkNotNullParameter(playControlAction, "playControlAction");
        Intrinsics.checkNotNullParameter(switchToNext, "switchToNext");
        Intrinsics.checkNotNullParameter(switchToLast, "switchToLast");
        Intrinsics.checkNotNullParameter(onRatioThumbnailClick, "onRatioThumbnailClick");
        this.LIZ = onRatioIndexClickListener;
        this.LIZIZ = resetAction;
        this.LIZJ = playControlAction;
        this.LIZLLL = switchToNext;
        this.LJ = switchToLast;
        this.LJFF = onRatioThumbnailClick;
    }
}
