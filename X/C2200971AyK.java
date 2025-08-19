package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200971AyK implements InterfaceC23453090u {
    public final Aweme LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final Point LIZLLL;
    public final Rect LJ;
    public final Fragment LJFF;
    public final Rect LJI;
    public final int LJII;

    public C2200971AyK(Aweme aweme, View itemView, int i, Point touchPoint, Rect containerRect, Fragment fragment, Rect rect, int i2, int i3) {
        i = (i3 & 4) != 0 ? -1 : i;
        rect = (i3 & 64) != 0 ? null : rect;
        i2 = (i3 & 128) != 0 ? -1 : i2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(touchPoint, "touchPoint");
        Intrinsics.checkNotNullParameter(containerRect, "containerRect");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = aweme;
        this.LIZIZ = itemView;
        this.LIZJ = i;
        this.LIZLLL = touchPoint;
        this.LJ = containerRect;
        this.LJFF = fragment;
        this.LJI = rect;
        this.LJII = i2;
    }
}
