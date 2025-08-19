package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.frequency.GlobalFrequencyMob$requestServerToRecodeEvent$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0VmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811960VmR {
    public static final HashSet<String> LIZ = new HashSet<>();

    public static void LIZ(DesktopRequestData requestData, String status) {
        C1111010euO c1111010euO;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(status, "status");
        try {
            c1111010euO = (C1111010euO) SettingsManager.getInstance().getValueSafely("ug_enter_from_frequency_check_setting", C1111010euO.class, C811980VmT.LIZ);
            if (c1111010euO == null) {
                c1111010euO = new C1111010euO();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.fre3.des11", "gchset", "java/lang/Exception", ProfileManager.VERSION);
            c1111010euO = new C1111010euO();
        }
        Iterator<C811970VmS> it = c1111010euO.LIZ().iterator();
        while (it.hasNext()) {
            C811970VmS next = it.next();
            if (Intrinsics.areEqual(next.LIZIZ(), requestData.LIZ) && Intrinsics.areEqual(next.LIZ(), requestData.getEnterFrom())) {
                return;
            }
        }
        int iHashCode = status.hashCode();
        if (iHashCode != -1367724422) {
            if (iHashCode != 3529469) {
                if (iHashCode != 94756344 || !status.equals("close")) {
                    return;
                }
            } else {
                if (!status.equals("show")) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GlobalFrequencyMob$requestServerToRecodeEvent$1(requestData, "show", null), 2, null);
                return;
            }
        } else if (!status.equals("cancel")) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GlobalFrequencyMob$requestServerToRecodeEvent$1(requestData, "exit", null), 2, null);
    }
}
