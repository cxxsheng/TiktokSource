package X;

import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908380ZdZ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!view.isShown()) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect.intersect(new Rect(0, 0, ScreenUtils.getScreenWidth(view.getContext()), ScreenUtils.getScreenHeight(view.getContext())));
    }
}
