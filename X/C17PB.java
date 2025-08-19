package X;

import android.content.Context;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.GiftEffectSwitchConfigType;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel.GiftEffectConfigurationViewModelForAnchor;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PB implements C17PG {
    public final Context LIZ;
    public GiftEffectConfigurationViewModelForAnchor LIZIZ;
    public final GiftRoomEffectSwitchService LIZJ;

    @Override // X.C17PG
    public final List<C17PE> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C17PE[]{new C17PE(GiftEffectSwitchConfigType.NormalGiftSwitch, "礼物特效", new ALambdaS927S0100000_43(this, 357), new ALambdaS927S0100000_43(this, 358)), new C17PE(GiftEffectSwitchConfigType.SoundAndVibrationSwitch, "礼物声音/震动", new ALambdaS927S0100000_43(this, 359), new ALambdaS927S0100000_43(this, 360), true, new ALambdaS874S0100000_43(this, 84), "礼物声音/震动功能说明")});
    }

    @Override // X.C17PG
    public final void LIZIZ(GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor) {
        this.LIZIZ = giftEffectConfigurationViewModelForAnchor;
    }

    public static void LIZJ(boolean z) {
        if (!z) {
            C21198317qk.LIZ(R.string.__res_0x7f11996f, 0);
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f119970, 0);
        }
    }

    public C17PB(Context context) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftRoomEffectSwitchService.class);
        } else {
            objLJFF = null;
        }
        this.LIZJ = (GiftRoomEffectSwitchService) objLJFF;
    }
}
