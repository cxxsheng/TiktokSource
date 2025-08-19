package X;

import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1971007h3 {
    public static void LIZ(InterfaceC1971107h4 interfaceC1971107h4, DoubleClickResult result) {
        C08F9 c08f9 = (C08F9) interfaceC1971107h4;
        c08f9.getClass();
        String enterFrom = c08f9.LJ.getEnterFrom(true);
        Aweme aweme = c08f9.LIZ;
        String str = c08f9.LIZIZ;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Task.callInBackground(new CallableC651102Ze(aweme, result, enterFrom, str));
    }
}
