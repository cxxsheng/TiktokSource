package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247481Cr9 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C2247481Cr9(Context context) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        int screenHeight = UIUtils.getScreenHeight(context);
        this.LIZ = screenHeight;
        if (screenWidth * 17 > screenHeight * 10) {
            z = true;
        } else {
            z = false;
        }
        this.LIZIZ = z;
        if (screenHeight < UIUtils.dip2Px(context, 800.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZJ = z2;
        this.LIZLLL = PadCommonServiceImpl.LIZJ().isPad() && screenWidth > screenHeight;
    }
}
