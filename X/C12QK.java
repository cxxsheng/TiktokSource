package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12QK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QK {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(ClientABTestKey key) {
        Object experimentValue;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            experimentValue = ExperimentManager.getExperimentValue(key.LIZ, key.LIZIZ, key.LIZJ, key.LIZLLL, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ab.HamletAbUtils", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("HamletAbUtils", "getValue", th);
            experimentValue = null;
        }
        if (experimentValue == null) {
            return key.LIZJ;
        }
        return experimentValue;
    }
}
