package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1473690oLM implements InterfaceC1473590oLC {
    public final OpenPlatformContext a;
    public final C0IR0 b;
    public final InterfaceC1473630oLG c;
    public final C1473520oL5 d;

    @Override // X.InterfaceC1473590oLC
    public void onDestroy() {
    }

    public AbstractC1473690oLM(OpenPlatformContext openPlatformContext, C0IR0 condition, InterfaceC1473630oLG callback, C1473520oL5 prefHelper) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
        this.a = openPlatformContext;
        this.b = condition;
        this.c = callback;
        this.d = prefHelper;
    }
}
