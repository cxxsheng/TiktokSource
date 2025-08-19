package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUB, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AUB {
    public final Aweme LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;
    public final Point LIZLLL;
    public final int LJ;
    public final View LJFF;
    public final Function0<Unit> LJI;

    public /* synthetic */ C1AUB(Aweme aweme, Rect rect, Point point, int i, View view, Function0 function0) {
        this(aweme, rect, null, point, i, view, function0);
    }

    public C1AUB(Aweme aweme, Rect screen, Rect rect, Point touch, int i, View view, Function0<Unit> onShow) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(touch, "touch");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        this.LIZ = aweme;
        this.LIZIZ = screen;
        this.LIZJ = rect;
        this.LIZLLL = touch;
        this.LJ = i;
        this.LJFF = view;
        this.LJI = onShow;
    }
}
