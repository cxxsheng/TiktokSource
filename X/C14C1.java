package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggOrientation;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14C1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14C1 {
    public final String LIZ;
    public final IconDiggOrientation LIZIZ;
    public final Function1<QModel, Drawable> LIZJ;
    public final Function1<QModel, Drawable> LIZLLL;
    public final Function2<QModel, C1062680deR, String> LJ;
    public final Function1<QModel, Integer> LJFF;
    public final Function1<QModel, DuxTextView.TextSpec> LJI;
    public final boolean LJII;
    public final Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Integer LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C14C1(String enterMethod, IconDiggOrientation orientation, Function1<? super QModel, ? extends Drawable> function1, Function1<? super QModel, ? extends Drawable> function12, Function2<? super QModel, ? super C1062680deR, String> function2, Function1<? super QModel, Integer> function13, Function1<? super QModel, ? extends DuxTextView.TextSpec> function14, boolean z, Function4<? super QModel, ? super ConstraintLayout, ? super ImageView, ? super DuxTextView, Unit> function4, boolean z2, Integer num) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LIZ = enterMethod;
        this.LIZIZ = orientation;
        this.LIZJ = function1;
        this.LIZLLL = function12;
        this.LJ = function2;
        this.LJFF = function13;
        this.LJI = function14;
        this.LJII = z;
        this.LJIIIIZZ = function4;
        this.LJIIIZ = z2;
        this.LJIIJ = num;
    }
}
