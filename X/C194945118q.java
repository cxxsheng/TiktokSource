package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.118q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194945118q {
    public final Activity LIZ;
    public Drawable LIZIZ;
    public Function1<? super View, Unit> LIZJ;
    public Drawable LIZLLL;
    public String LJ;
    public Function1<? super TextView, Unit> LJFF;
    public Function1<? super ImageView, Unit> LJI;
    public Drawable LJII;
    public String LJIIIIZZ;
    public Function1<? super TextView, Unit> LJIIIZ;
    public Function1<? super ImageView, Unit> LJIIJ;
    public Function1<? super C194946118r, Unit> LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public long LJIIZILJ;
    public InterfaceC194947118s LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public Integer LJJ;
    public final boolean LJJI;

    public final void LIZ(int i) {
        Drawable drawable = ContextCompat.getDrawable(this.LIZ, i);
        if (drawable != null) {
            this.LIZIZ = drawable;
        }
    }

    public final void LIZIZ(int i) {
        Drawable drawable = ContextCompat.getDrawable(this.LIZ, i);
        if (drawable != null) {
            this.LIZLLL = drawable;
        }
    }

    public C194945118q(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJIILJJIL = 81;
        this.LJIILLIIL = (int) UIUtils.dip2Px(context, 12.0f);
        this.LJIIZILJ = 5000L;
        this.LJIJI = ScreenUtils.getScreenWidth(context);
        this.LJIJJ = (int) UIUtils.dip2Px(context, 40.0f);
        this.LJIJJLI = true;
        this.LJJ = Integer.valueOf(R.style.__res_0x7f12090f);
        this.LJJI = true;
    }
}
