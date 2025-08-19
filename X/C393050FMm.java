package X;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393050FMm implements InterfaceC392610FKu {
    public final ClipboardManager LIZ;

    public C393050FMm(Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.LIZ = (ClipboardManager) systemService;
    }
}
