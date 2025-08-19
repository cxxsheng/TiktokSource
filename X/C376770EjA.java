package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376770EjA {
    public boolean LIZ;
    public final Set<String> LIZIZ = Collections.synchronizedSet(new LinkedHashSet());

    public final void LIZ(String table, boolean z) {
        Intrinsics.checkNotNullParameter(table, "table");
        InterfaceC377340Ek5 interfaceC377340Ek5LIZLLL = LocalizeLog.LIZLLL(table);
        C376880EjL c376880EjL = C376880EjL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTableSyncingState, ");
        sb.append(table);
        sb.append(' ');
        sb.append(z);
        interfaceC377340Ek5LIZLLL.LIZ(c376880EjL, StringBuilderCache.release(sb));
        if (z) {
            this.LIZIZ.add(table);
        } else {
            this.LIZIZ.remove(table);
        }
    }
}
