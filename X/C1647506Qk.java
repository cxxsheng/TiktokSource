package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1647506Qk implements InterfaceC1647606Ql, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1647606Ql
    public final C1647406Qj LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1647406Qj(new WeakReference(((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getRecordLiveStream(context)));
    }

    @Override // X.InterfaceC1647606Ql
    public final C1481360oXj LIZ(Intent intent, Context context, InterfaceC1960407fL vsLiveStream) {
        C1647406Qj c1647406Qj;
        WeakReference<InterfaceC639450Ovs> weakReference;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vsLiveStream, "vsLiveStream");
        InterfaceC639450Ovs interfaceC639450Ovs = null;
        if ((vsLiveStream instanceof C1647406Qj) && (c1647406Qj = (C1647406Qj) vsLiveStream) != null && (weakReference = c1647406Qj.LIZ) != null) {
            interfaceC639450Ovs = weakReference.get();
        }
        return new C1481360oXj(intent, context, interfaceC639450Ovs);
    }
}
