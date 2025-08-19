package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nG0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1431930nG0 extends AbstractC1432810nHQ {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final LiveEffectScene d;
    public final String e;
    public final MutableLiveData<Sticker> f;
    public final Lazy g;
    public C1425210n5A h;

    public final ILiveEffectComposerManager Zk1() {
        return (ILiveEffectComposerManager) this.g.getValue();
    }

    public void al1(Sticker sticker) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        ILiveEffectComposerManager iLiveEffectComposerManagerZk1 = Zk1();
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCommonStickerRenderViewModelrenderSticker_");
        sb.append(sticker.getId());
        iLiveEffectComposerManagerZk1.removeCurrentPanelSticker(str, StringBuilderCache.release(sb));
        ILiveEffectComposerManager iLiveEffectComposerManagerZk12 = Zk1();
        String str2 = this.e;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveCommonStickerRenderViewModelrenderSticker_");
        sb2.append(sticker.getId());
        iLiveEffectComposerManagerZk12.addCurrentSticker(str2, sticker, StringBuilderCache.release(sb2));
        for (C1434790nKc c1434790nKc : sticker.getComposerConfigList()) {
            String strLJFF = c1434790nKc.LJFF();
            Float fLLLZLL = Zk1().LLLZLL(sticker.getEffectId(), strLJFF);
            if (fLLLZLL != null) {
                fLIZJ = fLLLZLL.floatValue();
            } else {
                fLIZJ = C1434810nKe.LIZJ(c1434790nKc.LIZ(), sticker);
            }
            Zk1().LLLZIL(this.e, sticker, strLJFF, fLIZJ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
        }
        this.f.setValue(sticker);
    }

    public C1431930nG0(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.c = type;
        this.d = scene;
        this.e = "live_camera_move";
        List<String> list = LiveEffectContext.LJII;
        this.f = new MutableLiveData<>(CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(type).LIZ().getCurrentSticker("live_camera_move")));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }
}
