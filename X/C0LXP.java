package X;

import android.content.res.Resources;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXP {
    public static final String LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("class:");
        sb2.append(th.getClass().getSimpleName());
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("msg:");
        sb3.append(th.getMessage());
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void LIZIZ(View view, String text) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        String string = view.getContext().getResources().getString(R.string.__res_0x7f110ec0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(text);
        sb.append(' ');
        sb.append(string);
        view.setContentDescription(StringBuilderCache.release(sb));
    }
}
