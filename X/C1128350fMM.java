package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128350fMM {
    public static final C1128350fMM LIZ = new C1128350fMM();
    public static final C1128360fMN LIZIZ = new C1128360fMN(0);

    public final synchronized C1128360fMN LIZ() {
        C1128360fMN c1128360fMN;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCellEvents ");
        c1128360fMN = LIZIZ;
        sb.append(c1128360fMN);
        ALog.i("AllowancePendantCenter", StringBuilderCache.release(sb));
        return c1128360fMN;
    }

    public final synchronized void LIZIZ(Function1<? super C1128360fMN, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1128360fMN c1128360fMN = LIZIZ;
        synchronized (c1128360fMN) {
            block.invoke(c1128360fMN);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send ");
        sb.append(c1128360fMN);
        ALog.i("AllowancePendantCenter", StringBuilderCache.release(sb));
    }
}
