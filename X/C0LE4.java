package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.StickerDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.TextStickerConfigCompat;
import com.ss.ugc.aweme.sticker.CustomStickerConfig;
import com.ss.ugc.aweme.sticker.InfoStickerConfig;
import com.ss.ugc.aweme.sticker.LyricStickerConfig;
import com.ss.ugc.aweme.sticker.PoiStickerConfig;
import com.ss.ugc.aweme.sticker.StickersConfig;
import com.ss.ugc.aweme.sticker.TextStickerConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LE4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LE4 {
    public final StickersConfig LIZ;

    public C0LE4(StickersConfig stickersConfig) {
        this.LIZ = stickersConfig;
    }

    public final ArrayList<StickerItemModel> LIZ(Pair<Integer, Integer> screenSize) {
        LyricStickerConfigCompat lyricStickerConfigCompat;
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        ArrayList<StickerItemModel> arrayList = new ArrayList<>();
        StickersConfig stickersConfig = this.LIZ;
        if (stickersConfig == null) {
            return arrayList;
        }
        Iterator<T> it = stickersConfig.getInfoSticker().iterator();
        while (true) {
            InfoStickerConfigCompat infoStickerConfigCompat = null;
            if (!it.hasNext()) {
                break;
            }
            InfoStickerConfig infoStickerConfig = (InfoStickerConfig) it.next();
            if (infoStickerConfig instanceof InfoStickerConfigCompat) {
                infoStickerConfigCompat = (InfoStickerConfigCompat) infoStickerConfig;
            }
            StickerItemModel stickerItemModelLIZ = C0LEA.LIZ(infoStickerConfigCompat);
            if (stickerItemModelLIZ != null) {
                arrayList.add(stickerItemModelLIZ);
            }
        }
        for (LyricStickerConfig lyricStickerConfig : this.LIZ.getLyricSticker()) {
            if (lyricStickerConfig instanceof LyricStickerConfigCompat) {
                lyricStickerConfigCompat = (LyricStickerConfigCompat) lyricStickerConfig;
            } else {
                lyricStickerConfigCompat = null;
            }
            StickerItemModel stickerItemModelLIZIZ = C0LEA.LIZIZ(lyricStickerConfigCompat);
            if (stickerItemModelLIZIZ != null) {
                arrayList.add(stickerItemModelLIZIZ);
            }
        }
        List<TextStickerConfig> textSticker = this.LIZ.getTextSticker();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textSticker, 10));
        Iterator<T> it2 = textSticker.iterator();
        while (it2.hasNext()) {
            arrayList2.add(StickerDslKt.toCompact((TextStickerConfig) it2.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (!((TextStickerConfigCompat) next).isForwardTextStickerType()) {
                arrayList3.add(next);
            }
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            TextStickerConfigCompat textStickerConfigCompat = (TextStickerConfigCompat) it4.next();
            if (!(textStickerConfigCompat instanceof TextStickerConfigCompat)) {
                textStickerConfigCompat = null;
            }
            StickerItemModel stickerItemModelLIZJ = C0LEA.LIZJ(textStickerConfigCompat, screenSize);
            if (stickerItemModelLIZJ != null) {
                arrayList.add(stickerItemModelLIZJ);
            }
        }
        Iterator<T> it5 = this.LIZ.getCustomSticker().iterator();
        while (it5.hasNext()) {
            StickerItemModel stickerItemModelLIZLLL = C0LEA.LIZLLL((CustomStickerConfig) it5.next(), screenSize);
            if (stickerItemModelLIZLLL != null) {
                arrayList.add(stickerItemModelLIZLLL);
            }
        }
        Iterator<T> it6 = this.LIZ.getPoiSticker().iterator();
        while (it6.hasNext()) {
            StickerItemModel stickerItemModelLJ = C0LEA.LJ((PoiStickerConfig) it6.next());
            if (stickerItemModelLJ != null) {
                arrayList.add(stickerItemModelLJ);
            }
        }
        return arrayList;
    }
}
