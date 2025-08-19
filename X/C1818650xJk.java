package X;

import com.bytedance.android.xrsdk.api.host.bus.IXQBus;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0xJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818650xJk implements IXQBus {
    public static final C1818650xJk LIZ = new C1818650xJk();

    @Override // com.bytedance.android.xrsdk.api.host.bus.IXQBus
    public final void LIZ(Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        EventBus.getDefault().post(any);
    }
}
