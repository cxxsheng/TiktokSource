package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.AFLambdaS442S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301171EvY {
    public final Function0<Boolean> LIZ;
    public final Function0<Drawable> LIZIZ;
    public final Function2<Integer, SlipEffect, Boolean> LIZJ;
    public final Function0<Drawable> LIZLLL;
    public final Function2<Integer, SlipEffect, String> LJ;
    public final Function0<Boolean> LJFF;
    public final boolean LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C2301171EvY() {
        this((Function0) null, (Function0) (0 == true ? 1 : 0), (Function2) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (Function2) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301171EvY) {
            return CheckNpe.checkEqual(((C2301171EvY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2301171EvY(Function0<Boolean> stickerCenterCancelIconVisible, Function0<? extends Drawable> stickerCenterCancelIconLeftDrawable, Function2<? super Integer, ? super SlipEffect, Boolean> showSelectedItemMaskView, Function0<? extends Drawable> selectedItemMaskViewDrawable, Function2<? super Integer, ? super SlipEffect, String> maskViewAccessibilityEventDesc, Function0<Boolean> disableProgress, boolean z) {
        Intrinsics.checkNotNullParameter(stickerCenterCancelIconVisible, "stickerCenterCancelIconVisible");
        Intrinsics.checkNotNullParameter(stickerCenterCancelIconLeftDrawable, "stickerCenterCancelIconLeftDrawable");
        Intrinsics.checkNotNullParameter(showSelectedItemMaskView, "showSelectedItemMaskView");
        Intrinsics.checkNotNullParameter(selectedItemMaskViewDrawable, "selectedItemMaskViewDrawable");
        Intrinsics.checkNotNullParameter(maskViewAccessibilityEventDesc, "maskViewAccessibilityEventDesc");
        Intrinsics.checkNotNullParameter(disableProgress, "disableProgress");
        this.LIZ = stickerCenterCancelIconVisible;
        this.LIZIZ = stickerCenterCancelIconLeftDrawable;
        this.LIZJ = showSelectedItemMaskView;
        this.LIZLLL = selectedItemMaskViewDrawable;
        this.LJ = maskViewAccessibilityEventDesc;
        this.LJFF = disableProgress;
        this.LJI = z;
    }

    public /* synthetic */ C2301171EvY(AFLambdaS348S0000000_50 aFLambdaS348S0000000_50, AFLambdaS348S0000000_50 aFLambdaS348S0000000_502, AFLambdaS422S0000000_9 aFLambdaS422S0000000_9, AFLambdaS348S0000000_50 aFLambdaS348S0000000_503, AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, AFLambdaS348S0000000_50 aFLambdaS348S0000000_504, int i) {
        this((Function0<Boolean>) ((i & 1) != 0 ? AFLambdaS348S0000000_50.get$arr$(516) : aFLambdaS348S0000000_50), (Function0<? extends Drawable>) ((i & 2) != 0 ? AFLambdaS348S0000000_50.get$arr$(517) : aFLambdaS348S0000000_502), (Function2<? super Integer, ? super SlipEffect, Boolean>) ((i & 4) != 0 ? AFLambdaS422S0000000_9.get$arr$(61) : aFLambdaS422S0000000_9), (Function0<? extends Drawable>) ((i & 8) != 0 ? AFLambdaS348S0000000_50.get$arr$(518) : aFLambdaS348S0000000_503), (Function2<? super Integer, ? super SlipEffect, String>) ((i & 16) != 0 ? AFLambdaS442S0000000_29.get$arr$(7) : aFLambdaS442S0000000_29), (Function0<Boolean>) ((i & 32) != 0 ? AFLambdaS348S0000000_50.get$arr$(519) : aFLambdaS348S0000000_504), false);
    }
}
