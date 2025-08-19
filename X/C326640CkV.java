package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326640CkV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        Object obj = 0;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("commerce_new_mall_inner_video", Integer.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vi.vid110", "get28newmal1inn1vid", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (((Number) obj).intValue() != 1) {
            return false;
        }
        return true;
    }
}
