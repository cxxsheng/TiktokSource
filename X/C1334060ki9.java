package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ki9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334060ki9 {
    @JvmStatic
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int screenWidth = UIUtils.getScreenWidth(context);
        if (screenWidth == 0) {
            return;
        }
        C1334050ki8.LIZ = screenWidth;
        UIUtils.dip2Px(context, 32.0f);
        if (C1334050ki8.LIZ == 0) {
            LIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        UIUtils.dip2Px(context, 44.0f);
        C1334050ki8.LIZIZ = (int) (ScreenUtils.getScreenHeight(context) * 0.73d);
        C1334050ki8.LIZJ = (int) (ScreenUtils.getScreenHeight(context) * 0.9d);
    }
}
