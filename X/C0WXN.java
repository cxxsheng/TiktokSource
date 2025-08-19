package X;

import com.ss.android.ugc.aweme.ability.IMobClickAbility;
import com.ss.android.ugc.aweme.common.ability.MobClickAbility;
import java.util.HashMap;

/* renamed from: X.0WXN, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WXN extends C0WXO implements InterfaceC457360Hpr {
    @Override // X.InterfaceC457360Hpr
    public final void LIZ() {
        HashMap map = new HashMap();
        map.put("enter_from", this.LIZ);
        IMobClickAbility iMobClickAbilityLIZIZ = MobClickAbility.LIZIZ();
        if (iMobClickAbilityLIZIZ != null) {
            iMobClickAbilityLIZIZ.onEventV3("back_button_click", map);
        }
    }

    public C0WXN(String str) {
        super(str);
    }
}
