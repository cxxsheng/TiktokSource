package X;

import com.ss.android.ugc.aweme.ability.IMobClickAbility;
import com.ss.android.ugc.aweme.common.ability.MobClickAbility;
import java.util.HashMap;

/* renamed from: X.0WXM, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WXM extends C0WXO implements C0WXK {
    public C0WXM(String str) {
        super(str);
    }

    @Override // X.C0WXK
    public final void LIZIZ(C0WXI c0wxi) {
        HashMap map = new HashMap();
        map.put("enter_from", this.LIZ);
        IMobClickAbility iMobClickAbilityLIZIZ = MobClickAbility.LIZIZ();
        if (iMobClickAbilityLIZIZ != null) {
            iMobClickAbilityLIZIZ.onEventV3("back_button_show", map);
        }
        if (c0wxi.getDrawFinishListener() == this) {
            c0wxi.setDrawFinishListener(null);
        }
    }
}
