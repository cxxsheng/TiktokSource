package X;

import O.O;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;

/* renamed from: X.0Pxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666000Pxb {
    public static final ClientUIInfo LIZ(String str) {
        ClientUIInfo clientUIInfo = null;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    ClientUIInfo clientUIInfo2 = (ClientUIInfo) GsonHelper.get().fromJson(str, new TypeToken<ClientUIInfo>() { // from class: X.0PyC
                    }.getType());
                    try {
                        ALogger.i("ClientUIUtil", O.C("clientUiInfo = ", str));
                        return clientUIInfo2;
                    } catch (Exception e) {
                        e = e;
                        clientUIInfo = clientUIInfo2;
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.ut.ClientUIInfoUtilKt", "parseClientUIInfo", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("ClientUIUtil", "parse ui_feature_list error!", e);
                        return clientUIInfo;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return null;
    }
}
