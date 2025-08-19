package X;

import android.content.Context;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14r7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20436214r7 implements InterfaceC20437014rF {
    public final InterfaceC20437014rF LIZ;

    @Override // X.InterfaceC20437014rF
    public final IMProxyMonitor LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC20437014rF
    public final IMProxyOptions LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC20437014rF
    public final IIMSdkClient LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC20437014rF
    public final Context getContext() {
        return this.LIZ.getContext();
    }

    public C20436214r7(InterfaceC20437014rF pigeonExtendContext) {
        Intrinsics.checkNotNullParameter(pigeonExtendContext, "pigeonExtendContext");
        this.LIZ = pigeonExtendContext;
    }
}
