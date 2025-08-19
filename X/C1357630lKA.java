package X;

import com.ss.android.ugc.tools.repository.api.DownloadState;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357630lKA {
    public static final <KEY, RESULT, INFO> boolean LIZ(InterfaceC1357640lKB<KEY, RESULT, INFO> interfaceC1357640lKB, KEY key) {
        Intrinsics.checkNotNullParameter(interfaceC1357640lKB, "<this>");
        Pair<DownloadState, Boolean> pairLIZLLL = interfaceC1357640lKB.LIZLLL(key);
        if (pairLIZLLL != null) {
            DownloadState first = pairLIZLLL.getFirst();
            if (first == DownloadState.PENDING || first == DownloadState.START) {
                return true;
            }
            return false;
        }
        return false;
    }
}
