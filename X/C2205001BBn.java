package X;

import android.graphics.Point;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205001BBn {
    public final Aweme LIZ;
    public final Rect LIZIZ;
    public final Point LIZJ;
    public final int LIZLLL;
    public final Function0<Unit> LJ;

    public C2205001BBn(Aweme aweme, Rect screen, Point touch, int i, Function0<Unit> onShow) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(touch, "touch");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.LIZ = aweme;
        this.LIZIZ = screen;
        this.LIZJ = touch;
        this.LIZLLL = i;
        this.LJ = onShow;
    }
}
