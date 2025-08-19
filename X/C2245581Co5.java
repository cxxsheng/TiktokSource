package X;

import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ColdLaunchFriendsOnlineSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImColdStartFriendsOnlineNotifyExperiment;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

/* renamed from: X.1Co5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245581Co5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        if (!C1754140vdh.LIZJ(null) && ((Number) ColdLaunchFriendsOnlineSwitchSettings.LIZ.getValue()).intValue() == 1) {
            ImColdStartFriendsOnlineNotifyExperiment.LIZ.getClass();
            if (!((C2245621Co9) ImColdStartFriendsOnlineNotifyExperiment.LIZJ.getValue()).LIZ) {
                return;
            }
            SmartClientManager.INSTANCE.registerAttributeProvider("innerpush_universal_trigger_status_check", AFLambdaS407S0000000_48.get$arr$(60));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.innerpush.api.model.CheckResult LIZ() {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245581Co5.LIZ():com.ss.android.ugc.aweme.innerpush.api.model.CheckResult");
    }
}
