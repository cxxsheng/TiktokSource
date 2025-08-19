package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03OR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OR implements InterfaceC1234520i7b {
    public static long b;
    public static final C03OR a = new C03OR();
    public static String c = "";

    @Override // X.InterfaceC1234520i7b
    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange() called with: tabId = ");
        sb.append(tabId);
        sb.append(", otherTabChangeInfo = ");
        sb.append(otherTabChangeInfo);
        ALog.i("DesktopAppTabChangeListener", StringBuilderCache.release(sb));
        b = System.currentTimeMillis();
        c = tabId;
    }
}
