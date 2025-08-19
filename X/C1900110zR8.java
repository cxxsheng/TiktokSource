package X;

import Y.ACallableS424S0100000_37;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;

/* renamed from: X.0zR8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900110zR8 {
    public final Context LIZ;
    public final String LIZIZ;

    public C1900110zR8(LynxContext lynxContext, String str) {
        this.LIZ = lynxContext.getApplicationContext();
        this.LIZIZ = str;
    }

    public static C1904500zYD LIZ(LynxContext lynxContext, String str) {
        try {
            return new C1904500zYD(new ACallableS424S0100000_37(new C1900110zR8(lynxContext, str), 10));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.lot.xutil.NetworkFetcher", "fet", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to fetch ");
            sb.append(str);
            sb.append(". Failed with ");
            sb.append(e.toString());
            StringBuilderCache.release(sb);
            return null;
        }
    }
}
