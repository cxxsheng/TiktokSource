package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19338310eQ {
    public static final void LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C192315105m.LIZLLL(content);
        if (C19381210lL.LIZJ()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("推人大卡片测试toast: ");
            sb.append(content);
            DmtToast.makeNegativeToast(applicationContext, StringBuilderCache.release(sb), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL).show();
        }
    }
}
