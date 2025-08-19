package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200991AyM implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final Point LIZLLL;
    public final Rect LJ;
    public final Fragment LJFF;
    public final int LJI;

    public C2200991AyM(Aweme aweme, View itemView, int i, Point touchPoint, Rect containerRect, Fragment fragment, int i2) {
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
        this.LJI = i2;
    }
}
