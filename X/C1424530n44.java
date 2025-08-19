package X;

import android.os.Bundle;
import com.bytedance.android.live.broadcast.business.PluginState;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424530n44 {
    public static final /* synthetic */ int LIZJ = 0;
    public MiniAppPluginContext LIZ;
    public final C1424550n46 LIZIZ = new InterfaceC1424590n4A() { // from class: X.0n46
        @Override // X.InterfaceC1424590n4A
        public final void LIZ(PluginState newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
            int i = C1424560n47.LIZ[newState.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                this.LIZ.LIZ(false);
                return;
            }
            this.LIZ.LIZ(true);
        }
    };

    public final void LIZ(final boolean z) {
        Map<String, String> map;
        String str;
        MiniAppPluginContext miniAppPluginContext = this.LIZ;
        if (miniAppPluginContext != null && (map = miniAppPluginContext.h) != null && (str = map.get("relate_effect_id")) != null && str.length() != 0) {
            if (z) {
                List<String> list = LiveEffectContext.LJII;
                if (true ^ C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ).isEmpty()) {
                    return;
                }
            }
            List<String> list2 = LiveEffectContext.LJII;
            EffectManager effectManagerLIZLLL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL();
            str.toString();
            effectManagerLIZLLL.fetchEffect(str, new IFetchEffectListener() { // from class: X.0n42
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (effect2 != null) {
                        RxBus.LIZJ().LIZ(new ChangeStickerEvent(C1431860nFt.LIZJ, effect2, z, new ChangeStickerListener() { // from class: X.0n43
                            @Override // com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener
                            public final void onResult(boolean z2, String failMsg) {
                                Intrinsics.checkNotNullParameter(failMsg, "failMsg");
                            }
                        }, new Bundle()));
                    }
                }
            });
        }
    }
}
