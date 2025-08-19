package X;

import android.view.View;
import com.ss.android.ugc.aweme.homepage.caption.CaptionBusiness;
import com.ss.android.ugc.aweme.homepage.caption.ExpansionDirection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUT extends C0XUW {
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final Integer LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XUT(View anchorView, long j, int i, int i2, int i3, int i4, Integer num, String str, String title, String str2) {
        super(true, ExpansionDirection.LEFT_TO_RIGHT, anchorView, CaptionBusiness.SIDE_BAR_ENTRANCE_CAPTION, j, true);
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = num;
        this.LJIIJJI = str;
        this.LJIIL = title;
        this.LJIILIIL = str2;
    }
}
