package X;

import android.content.Intent;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21703419q1 {
    public static void LIZ(String str) {
        Intent intent = new Intent();
        intent.setAction(C21706919qa.LIZ);
        intent.putExtra("info", str);
        TTWebContext.getInstance().LIZ.sendBroadcast(intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BroadcastInfo: ");
        sb.append(str);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
    }
}
