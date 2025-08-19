package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338260kov {
    public final Function1<View, Unit> LIZ;
    public final Function1<View, Unit> LIZIZ;
    public final InterfaceC1335740kkr LIZJ;
    public final CompositeDisposable LIZLLL;
    public final InteractStickerParams LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1338260kov)) {
            return false;
        }
        C1338260kov c1338260kov = (C1338260kov) obj;
        return Intrinsics.areEqual(this.LIZ, c1338260kov.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1338260kov.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1338260kov.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1338260kov.LIZLLL) && Intrinsics.areEqual(this.LJ, c1338260kov.LJ);
    }

    public final int hashCode() {
        Function1<View, Unit> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<View, Unit> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        InterfaceC1335740kkr interfaceC1335740kkr = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC1335740kkr == null ? 0 : interfaceC1335740kkr.hashCode())) * 31;
        CompositeDisposable compositeDisposable = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (compositeDisposable == null ? 0 : compositeDisposable.hashCode())) * 31;
        InteractStickerParams interactStickerParams = this.LJ;
        return iHashCode4 + (interactStickerParams != null ? interactStickerParams.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobBottomSheetCallbacks(onJoinFlashMob=");
        sb.append(this.LIZ);
        sb.append(", onCreateFlashMob=");
        sb.append(this.LIZIZ);
        sb.append(", detailModel=");
        sb.append(this.LIZJ);
        sb.append(", disposes=");
        sb.append(this.LIZLLL);
        sb.append(", interactStickerParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1338260kov() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1338260kov(Function1<? super View, Unit> function1, Function1<? super View, Unit> function12, InterfaceC1335740kkr interfaceC1335740kkr, CompositeDisposable compositeDisposable, InteractStickerParams interactStickerParams) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = interfaceC1335740kkr;
        this.LIZLLL = compositeDisposable;
        this.LJ = interactStickerParams;
    }
}
