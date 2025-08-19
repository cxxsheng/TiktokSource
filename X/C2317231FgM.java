package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1FgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317231FgM extends BaseNetworkTask<List<? extends Effect>, EffectListResponse> {
    public final EffectConfig LJIILLIIL;
    public final Map<String, String> LJIIZILJ;
    public final String LJIJ;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIJJI() {
        return 10003;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        if (this.LJIIZILJ != null && (!r0.isEmpty())) {
            mapLIZ.putAll(this.LJIIZILJ);
        }
        HTTPMethod hTTPMethod = HTTPMethod.GET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.LJIILLIIL.LJJIIZI);
        sb.append((Object) this.LJIILLIIL.LIZ);
        sb.append("/user/usedSticker");
        return new NetRequest(C423000GbX.LIZ(mapLIZ, StringBuilderCache.release(sb)), null, hTTPMethod, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, EffectListResponse.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2317231FgM(EffectConfig effectConfig, String taskId, Map map) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskId, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = map;
        this.LJIJ = taskId;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        EffectListResponse result = (EffectListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = this.LJIILLIIL.LJIIIZ;
        List<Effect> effect_list = result.getEffect_list();
        if (effect_list != null) {
            for (Effect effect : effect_list) {
                effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
            }
        }
        List<Effect> collection_list = result.getCollection_list();
        if (collection_list != null) {
            for (Effect effect2 : collection_list) {
                effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
            }
        }
        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
        List<Effect> effect_list2 = result.getEffect_list();
        c2314821FcT.getClass();
        C2314821FcT.LJ(str, effect_list2);
        C2314821FcT.LJ(str, result.getCollection_list());
        LJIIIIZZ(new ALambdaS575S0200000_50(this, result, 124));
    }
}
