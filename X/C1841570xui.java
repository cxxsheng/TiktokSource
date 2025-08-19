package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0xui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841570xui {
    public Drawable LIZ;
    public final Function1<? super ImageView, Unit> LIZIZ;
    public final Function1<? super Context, ? extends View> LIZJ;
    public final Integer LIZLLL;

    public C1841570xui(Drawable drawable, Function1 function1, int i) {
        drawable = (i & 1) != 0 ? null : drawable;
        function1 = (i & 4) != 0 ? null : function1;
        this.LIZ = drawable;
        this.LIZIZ = null;
        this.LIZJ = function1;
        this.LIZLLL = null;
    }
}
