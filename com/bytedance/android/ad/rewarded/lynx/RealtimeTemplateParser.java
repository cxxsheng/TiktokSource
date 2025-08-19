package com.bytedance.android.ad.rewarded.lynx;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.lynx.utils.GZipEncodeUtils;

/* loaded from: classes52.dex */
public class RealtimeTemplateParser {
    public static byte[] parse(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return GZipEncodeUtils.decompress(Base64.decode(str, 0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.ly.RealtimeTemplateParser", "pa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
