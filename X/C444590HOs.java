package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.NotifyService;
import com.ss.android.message.log.LogService;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import java.util.Arrays;

/* renamed from: X.0HOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444590HOs {
    public static boolean LIZ(Context context, String str) {
        C444620HOv c444620HOv = new C444620HOv(NotifyService.class.getName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(":push");
        c444620HOv.LIZ.LIZJ = StringBuilderCache.release(sb);
        c444620HOv.LIZ(new C0HP0(Arrays.asList("com.ss.android.message.action.PUSH_SERVICE")));
        C444620HOv c444620HOv2 = new C444620HOv(LogService.class.getName());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(context.getPackageName());
        sb2.append(":push");
        String strRelease = StringBuilderCache.release(sb2);
        C444630HOw c444630HOw = c444620HOv2.LIZ;
        c444630HOw.LIZJ = strRelease;
        boolean zLIZLLL = C444640HOx.LIZLLL(context, str, "Push", Arrays.asList(c444620HOv.LIZ, c444630HOw));
        C444620HOv c444620HOv3 = new C444620HOv(PushMultiProcessSharedProvider.class.getName());
        c444620HOv3.LIZ.LIZJ = context.getPackageName();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(context.getPackageName());
        sb3.append(".push.SHARE_PROVIDER_AUTHORITY");
        String strRelease2 = StringBuilderCache.release(sb3);
        C444630HOw c444630HOw2 = c444620HOv3.LIZ;
        c444630HOw2.LJ = strRelease2;
        return C444640HOx.LIZ(context, str, "Push", Arrays.asList(c444630HOw2)) & zLIZLLL;
    }
}
