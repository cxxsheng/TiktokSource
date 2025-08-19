package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247511CrC {
    public final int LIZ;
    public final boolean LIZIZ;

    public C2247511CrC(Context context) {
        boolean z;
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
    }
}
