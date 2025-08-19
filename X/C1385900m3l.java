package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385900m3l {
    public Function2<? super Context, ? super ViewGroup, ? extends View> LIZ;
    public Function1<? super View, ? extends ImageView> LIZIZ;
    public Function1<? super View, ? extends TextView> LIZJ;
    public Function1<? super View, ? extends View> LIZLLL;
    public Function1<? super View, Unit> LJ;
    public int LJFF;
    public Integer LJI;
    public CharSequence LJII;
    public int LJIIIIZZ;

    public C1385900m3l() {
        this(null);
    }

    public C1385900m3l(Object obj) {
        AFLambdaS414S0000000_1 itemProvider = AFLambdaS414S0000000_1.get$arr$(114);
        AFLambdaS367S0000000_13 itemImageViewProvider = AFLambdaS367S0000000_13.get$arr$(210);
        AFLambdaS353S0000000_1 itemTitleViewProvider = AFLambdaS353S0000000_1.get$arr$(441);
        AFLambdaS377S0000000_19 itemTopDividerProvider = AFLambdaS377S0000000_19.get$arr$(495);
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        Intrinsics.checkNotNullParameter(itemImageViewProvider, "itemImageViewProvider");
        Intrinsics.checkNotNullParameter(itemTitleViewProvider, "itemTitleViewProvider");
        Intrinsics.checkNotNullParameter(itemTopDividerProvider, "itemTopDividerProvider");
        this.LIZ = itemProvider;
        this.LIZIZ = itemImageViewProvider;
        this.LIZJ = itemTitleViewProvider;
        this.LIZLLL = itemTopDividerProvider;
        this.LJ = null;
        this.LJFF = R.color.__res_0x7f0612dc;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = R.drawable.__res_0x7f081857;
    }
}
