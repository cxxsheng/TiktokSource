package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0G5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414030G5e {
    public final String LIZ;
    public final Keva LIZIZ;

    public final JSONObject LIZ() {
        boolean z;
        String stringJustDisk = this.LIZIZ.getStringJustDisk(this.LIZ, "");
        Intrinsics.checkNotNullExpressionValue(stringJustDisk, "keva.getStringJustDisk(configKey, \"\")");
        if (stringJustDisk.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            return new JSONObject(stringJustDisk);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.pri7.original.Config", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public C414030G5e(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = "data";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applog_priority_origin@");
        sb.append(appId);
        sb.append("_config");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(\"applog_priority…ants.MODE_SINGLE_PROCESS)");
        this.LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }
}
