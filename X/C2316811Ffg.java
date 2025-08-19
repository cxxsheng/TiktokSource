package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectQRCode;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.PlatformEffect;
import com.ss.ugc.effectplatform.model.net.ScanQRCodeResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Ffg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316811Ffg extends BaseNetworkTask<ScanQRCodeResponse.DataNode, ScanQRCodeResponse> {
    public final EffectConfig LJIILLIIL;
    public final EffectQRCode LJIIZILJ;
    public final String LJIJ;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        String str;
        HashMap map = new HashMap();
        String str2 = this.LJIILLIIL.LIZJ;
        if (str2 != null) {
            map.put("sdk_version", str2);
        }
        IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
        if (iJsonConverter != null) {
            C1986007jT c1986007jT = (C1986007jT) iJsonConverter.LIZ.convertJsonToObj(this.LJIIZILJ.getQrCodeText(), C1986007jT.class);
            if (c1986007jT != null && (str = c1986007jT.LIZ) != null) {
                String strEncode = URLEncoder.encode(str);
                if (strEncode == null) {
                    strEncode = "";
                }
                map.put("sec_id", strEncode);
            }
        }
        String str3 = this.LJIILLIIL.LJIILJJIL;
        if (str3 != null) {
            map.put("aid", str3);
        }
        return new NetRequest(C423000GbX.LIZ(map, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/tidyEffect/secId"), null, HTTPMethod.GET, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, ScanQRCodeResponse.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2316811Ffg(EffectConfig effectConfig, EffectQRCode effectQRCode, String taskId) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskId, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(effectQRCode, "effectQRCode");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = effectQRCode;
        this.LJIJ = taskId;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        PlatformEffect effect;
        Effect effect2;
        ScanQRCodeResponse result = (ScanQRCodeResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        ScanQRCodeResponse.DataNode data = result.getData();
        if (data != null && (effect = data.getEffect()) != null && (effect2 = effect.toEffect(data.getUrl_prefix())) != null) {
            effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
            String str = this.LJIILLIIL.LJIIIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(effect2);
            c2314821FcT.getClass();
            C2314821FcT.LJ(str, listListOf);
            LJIIIIZZ(new ALambdaS575S0200000_50(this, effect2, 105));
        }
    }
}
