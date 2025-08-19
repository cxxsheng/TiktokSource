package X;

import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment5;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.SessionRootLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogicPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarLogic;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864250yVI {
    public static final List<AbstractC1864240yVH> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1864240yVH[]{MessagesFragment5.PreloadHandler.LJ, TitleBarLogic.TitleBarPreloader.LJ, C1857940yL7.LJ, TopOnlineLogic.TopOnlinePreloader.LJ, SessionListLogicPreloader.LJ, SessionRootLogic.SessionRootLogicPreloader.LJ});

    public static void LIZ(Fragment fragment, C1865970yY4 c1865970yY4) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RipsDslKt.scopedData(fragment, c1865970yY4, new ALambdaS920S0100000_36(fragment, 298));
        ViewTreeObserver viewTreeObserver = fragment.requireView().getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
        if (!C1865870yXu.LIZJ) {
            C1865870yXu.LIZJ = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserverOnPreDrawListenerC1020230cXy(viewTreeObserver));
        }
    }
}
