package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ComposeView;
import com.GlobalProxyLancet;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389830FAc extends AbstractC389840FAd {
    public static ComposeView LIZIZ(Context context, C389810FAa env) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(env, "env");
        ComposeView composeView = new ComposeView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(composeView, new ViewGroup.LayoutParams(-1, -2));
        composeView.setContent(new ComposableLambdaImpl(-1021115341, new ALambdaS945S0100000_8(env, 26), true));
        return composeView;
    }

    public final ComposeView LIZ(Context context, C384450EvY environment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(environment, "environment");
        ComposeView composeView = new ComposeView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(composeView, new ViewGroup.LayoutParams(-1, -2));
        composeView.setContent(new ComposableLambdaImpl(965926643, new ALambdaS945S0100000_8(environment, 25), true));
        return composeView;
    }

    public final ComposeView LIZJ(Context context, LiveTabSkylightEnvironment environment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(environment, "environment");
        ComposeView composeView = new ComposeView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(composeView, new ViewGroup.LayoutParams(-1, -2));
        composeView.setContent(new ComposableLambdaImpl(-1458272350, new ALambdaS945S0100000_8(environment, 28), true));
        return composeView;
    }
}
