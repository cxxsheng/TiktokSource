package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334840Cxj {
    public final Context LIZ;
    public View LIZIZ;
    public RecyclerView LIZJ;
    public View LIZLLL;
    public int LJ;
    public float LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public C334840Cxj(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        int iLIZIZ = C357840Dtj.LIZIZ(32);
        this.LJII = iLIZIZ;
        int screenWidth2 = ScreenUtils.getScreenWidth2(ctx);
        this.LJIIIIZZ = screenWidth2;
        this.LJI = (screenWidth2 - (iLIZIZ * 2)) / 2;
    }
}
