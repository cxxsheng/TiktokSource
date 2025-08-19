package X;

import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2235941CWn {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Drawable LJ;
    public final Drawable LJFF;

    public C2235941CWn() {
        this(0);
    }

    public /* synthetic */ C2235941CWn(int i) {
        this(C1621630sBy.LJ(R.color.__res_0x7f061eb1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"), C1621630sBy.LJ(R.color.__res_0x7f061eb1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086177), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086178));
    }

    public C2235941CWn(int i, int i2, int i3, int i4, Drawable weekSelectedBgDrawable, Drawable weekUnSelectedBgDrawable) {
        Intrinsics.checkNotNullParameter(weekSelectedBgDrawable, "weekSelectedBgDrawable");
        Intrinsics.checkNotNullParameter(weekUnSelectedBgDrawable, "weekUnSelectedBgDrawable");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = weekSelectedBgDrawable;
        this.LJFF = weekUnSelectedBgDrawable;
    }
}
