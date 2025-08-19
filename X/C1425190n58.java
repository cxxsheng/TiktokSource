package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerPreviewStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425190n58 {
    public static final /* synthetic */ C1425190n58 LIZ = new C1425190n58();

    public static List LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1424630n4E[]{new C1424610n4C(), new C1425200n59(), new C1431530nFM(), new InterfaceC1424630n4E() { // from class: X.0nFF
            @Override // X.InterfaceC1424630n4E
            public final void LIZ(C1425210n5A chain) {
                MutableLiveData<Sticker> mutableLiveData;
                Sticker value;
                Intrinsics.checkNotNullParameter(chain, "chain");
                C1431410nFA.LIZ(chain.LIZJ, StickerDialogUIViewModel.class);
                C1431600nFT c1431600nFT = (C1431600nFT) C1431410nFA.LIZ(chain.LIZJ, C1431600nFT.class);
                StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(chain.LIZJ, StickerRenderViewModel.class);
                if (stickerRenderViewModel != null && (mutableLiveData = stickerRenderViewModel.g) != null && (value = mutableLiveData.getValue()) != null && chain.LJ.getId() == value.getId()) {
                    if (c1431600nFT != null) {
                        c1431600nFT.dl1(StickerPreviewStatus.None, null, MapsKt__MapsKt.emptyMap(), null);
                    }
                } else {
                    List<Integer> list = C1431470nFG.LIZJ;
                    if (C1432950nHe.LIZ() && chain.LJ.getDisableEffectPreview() == 0 && chain.LIZJ != LiveEffectScene.GiftMenuPreview) {
                        if (c1431600nFT != null) {
                            c1431600nFT.dl1(StickerPreviewStatus.Preview, chain.LJ, chain.LJFF, chain.LJII);
                        }
                    } else if (c1431600nFT != null) {
                        c1431600nFT.dl1(StickerPreviewStatus.Downgrade, chain.LJ, chain.LJFF, chain.LJII);
                    }
                }
                chain.LIZ();
            }
        }});
    }
}
