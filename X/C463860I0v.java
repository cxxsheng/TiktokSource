package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.bytedance.user.engagement.service.model.DonationType;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0I0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463860I0v {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONArray LIZ(InterfaceC463870I0w provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        JSONArray jSONArrayLIZ = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDonationData:");
            sb.append(provider.getFeatureName());
            C463080Hz5.LIZ("xiaoyi_donation_smp", StringBuilderCache.release(sb));
            if (SettingsManager.getInstance().getBooleanValue("xiaoyi_donation_in_sub_process", false)) {
                C463400Hzb c463400Hzb = new C463400Hzb(provider.getFeatureName(), null, provider.LIZIZ(), DonationTiming.SUB_START, null, null);
                int i = C463230HzK.LIZ;
                C0I0L c0i0lRequestCardShowData = C463200HzH.LIZ.LIZIZ().requestCardShowData(c463400Hzb);
                if (c0i0lRequestCardShowData == null) {
                    C463080Hz5.LIZ("xiaoyi_donation_smp", "messageBody is null, return");
                }
                if (c0i0lRequestCardShowData == null) {
                    return null;
                }
                jSONArrayLIZ = provider.LIZ(c0i0lRequestCardShowData);
                return jSONArrayLIZ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.xia.smp.smp1", "gdond", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDonationData error: ");
            sb2.append(e.getMessage());
            C463080Hz5.LIZIZ("xiaoyi_donation_smp", StringBuilderCache.release(sb2));
        }
        C463080Hz5.LIZ("xiaoyi_donation_smp", "getDonationData: return null");
        return jSONArrayLIZ;
    }

    public static JSONArray LIZIZ(InterfaceC463870I0w provider, InterfaceC463880I0x interfaceC463880I0x, String str) {
        DonationTiming donationTimingLIZ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        JSONArray jSONArrayLIZ = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDonationData:");
            sb.append(provider.getFeatureName());
            C463080Hz5.LIZ("xiaoyi_donation_smp", StringBuilderCache.release(sb));
            String jSONString = FormatExtensionKtKt.toJSONString(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(provider.getFeatureName(), str)));
            String featureName = provider.getFeatureName();
            DonationType donationTypeLIZIZ = provider.LIZIZ();
            if (interfaceC463880I0x == null || (donationTimingLIZ = interfaceC463880I0x.LIZ()) == null) {
                donationTimingLIZ = DonationTiming.MAIN_BACKGROUND;
            }
            C463400Hzb c463400Hzb = new C463400Hzb(featureName, null, donationTypeLIZIZ, donationTimingLIZ, "3", jSONString);
            int i = C463230HzK.LIZ;
            C0I0L c0i0lRequestCardShowData = C463200HzH.LIZ.LIZIZ().requestCardShowData(c463400Hzb);
            if (c0i0lRequestCardShowData == null) {
                C463080Hz5.LIZ("xiaoyi_donation_smp", "messageBody is null, return");
            }
            if (c0i0lRequestCardShowData == null) {
                return null;
            }
            jSONArrayLIZ = provider.LIZ(c0i0lRequestCardShowData);
            return jSONArrayLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.xia.smp.smp1", "gdondfser1v3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDonationData error: ");
            sb2.append(e.getMessage());
            C463080Hz5.LIZIZ("xiaoyi_donation_smp", StringBuilderCache.release(sb2));
            C463080Hz5.LIZ("xiaoyi_donation_smp", "getDonationData: return null");
            return jSONArrayLIZ;
        }
    }
}
