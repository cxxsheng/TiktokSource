package X;

import android.content.Context;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.GiftEffectSwitchConfigType;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.viewmodel.GiftEffectConfigurationViewModelForAnchor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17PJ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PJ implements C17PG {
    public final Context LIZ;
    public GiftEffectConfigurationViewModelForAnchor LIZIZ;

    @Override // X.C17PG
    public final List<C17PE> LIZ() {
        GiftEffectSwitchConfigType giftEffectSwitchConfigType = GiftEffectSwitchConfigType.EffectGame;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C17PE[]{new C17PE(GiftEffectSwitchConfigType.NormalGiftSwitch, "主播侧展示普通礼物特效", AFLambdaS402S0000000_43.get$arr$(163), new ALambdaS927S0100000_43(this, 352)), new C17PE(GiftEffectSwitchConfigType.StickerGiftSwitch, "直播间展示人脸礼物", new ALambdaS927S0100000_43(this, 355), new ALambdaS927S0100000_43(this, 356), true, new ALambdaS874S0100000_43(this, 83), "人脸礼物说明"), new C17PE(giftEffectSwitchConfigType, "接收玩法礼物", new ALambdaS927S0100000_43(this, 350), new ALambdaS927S0100000_43(this, 351)), new C17PE(giftEffectSwitchConfigType, "直播间展示角色技能特效", new ALambdaS927S0100000_43(this, 353), new ALambdaS927S0100000_43(this, 354))});
    }

    @Override // X.C17PG
    public final void LIZIZ(GiftEffectConfigurationViewModelForAnchor giftEffectConfigurationViewModelForAnchor) {
        this.LIZIZ = giftEffectConfigurationViewModelForAnchor;
    }

    public C17PJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
