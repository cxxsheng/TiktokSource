package X;

import android.content.Context;
import android.util.TypedValue;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846230y2E {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public float LJFF;

    public C1846230y2E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = 3500;
        this.LJ = 1;
        this.LIZIZ = (int) TypedValue.applyDimension(1, 50.0f, context.getResources().getDisplayMetrics());
        int screenWidth = UIUtils.getScreenWidth(context) / 2;
        if (screenWidth > 0) {
            this.LIZJ = screenWidth;
        }
        this.LIZLLL = (int) TypedValue.applyDimension(1, 30.0f, context.getResources().getDisplayMetrics());
        this.LJFF = 1.0f;
        this.LJ = 1;
    }
}
