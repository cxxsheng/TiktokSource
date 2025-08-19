package Y;

import X.C1423770n2q;
import X.C1431860nFt;
import X.C1434340nJt;
import X.C1435400nLb;
import X.C1485190odu;
import X.C1485210odw;
import X.InterfaceC1434390nJy;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.functions.Consumer;
import java.util.List;

/* loaded from: classes25.dex */
public class AConsumerS5S2300000_30 implements Consumer {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS5S2300000_30 aConsumerS5S2300000_30, Object obj) {
        ((C1485190odu) aConsumerS5S2300000_30.l2).LJIIIIZZ((C1485210odw) aConsumerS5S2300000_30.l3, (Context) aConsumerS5S2300000_30.l4, aConsumerS5S2300000_30.s0, aConsumerS5S2300000_30.s1);
    }

    public static final void accept$1(AConsumerS5S2300000_30 aConsumerS5S2300000_30, Object obj) {
        C1423770n2q c1423770n2q = (C1423770n2q) aConsumerS5S2300000_30.l2;
        Effect effect = (Effect) aConsumerS5S2300000_30.l3;
        String str = aConsumerS5S2300000_30.s0;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = (LiveEffectContextFactoryDelegate$Type) aConsumerS5S2300000_30.l4;
        final String str2 = aConsumerS5S2300000_30.s1;
        Sticker sticker = (Sticker) obj;
        c1423770n2q.getClass();
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZLLL().isEffectDownloaded(effect)) {
            if (TextUtils.equals(str, C1431860nFt.LJIIIIZZ)) {
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LIZIZ().LJIIIIZZ(sticker, LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ());
                return;
            } else if (TextUtils.equals(str, "beauty")) {
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJIIJJI();
                return;
            } else {
                c1423770n2q.LIZ(sticker, str);
                return;
            }
        }
        ALogger.e("LivePerformanceDefence", "effect convert failed");
        if (TextUtils.equals(str, C1431860nFt.LJIIIIZZ)) {
            final C1434340nJt c1434340nJtLIZIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LIZIZ();
            c1434340nJtLIZIZ.LJFF(sticker, true, new InterfaceC1434390nJy() { // from class: X.0n4t
                @Override // X.InterfaceC1434390nJy
                public final void onError() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sync effect error for ");
                    sb.append(str2);
                    ALogger.e("LivePerformanceDefence", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1434390nJy
                public final void LIZIZ(Sticker sticker2) {
                    c1434340nJtLIZIZ.LJIIIIZZ(sticker2, LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ());
                }
            }, LiveEffectSettings.LIVE_EFFECT_BEAUTY_PANEL_UPGRADE_CONFIG.getValue().LIZ());
        } else if (TextUtils.equals(str, "beauty")) {
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().LJIIJJI().LJIIJJI(sticker);
        } else {
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZIZ().getLiveComposerPresenter().E4(c1423770n2q.LIZ, sticker, C1431860nFt.LIZJ);
        }
        ALogger.e("LivePerformanceDefence", "effect not downloaded");
    }

    public AConsumerS5S2300000_30(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l3 = obj2;
        this.l4 = obj3;
        this.s0 = str;
        this.s1 = str2;
    }
}
