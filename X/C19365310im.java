package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19365310im {
    public final int LIZ;
    public final boolean LIZIZ;

    public C19365310im(Context context) {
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
