package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.Callback;
import com.bytedance.ies.bullet.core.kit.bridge.IBridge3Registry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517380pTp implements InterfaceC1517400pTr {
    public BulletContext LIZ;
    public final ConcurrentHashMap<String, InterfaceC1508420pFN<JSONObject>> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZ(String str) {
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "._handleMessageFromToutiao(", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "__pia_jsb2_glue__", false, 2, (Object) null)) {
            try {
                JSONObject jSONObject = new JSONObject(StringsKt__StringsKt.substringBeforeLast$default(StringsKt__StringsKt.substringAfter$default(str, "._handleMessageFromToutiao(", (String) null, 2, (Object) null), ")", (String) null, 2, (Object) null));
                String string = JSONObjectProtectorUtils.getString(jSONObject, "__callback_id");
                if (string == null) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__params");
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("__data")) {
                        jSONObjectOptJSONObject.put("data", jSONObjectOptJSONObject.get("__data"));
                    }
                } else {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObjectOptJSONObject.put("code", -4);
                    jSONObjectOptJSONObject.put("msg", "[GLUE] invalid result format!");
                }
                InterfaceC1508420pFN<JSONObject> interfaceC1508420pFNRemove = this.LIZIZ.remove(string);
                if (interfaceC1508420pFNRemove != null) {
                    interfaceC1508420pFNRemove.accept(jSONObjectOptJSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.web.pi.pia4", "trintwor2brcal1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1517400pTr
    public final void LIZJ(String str, JSONObject jSONObject, C1517460pTx c1517460pTx) throws JSONException {
        IBridge3Registry bridge3Registry;
        try {
            if (str != null && jSONObject != null) {
                String strOptString = jSONObject.optString("__callback_id");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("__pia_jsb2_glue__");
                sb.append(strOptString);
                this.LIZIZ.put(StringBuilderCache.release(sb), c1517460pTx);
                BulletContext bulletContext = this.LIZ;
                if (bulletContext != null && (bridge3Registry = bulletContext.getBridge3Registry()) != null) {
                    bridge3Registry.handle(str, jSONObject, new Callback() { // from class: X.0pTq
                        @Override // com.bytedance.ies.bullet.core.kit.bridge.Callback
                        public final void invoke(Object... args) {
                            Intrinsics.checkNotNullParameter(args, "args");
                        }
                    });
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", -3);
            c1517460pTx.accept(jSONObject2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.web.pi.pia4", "owor2brcal", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
