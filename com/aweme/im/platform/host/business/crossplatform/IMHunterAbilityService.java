package com.aweme.im.platform.host.business.crossplatform;

import X.C2323281Fq7;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterAbilityService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class IMHunterAbilityService implements IHunterAbilityService {
    public static volatile IMHunterAbilityService LIZ;

    public static IMHunterAbilityService LIZIZ() {
        if (LIZ == null) {
            synchronized (IMHunterAbilityService.class) {
                if (LIZ == null) {
                    LIZ = new IMHunterAbilityService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.hunter.ability.IHunterAbilityService
    public final List<IHunterAbility> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C2323281Fq7());
    }
}
