package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533400KpD extends AbstractC533250Koy {
    public final String LIZIZ;

    @Override // X.InterfaceC714720Rtz
    public final String LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533400KpD(InterfaceC533260Koz genericEffectMessageSender) {
        super(genericEffectMessageSender);
        Intrinsics.checkNotNullParameter(genericEffectMessageSender, "genericEffectMessageSender");
        this.LIZIZ = "request_cookie";
    }

    @Override // X.InterfaceC714720Rtz
    public final boolean LIZJ(C533270Kp0 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Intrinsics.areEqual(AbstractC533250Koy.LIZLLL(message), "cookie");
    }

    @Override // X.InterfaceC714720Rtz
    public final void LIZIZ(C533270Kp0 message) throws JSONException {
        String strOptString;
        int i;
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObjectOptJSONObject = AbstractC533250Koy.LJ(message).optJSONObject("body");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("url");
        } else {
            strOptString = null;
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEffectMessage::url = ");
        sb.append(strOptString);
        C1G59.LIZLLL(c418520GMl, "EffectCookieResolver", StringBuilderCache.release(sb));
        if (strOptString != null) {
            try {
                ((C533420KpF) C2317371Fga.LJJ).getClass();
                String strLIZIZ = C1280830jKI.LIZIZ(strOptString);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleEffectMessage::cookie = ");
                sb2.append(strLIZIZ);
                C1G59.LIZLLL(c418520GMl, "EffectCookieResolver", StringBuilderCache.release(sb2));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("interface", "cookie");
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject.put("status", i);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", strOptString);
                jSONObject2.put("cookie", strLIZIZ);
                jSONObject.put("body", jSONObject2);
                long j = message.LIZJ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                AbstractC533250Koy.LJFF(this, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, message.LJ, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mes.ha.gen26", "hefme", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
