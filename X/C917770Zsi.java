package X;

import android.content.Context;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917770Zsi {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C913390Zle.LIZJ(context);
        return new Pair(Integer.valueOf(((LiveScreenUtils.LIZLLL(context) - (C915890Zpg.LIZIZ(16) * 2)) - C915890Zpg.LIZIZ(8)) / 2), Integer.valueOf(C915890Zpg.LIZIZ(48)));
    }

    public static Pair LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C913390Zle.LIZJ(context);
        int iLIZLLL = ((LiveScreenUtils.LIZLLL(context) - (C915890Zpg.LIZIZ(19) * 2)) - (C915890Zpg.LIZIZ(10) * 3)) / 4;
        return new Pair(Integer.valueOf(iLIZLLL), Integer.valueOf(iLIZLLL + C915890Zpg.LIZIZ(23)));
    }

    public static Pair LIZ(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        C913390Zle.LIZJ(context);
        int iLIZLLL = ((LiveScreenUtils.LIZLLL(context) - (C915890Zpg.LIZIZ(19) * 2)) - C915890Zpg.LIZIZ(10)) / 2;
        if (z) {
            i = iLIZLLL;
        } else {
            i = (iLIZLLL * CameraPositionSearchWaitTime.DEFAULT) / 164;
        }
        return new Pair(Integer.valueOf(iLIZLLL), Integer.valueOf(i));
    }
}
