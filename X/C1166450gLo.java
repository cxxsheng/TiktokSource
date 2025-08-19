package X;

import android.content.Context;
import android.util.Pair;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import java.util.Arrays;

/* renamed from: X.0gLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166450gLo {
    public Pair<Integer, Integer> LIZ = new Pair<>(0, 0);
    public int LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        this.LIZ = new Pair<>(0, 0);
        this.LIZIZ = 0;
        this.LIZJ = false;
    }

    public static int LIZIZ(Context context) {
        return Arrays.hashCode(new Object[]{Float.valueOf(context.getResources().getConfiguration().fontScale), Integer.valueOf(ScreenUtils.getScreenWidth(context)), Integer.valueOf(ScreenUtils.getScreenHeight(context))});
    }
}
