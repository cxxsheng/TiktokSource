package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018880cVn {
    public InterfaceC1914290zo0 LIZ;

    public final View LIZ(Context context, int i, ViewGroup root) {
        View viewLIZ;
        InterfaceC1914290zo0 interfaceC1914290zo0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        try {
            interfaceC1914290zo0 = this.LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.op.GoodsDetailInflaterManager", "infv", "java/lang/Exception", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZIZ(e);
        }
        if (interfaceC1914290zo0 != null) {
            viewLIZ = interfaceC1914290zo0.LIZ(i);
        } else {
            viewLIZ = null;
        }
        if (viewLIZ == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, root, false);
        }
        return viewLIZ;
    }
}
