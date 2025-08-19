package X;

import android.graphics.Point;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181431AIw {
    public final Aweme LIZ;
    public final Rect LIZIZ;
    public final Point LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;

    public C2181431AIw(Aweme aweme, Rect screen, Point touch, Function0<Unit> onShow, Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(touch, "touch");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.LIZ = aweme;
        this.LIZIZ = screen;
        this.LIZJ = touch;
        this.LIZLLL = onShow;
        this.LJ = onDismiss;
    }
}
