package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0di0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1064890di0 extends C1069070dok {
    public final int n;
    public final int o;
    public final int p;
    public int q;
    public final int r;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1064890di0() {
        int i = 0;
        this(i, i, 7);
    }

    public /* synthetic */ C1064890di0(int i, int i2, int i3) {
        C1064880dhz c1064880dhz;
        i = (i3 & 1) != 0 ? R.layout.__res_0x7f0d3374 : i;
        i2 = (i3 & 2) != 0 ? -1 : i2;
        if ((i3 & 4) != 0) {
            c1064880dhz = new C1064880dhz();
        } else {
            c1064880dhz = null;
        }
        this(i, i2, c1064880dhz);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1064890di0(int i, int i2, QPresenter presenter) {
        super(i, presenter, 4);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.n = i2;
        this.o = 1073741823;
        this.p = -1073741824;
        this.q = 1073741823;
        this.r = -1073741824;
    }
}
