package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12TM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TM {
    @JvmStatic
    public static final void LIZ(String triggerType, String clearType, String str) {
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(clearType, "clearType");
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "trigger_type", triggerType);
        FragmentBundleDataDelegateKt.put(bundle, "clear_type", clearType);
        FragmentBundleDataDelegateKt.put(bundle, "clear_list", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hamlet_cache_clear_trigger", bundle, "com.ss.android.ugc.aweme.hamlet.impl.cache.ResCacheTrack", "com.ss.android.ugc.aweme.hamlet.impl.cache.ResCacheTrack", "reportClearCache", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2, boolean z) {
        try {
            Uri uri = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            str2 = ExtKt.removeQuery(uri);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.ResCacheTrack", "reportLoadRes", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(str)) {
            str = Md5Utils.hexDigest(str2);
        }
        FragmentBundleDataDelegateKt.put(bundle, "res_id", str);
        FragmentBundleDataDelegateKt.put(bundle, "res_url", str2);
        FragmentBundleDataDelegateKt.put(bundle, "is_hit_cache", Integer.valueOf(z ? 1 : 0));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hamlet_api_load_res_result", bundle, "com.ss.android.ugc.aweme.hamlet.impl.cache.ResCacheTrack", "com.ss.android.ugc.aweme.hamlet.impl.cache.ResCacheTrack", "reportLoadRes", "(Ljava/lang/String;Ljava/lang/String;Z)V", ProfileManager.VERSION);
    }
}
