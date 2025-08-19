package X;

import com.ss.android.ugc.aweme.player.sdk.smart.ISmartFeature;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IO5, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IO5 extends AbstractC8145030a {
    public static final C1IO5 c = new C1IO5();
    public static final String d = "network_speed";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C886603Rt<Value> c886603Rt = this.a;
        ISmartFeature.Companion.getClass();
        c886603Rt.LIZ(String.valueOf(C13M6.LIZ().getFeature("cur_speed")));
    }
}
