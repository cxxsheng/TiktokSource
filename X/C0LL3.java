package X;

import Y.AFunctionS445S0100000_12;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.IVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.functions.Function4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LL3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LL3 {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(IVideoEditGenerator generator, final StoryPublishInfo publishInfo, final VideoEditGenerateInfo generateInfo) {
        Intrinsics.checkNotNullParameter(generator, "generator");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generateInfo, "generateInfo");
        Observable observableZip = Observable.zip(generator.getInfoStickers(), generator.getEffects(), generator.getAnimations(), generator.getLyricStickerFont().onErrorReturn(new AFunctionS445S0100000_12(new Function1<Throwable, Map<String, ? extends Effect>>() { // from class: com.ss.android.ugc.aweme.social.adapter.GenerateInfoStickerAdapter$getInfoStickerList$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Effect> invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                return MapsKt__MapsKt.emptyMap();
            }
        }, 37)), new Function4() { // from class: X.0LKy
            @Override // io.reactivex.functions.Function4
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                int size;
                Object next;
                Effect effect;
                List sticker = (List) obj;
                List effect2 = (List) obj2;
                Map anims = (Map) obj3;
                Map lyricFontMap = (Map) obj4;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(effect2, "effect");
                Intrinsics.checkNotNullParameter(anims, "anims");
                Intrinsics.checkNotNullParameter(lyricFontMap, "lyricFontMap");
                ArrayList arrayList = new ArrayList();
                if (sticker.size() > effect2.size()) {
                    size = sticker.size();
                } else {
                    size = effect2.size();
                }
                for (int i = 0; i < size; i++) {
                    GenerateStickerConfig generateStickerConfigLIZ = C545540LKz.LIZ((GenerateStickerConfig) sticker.get(i), publishInfo);
                    StickerItemModel stickerItemModelLIZLLL = C0LLN.LIZLLL((Effect) effect2.get(i), generateStickerConfigLIZ.getWidth(), generateStickerConfigLIZ.getHeight(), generateStickerConfigLIZ.getLayerWeight(), generateStickerConfigLIZ.getEndTime(), generateStickerConfigLIZ.getPosition().getOffsetX(), generateStickerConfigLIZ.getPosition().getOffsetY(), generateStickerConfigLIZ.getRotate(), generateStickerConfigLIZ.getScale(), generateStickerConfigLIZ.getDeletable(), 16);
                    if (generateStickerConfigLIZ.isLyric()) {
                        stickerItemModelLIZLLL.type = 3;
                        generateInfo.addLyricEffect((Effect) effect2.get(i));
                        String str = MusicVideoEditGenerator.LJIIIZ;
                        Effect effect3 = (Effect) lyricFontMap.get(C0G2Z.LIZ(((Effect) effect2.get(i)).getExtra()));
                        if (effect3 != null) {
                            String unzipPath = effect3.getUnzipPath();
                            if (unzipPath == null) {
                                unzipPath = "";
                            }
                            stickerItemModelLIZLLL.mLyricFontPath = unzipPath;
                        }
                    }
                    Iterator it = anims.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((Map.Entry) next).getKey(), stickerItemModelLIZLLL.stickerId)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Map.Entry entry = (Map.Entry) next;
                    if (entry != null && (effect = (Effect) entry.getValue()) != null) {
                        stickerItemModelLIZLLL.inDuration = generateStickerConfigLIZ.getInDuration();
                        stickerItemModelLIZLLL.inPath = effect.getUnzipPath();
                        stickerItemModelLIZLLL.isAnimationLoop = true;
                    }
                    stickerItemModelLIZLLL.inStickerId = generateStickerConfigLIZ.getInStickerId();
                    stickerItemModelLIZLLL.extra = generateStickerConfigLIZ.getExtra();
                    stickerItemModelLIZLLL.extra2 = generateStickerConfigLIZ.getExtra2();
                    stickerItemModelLIZLLL.extra3 = generateStickerConfigLIZ.getExtra3();
                    arrayList.add(stickerItemModelLIZLLL);
                }
                return arrayList;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
        return observableZip;
    }
}
