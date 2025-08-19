package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268510AXm extends AbstractC268500AXl<C0C8G> {
    public final Context LIZJ;

    @Override // X.AbstractC268500AXl
    public final InterfaceC268520AXn LIZ() {
        return new C313140C9d(this.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C268510AXm(Context context, MultiComponentManager lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = context;
    }
}
