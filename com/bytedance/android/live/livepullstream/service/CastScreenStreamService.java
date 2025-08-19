package com.bytedance.android.live.livepullstream.service;

import X.C075Z;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.livepullstream.api.ICastScreenStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.model.c;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CastScreenStreamService implements ICastScreenStreamService {
    public CastScreenStreamService() {
        ServiceManager.registerService(ICastScreenStreamService.class, this);
    }

    @Override // com.bytedance.android.live.livepullstream.api.ICastScreenStreamService
    public C075Z getLiveStreamWrapper(final JSONObject streamInfoObject) {
        Intrinsics.checkNotNullParameter(streamInfoObject, "streamInfoObject");
        return new C075Z(streamInfoObject) { // from class: X.0GuO
            public final JSONObject LIZ;
            public final c LIZIZ;

            @Override // X.C075Z
            public final String LIZJ(String str) {
                c cVar = this.LIZIZ;
                if (cVar != null) {
                    return cVar.LJFF(str, "flv", "main");
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(streamInfoObject, "streamInfoObject");
                this.LIZ = streamInfoObject;
                this.LIZIZ = new c(streamInfoObject);
            }

            @Override // X.C075Z
            public final String LIZ(String resolutionKey) {
                String strLJIIIIZZ;
                Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
                c cVar = this.LIZIZ;
                if (cVar == null || (strLJIIIIZZ = cVar.LJIIIIZZ(resolutionKey, "main")) == null) {
                    return "";
                }
                return strLJIIIIZZ;
            }

            @Override // X.C075Z
            public final String LIZIZ(String str) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("flv")) {
                    try {
                        JSONObject jSONObjectOptJSONObject = JSONObjectProtectorUtils.getJSONObject(this.LIZ, "data").optJSONObject(str);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optJSONObject("main").optString("flv");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            return strOptString;
                        }
                        return "";
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.pl.LiveStreamWrapper", "getStreamUrlForResolutionV2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return "";
                    }
                }
                return "";
            }
        };
    }
}
