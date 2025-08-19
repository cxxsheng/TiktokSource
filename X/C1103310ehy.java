package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103310ehy extends AbstractC1103300ehx<Boolean> implements InterfaceC1102404Ct {
    public C1103310ehy() {
        Boolean bool = Boolean.FALSE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowStateChange:");
        sb.append(bool);
        ALog.i("CoinPendantShowingState", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(getValue(), bool)) {
            LIZ(bool);
        }
    }

    @Override // X.AbstractC1103300ehx, X.InterfaceC1103330ei0
    public final void setValue(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowStateChange:");
        sb.append(bool);
        ALog.i("CoinPendantShowingState", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(getValue(), bool)) {
            super.setValue(bool);
        }
    }
}
