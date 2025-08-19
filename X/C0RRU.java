package X;

import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.fetcher.IStickerFetchWithMusic;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;

/* renamed from: X.0RRU, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RRU {
    InterfaceC288860BDt createFavoriteStickerProcessor();

    InterfaceC1357870lKY createStickerMusicFetcher();

    boolean isSmartScan(Effect effect);

    C0G87 recordStickerDataManagerFactory(ObjectContainer objectContainer, AppCompatActivity appCompatActivity, String str, C0G77 c0g77, InterfaceC1357870lKY interfaceC1357870lKY, C0GDR c0gdr, List<? extends EffectCategoryModel> list);

    C0RRM recordStickerViewFactory(C1826370xWC c1826370xWC, InterfaceC700130RRo interfaceC700130RRo, InterfaceC691960QyN interfaceC691960QyN, C0GDR c0gdr, IStickerMob iStickerMob, ObjectContainer objectContainer);

    IStickerFetchWithMusic stickerFetcher(C0GU1 c0gu1);
}
