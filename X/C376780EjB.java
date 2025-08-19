package X;

import com.ss.android.ugc.aweme.localize.core.sync.LocalizeSyncManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376780EjB implements InterfaceC377060Ejd {
    @Override // X.InterfaceC377060Ejd
    public final void onFinish(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        LocalizeSyncManager.LIZIZ.LIZ(table, false);
    }

    @Override // X.InterfaceC377060Ejd
    public final void onStart(String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        LocalizeSyncManager.LIZIZ.LIZ(table, true);
    }
}
