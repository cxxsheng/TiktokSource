package X;

import android.content.Context;
import com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21346618Yz {
    public final SplashAdInteractView LIZ;

    public C21346618Yz(Context context, C18ZP interactInfo, C18ZV interactListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interactInfo, "interactInfo");
        Intrinsics.checkNotNullParameter(interactListener, "interactListener");
        this.LIZ = new SplashAdInteractView(context, interactInfo, interactListener);
    }
}
