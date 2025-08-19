package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20849216bX {
    public final int LIZ;
    public final Context LIZIZ;
    public LinearLayout LIZJ;
    public TextView LIZLLL;
    public View LJ;
    public int LJFF;
    public String LJI;
    public String LJII;
    public final ArrayList<C20849316bY> LJIIIIZZ;

    public C20849216bX(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 2;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = new ArrayList<>();
        this.LIZIZ = context;
    }

    public final void LIZ(String dialogItemName, float f, float f2, Runnable dialogItemClick) {
        Intrinsics.checkNotNullParameter(dialogItemName, "dialogItemName");
        Intrinsics.checkNotNullParameter(dialogItemClick, "dialogItemClick");
        this.LJIIIIZZ.add(new C20849316bY(dialogItemName, f, f2, dialogItemClick));
    }
}
