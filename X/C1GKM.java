package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKM, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKM implements InterfaceC315730CJc {
    public final Context LIZ;

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new C1I6D(this, interfaceC315720CJb);
    }

    public C1GKM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
