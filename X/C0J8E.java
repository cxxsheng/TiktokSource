package X;

import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J8E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J8E {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext appContext, boolean z, boolean z2, C0J8M callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C484160Irz.LIZ.getClass();
        C0J8I c0j8i = new C0J8I(appContext);
        c0j8i.LIZJ = true;
        c0j8i.LIZIZ = callback;
        BdpThreadUtil.runOnWorkThread(new C0J8F(c0j8i, z, z2, callback));
    }
}
