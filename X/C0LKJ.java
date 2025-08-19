package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LKJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKJ extends AbstractC533090Koi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LKJ(InterfaceC690560Qw7 cameraApiComponent) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
    }

    public final void LIZLLL(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("interface", "downloadModel");
        jSONObject.put("status", i2);
        jSONObject.put("model", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZJ(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, final int i, JSONObject requestJsonObject, Effect effect) throws JSONException {
        final String strOptString;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (TextUtils.equals("downloadModel", interfaceName) && (strOptString = requestJsonObject.optString("model")) != null) {
            if (StringsKt__StringsKt.isBlank(strOptString)) {
                C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectModelResolver", "fetchModelByName::modelName isBlank");
                LIZLLL(i, 1, strOptString);
            } else {
                DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, (String[]) CollectionsKt__CollectionsKt.mutableListOf(strOptString).toArray(new String[0]), new FetchResourcesListener() { // from class: X.0LKK
                    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                    public final void onSuccess() throws JSONException {
                        this.LIZ.LIZLLL(i, 0, strOptString);
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchResourcesWithModelNames::onSuccess, modelName=");
                        sb.append(strOptString);
                        C1G59.LIZLLL(c418520GMl, "EffectModelResolver", StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                    public final void onFailed(Exception exc) throws JSONException {
                        String message;
                        this.LIZ.LIZLLL(i, 1, strOptString);
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchResourcesWithModelNames::onFailed, modelName=");
                        sb.append(strOptString);
                        sb.append(", exception=");
                        if (exc != null) {
                            message = exc.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        C1G59.LIZLLL(c418520GMl, "EffectModelResolver", StringBuilderCache.release(sb));
                    }
                });
            }
        }
    }
}
