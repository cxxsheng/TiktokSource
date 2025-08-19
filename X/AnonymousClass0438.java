package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0438, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0438 {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(int i, String text, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new RecyclerView.LayoutParams(i, i2));
        frameLayout.setBackgroundColor(-65536);
        TextView textView = new TextView(context);
        textView.setText(text);
        textView.setTextSize(30.0f);
        frameLayout.addView(textView);
        return frameLayout;
    }
}
