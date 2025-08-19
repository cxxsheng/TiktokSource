package X;

import android.content.Context;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358130DuC {
    public final Context LIZ;
    public final String LIZIZ;
    public final Function0<PageFinder> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public C358130DuC(Context context, Function0 pageFinderMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageFinderMethod, "pageFinderMethod");
        this.LIZ = context;
        this.LIZIZ = "https://ec.ecombdapi.com/";
        this.LIZJ = pageFinderMethod;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 810));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 812));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 811));
    }
}
