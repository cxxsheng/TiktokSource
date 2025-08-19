package X;

import Y.AObjectS186S0200000_9;
import Y.AObjectS491S0100000_9;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;

/* renamed from: X.0GtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C434060GtN {
    public static void LIZ(Context context, InterfaceC433860Gt3 interfaceC433860Gt3) {
        if (!(context instanceof FragmentActivity)) {
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reuse mv is not fragment activity:");
            sb.append(context);
            C1G59.LJI(c433190Gry, StringBuilderCache.release(sb));
            interfaceC433860Gt3.LIZIZ();
            return;
        }
        CreativePermissionManager.LIZIZ(context, 11, new AObjectS491S0100000_9(interfaceC433860Gt3, 1), new AObjectS186S0200000_9(context, interfaceC433860Gt3, 0));
    }
}
