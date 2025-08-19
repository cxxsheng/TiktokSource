package X;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.net.ModfifyFavoriteResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315941FeH extends BaseNetworkTask<List<? extends String>, ModfifyFavoriteResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final List<String> LJIJI;
    public final boolean LJIJJ;
    public final Map<String, String> LJIJJLI;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        HashMap map = new HashMap();
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        map.putAll(EffectRequestUtil.LIZ(effectConfig, true, true));
        String str = this.LJIIZILJ;
        if (str != null) {
            map.put("panel", str);
        }
        map.put("effect_ids", this.LJIJI);
        map.put("type", Integer.valueOf(this.LJIJJ ? 1 : 0));
        Map<String, String> map2 = this.LJIJJLI;
        if (map2 != null) {
            map.putAll(map2);
        }
        return new NetRequest(((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/v3/effect/favorite", null, HTTPMethod.POST, null, map, "application/json", null, 202);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, ModfifyFavoriteResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 488));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315941FeH(EffectConfig effectConfig, String str, String taskFlag, List effectIds, boolean z) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = str;
        this.LJIJ = taskFlag;
        this.LJIJI = effectIds;
        this.LJIJJ = z;
        this.LJIJJLI = null;
    }
}
