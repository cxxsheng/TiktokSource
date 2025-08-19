package X;

import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PT0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PT0 {
    public static KSongOrderSongDialog LIZ(C0PT0 c0pt0, InterfaceC655010Pfs interfaceC655010Pfs, BaseFirstLevelTabManager kSongBaseFirstLevelTabManager, Function0 function0, int i) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        c0pt0.getClass();
        Intrinsics.checkNotNullParameter(kSongBaseFirstLevelTabManager, "kSongBaseFirstLevelTabManager");
        return new KSongOrderSongDialog(interfaceC655010Pfs, kSongBaseFirstLevelTabManager, null, function0);
    }
}
