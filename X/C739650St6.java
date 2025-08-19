package X;

import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.SimplePager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0St6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739650St6 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function2<SimplePager.SelectPageFrom, C0T2M, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C739650St6(Function0<Unit> onStickerContentChange, Function0<Unit> onCompleteClick, Function2<? super SimplePager.SelectPageFrom, ? super C0T2M, Unit> onPagerSelected, Function0<Unit> onViewInit) {
        Intrinsics.checkNotNullParameter(onStickerContentChange, "onStickerContentChange");
        Intrinsics.checkNotNullParameter(onCompleteClick, "onCompleteClick");
        Intrinsics.checkNotNullParameter(onPagerSelected, "onPagerSelected");
        Intrinsics.checkNotNullParameter(onViewInit, "onViewInit");
        this.LIZ = onStickerContentChange;
        this.LIZIZ = onCompleteClick;
        this.LIZJ = onPagerSelected;
        this.LIZLLL = onViewInit;
    }
}
