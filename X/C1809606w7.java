package X;

import android.content.res.Configuration;
import android.view.View;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1809606w7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, Configuration config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (FoldScreenUtils.LIZJ(config) == 0) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
    }
}
