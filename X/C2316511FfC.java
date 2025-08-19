package X;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.scene.Scene;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.ConvertOidToUrlResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316511FfC extends BaseNetworkTask<ConvertOidToUrlResponse, ConvertOidToUrlResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final List<String> LJIJI;
    public final Map<String, String> LJIJJ;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIJJI() {
        return BuildConfig.VERSION_CODE;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIL() {
        return this.LJIILLIIL.LJIJ;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, this.LJIJ);
        IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
        if (iJsonConverter != null) {
            String strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(this.LJIJI);
            if (strConvertObjToJson != null) {
                map.put("object_ids", strConvertObjToJson);
            }
        }
        Map<String, String> map2 = this.LJIJJ;
        if (map2 != null) {
            map.putAll(map2);
        }
        return new NetRequest(C423000GbX.LIZ(map, this.LJIIZILJ), null, HTTPMethod.GET, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, ConvertOidToUrlResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
        super.LJIILL(str, str2, exceptionResult);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2316511FfC(EffectConfig effectConfig, String url, String scene, List oidList, String taskFlag) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(oidList, "oidList");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = url;
        this.LJIJ = scene;
        this.LJIJI = oidList;
        this.LJIJJ = null;
    }
}
