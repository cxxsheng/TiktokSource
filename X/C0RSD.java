package X;

import X.C757910ThS;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.services.StickerTagChangeData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSD, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSD implements InterfaceC681450QhQ {
    public final ShortVideoContext LIZ;
    public final LiveData<StickerTagChangeData> LIZIZ;

    public final String LJFF() {
        String tabName;
        StickerTagChangeData value = this.LIZIZ.getValue();
        if (value == null || (tabName = value.getTabName()) == null) {
            return "";
        }
        return tabName;
    }

    @Override // X.InterfaceC681450QhQ
    public final void LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        CreativeMonitorExperiment.LJII("create_moji_prop", new ALambdaS98S1200000_16(this, effect, "click_banner", 18));
    }

    @Override // X.InterfaceC681450QhQ
    public final void LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        CreativeMonitorExperiment.LJFF("prop_click", C0T61.LIZIZ(this.LIZ), new ALambdaS98S1200000_16(this, "click_banner", effect, 20));
    }

    @Override // X.InterfaceC681450QhQ
    public final void LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        CreativeMonitorExperiment.LJII("create_moji_prop", new ALambdaS98S1200000_16(this, effect, "click_banner", 19));
    }

    @Override // X.InterfaceC681450QhQ
    public final void LIZLLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        CreativeMonitorExperiment.LJFF("prop_show", C0T61.LIZIZ(this.LIZ), new ALambdaS98S1200000_16(this, "click_banner", effect, 21));
    }

    public C0RSD(ShortVideoContext shortVideoContext, LiveData<StickerTagChangeData> tabChangeSticker) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(tabChangeSticker, "tabChangeSticker");
        this.LIZ = shortVideoContext;
        this.LIZIZ = tabChangeSticker;
    }

    @Override // X.InterfaceC681450QhQ
    public final void LJ(final Effect effect, final String idMap, final int i) {
        final String str = "click_banner";
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(idMap, "idMap");
        CreativeMonitorExperiment.LJII("create_moji_prop_complete", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.impl.AVPersonalEffectHandlerMobHelper$mobCreateMojiFinished$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(this.this$0.LIZ, TuplesKt.to("enter_method", str), TuplesKt.to("tab_name", this.this$0.LJFF()), TuplesKt.to("prop_id", effect.getEffectId()), TuplesKt.to("ttl_count", String.valueOf(i)), TuplesKt.to("id_map", idMap)));
                return Unit.INSTANCE;
            }
        });
    }
}
