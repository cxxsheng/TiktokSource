package X;

import bytekn.foundation.task.TaskStrategyType;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1FgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317221FgL extends BaseNetworkTask<List<? extends Effect>, EffectListResponse> {
    public final EffectConfig LJIILLIIL;
    public final List<String> LJIIZILJ;
    public final Map<String, String> LJIJ;
    public final C0G8R LJIJI;
    public TaskStrategyType LJIJJ;

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final TaskStrategyType getTaskType() {
        TaskStrategyType taskStrategyType = this.LJIJJ;
        if (taskStrategyType == null) {
            return TaskStrategyType.IO;
        }
        return taskStrategyType;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        IJsonConverter iJsonConverter;
        String strConvertObjToJson;
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        Map<String, String> map = this.LJIJ;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        List<String> list = this.LJIIZILJ;
        if (list != null && (iJsonConverter = this.LJIILLIIL.LJIJJLI) != null && (strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(list)) != null) {
            mapLIZ.put("effect_ids", strConvertObjToJson);
        }
        C2314561Fc3.LIZ(mapLIZ);
        return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/v3/effect/list"), null, HTTPMethod.GET, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void LIZ(TaskStrategyType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIJJ = value;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, EffectListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(final long j, final long j2, final long j3, AbstractC2317351FgY abstractC2317351FgY) {
        final EffectListResponse result = (EffectListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        for (Effect effect : result.getEffect_list()) {
            effect.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
        }
        for (Effect effect2 : result.getCollection_list()) {
            effect2.setId(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(effect2.getId(), "\"", "_", false, 4, (Object) null), "/", "_", false, 4, (Object) null));
        }
        C2314821FcT c2314821FcT = C2314821FcT.LIZ;
        String str = this.LJIILLIIL.LJIIIZ;
        List<Effect> effect_list = result.getEffect_list();
        c2314821FcT.getClass();
        C2314821FcT.LJ(str, effect_list);
        C2314821FcT.LJ(this.LJIILLIIL.LJIIIZ, result.getCollection_list());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(result.getEffect_list());
        arrayList.addAll(result.getBind_effects());
        arrayList.addAll(result.getCollection_list());
        if (arrayList.isEmpty()) {
            super.LJIIZILJ(j, j2, j3, result);
        } else {
            C2314561Fc3.LIZIZ(this.LJIILLIIL, arrayList, result.getUrl_prefix());
            this.LJIJI.LIZ(arrayList, new C0G8P() { // from class: X.1Fgy
                @Override // X.C0G8P
                public final void LIZ(ExceptionResult exceptionResult) {
                    Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                }

                @Override // X.C0G8P
                public final void onSuccess() {
                    super/*com.ss.ugc.effectplatform.task.BaseNetworkTask*/.LJIIZILJ(j, j2, j3, result);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2317221FgL(EffectConfig effectConfig, List list, String taskFlag, Map map, C0G8S oidHelper) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(oidHelper, "oidHelper");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = list;
        this.LJIJ = map;
        this.LJIJI = oidHelper;
    }
}
