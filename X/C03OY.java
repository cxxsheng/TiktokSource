package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03OY, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OY {
    public static final String LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static final void LIZ(int i, View view, Integer num) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        if (num != null) {
            i = num.intValue();
        }
        layoutParams.height = i;
    }
}
