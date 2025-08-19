package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463230HzK {
    public static final /* synthetic */ int LIZ = 0;

    static {
        LIZ();
    }

    public static void LIZ() {
        C463120Hz9 c463120Hz9 = new C463120Hz9();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c463120Hz9.LIZ = appContextManager.getAppId();
        c463120Hz9.LJFF = appContextManager.getAppName();
        c463120Hz9.LJ(appContextManager.getChannel());
        c463120Hz9.LJFF((int) appContextManager.getUpdateVersionCode());
        c463120Hz9.LJI((int) appContextManager.getVersionCode());
        c463120Hz9.LJII(appContextManager.getVersionName());
        C463220HzJ c463220HzJ = new C463220HzJ(appContextManager.getApplicationContext(), c463120Hz9, new InterfaceC463320HzT() { // from class: X.0HzM
            @Override // X.InterfaceC463320HzT
            public final void LIZ(String eventName, JSONObject params) throws JSONException {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C463080Hz5.LIZ("UserEngagementEventAbility", "report event:" + eventName + " params:" + params);
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                if (ToolUtils.LJJIIZ(appContextManager2.getApplicationContext())) {
                    PushLog.onEventV3(appContextManager2.getApplicationContext(), eventName, params);
                } else {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.globalsearch.GlobalSearchManager", "com.ss.android.ugc.aweme.globalsearch.GlobalSearchManager$initUserEngagement$configuration$1", "eventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            }
        }, new InterfaceC455950Hna() { // from class: X.0HzO
            @Override // X.InterfaceC455950Hna
            public final Map<String, String> LIZ() {
                return C0VZG.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            }
        }, new InterfaceC457220Hpd() { // from class: X.0HzS
            @Override // X.InterfaceC457220Hpd
            public final boolean isUserAgreePrivacyPolicy() {
                return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            }
        });
        Context context = c463220HzJ.LIZ;
        C463120Hz9 c463120Hz92 = c463220HzJ.LIZIZ;
        boolean z = c463220HzJ.LJ;
        String str = c463220HzJ.LIZJ;
        InterfaceC463320HzT interfaceC463320HzT = c463220HzJ.LJFF;
        C463200HzH.LIZ.LIZLLL(new C463210HzI(context, c463220HzJ.LJI, interfaceC463320HzT, c463220HzJ.LJIIIIZZ, c463220HzJ.LJII, c463120Hz92, str, false, z));
    }
}
