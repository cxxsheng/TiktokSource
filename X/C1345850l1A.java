package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.share.iconstyle.IconShareOrientation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345850l1A {
    public final IconShareOrientation LIZ;
    public final String LIZIZ;
    public final Function2<QModel, Context, Drawable> LIZJ;
    public final Function2<QModel, Long, String> LIZLLL;
    public final Function1<QModel, DuxTextView.TextSpec> LJ;
    public final Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit> LJFF;
    public final Integer LJI;

    public C1345850l1A(IconShareOrientation orientation, String enterMethod, Function4 function4, Integer num) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = orientation;
        this.LIZIZ = enterMethod;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = function4;
        this.LJI = num;
    }
}
