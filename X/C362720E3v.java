package X;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.orderlist.common.widgets.bubble.BubbleOrientation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362720E3v {
    public final Context LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public BubbleOrientation LJIIIIZZ;
    public final Point LJIIIZ;

    public final Point LIZIZ() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZJ, iArr);
        return new Point(iArr[0] + (this.LIZJ.getWidth() / 2), iArr[1] - this.LJII);
    }

    public final Point LIZ() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZJ, iArr);
        return new Point(iArr[0] + (this.LIZJ.getWidth() / 2), (iArr[1] + this.LIZJ.getHeight()) - this.LJII);
    }

    public C362720E3v(Context context, View contentView, View anchorView, BubbleOrientation defaultOrientation, int i, int i2) {
        int iLIZIZ = C357840Dtj.LIZIZ(12);
        int iLIZIZ2 = C357840Dtj.LIZIZ(8);
        int iLIZIZ3 = C357840Dtj.LIZIZ(8);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(defaultOrientation, "defaultOrientation");
        this.LIZ = context;
        this.LIZIZ = contentView;
        this.LIZJ = anchorView;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = iLIZIZ;
        this.LJI = iLIZIZ2;
        this.LJII = iLIZIZ3;
        this.LJIIIIZZ = defaultOrientation;
        this.LJIIIZ = new Point();
    }
}
