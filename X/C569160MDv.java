package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569160MDv {
    public static final int[] LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return new int[]{view.getWidth(), view.getHeight(), iArr[0], iArr[1]};
    }

    public static final String LIZIZ(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width: ");
        sb.append(iArr[0]);
        sb.append(", height: ");
        sb.append(iArr[1]);
        sb.append(", location x: ");
        sb.append(iArr[2]);
        sb.append(", location y: ");
        sb.append(iArr[3]);
        return StringBuilderCache.release(sb);
    }
}
