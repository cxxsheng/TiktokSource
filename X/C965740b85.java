package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IMXPlanUrlModel;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965740b85 implements InterfaceC965750b86 {
    public final /* synthetic */ IMXPlanUrlModel LIZ;

    @Override // X.InterfaceC965750b86
    public final C965730b84 LIZ() {
        try {
            UrlModel normal = this.LIZ.getNormal();
            Intrinsics.checkNotNullExpressionValue(normal, "getNormal(...)");
            return new C965730b84(normal);
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$2", "getNormal", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.InterfaceC965750b86
    public final C965730b84 getHigh() {
        try {
            UrlModel high = this.LIZ.getHigh();
            Intrinsics.checkNotNullExpressionValue(high, "getHigh(...)");
            return new C965730b84(high);
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.IMSettingUtils$wrap$2", "getHigh", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public C965740b85(IMXPlanUrlModel iMXPlanUrlModel) {
        this.LIZ = iMXPlanUrlModel;
    }
}
