package X;

import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313070kAI {
    public final Aweme LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public SpannableStringBuilder LIZLLL;
    public CharSequence LJ;
    public CharSequence LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public TextExtraStruct LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1313070kAI) {
            return CheckNpe.checkEqual(((C1313070kAI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenLongDescContext$Params:%s,%s", LIZ());
    }

    public C1313070kAI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = false;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        String desc = aweme.getDesc();
        this.LIZLLL = new SpannableStringBuilder(desc == null ? "" : desc);
    }
}
