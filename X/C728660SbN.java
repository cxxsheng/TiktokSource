package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728660SbN {
    public static final void LIZ(C743860Szt c743860Szt) throws Throwable {
        Intrinsics.checkNotNullParameter(c743860Szt, "<this>");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        ToolsLogUtil.e(c418520GMl, "checkFakeFeedViewState");
        if (c743860Szt.getMFakeFeedView() != null) {
            return;
        }
        ToolsLogUtil.e(c418520GMl, "create fake view");
        C728540SbB c728540SbB = new C728540SbB();
        Context context = c743860Szt.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C728730SbU c728730SbUCreate = c728540SbB.create(context);
        c743860Szt.setMFakeFeedView(c728730SbUCreate);
        c728730SbUCreate.getContentView();
        c743860Szt.addView(c728730SbUCreate);
    }
}
