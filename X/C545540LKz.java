package X;

import com.ss.android.ugc.aweme.services.social.AbsolutePosition;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.RelativePosition;
import com.ss.android.ugc.aweme.services.social.StickerPosition;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545540LKz {
    public static final GenerateStickerConfig LIZ(GenerateStickerConfig generateStickerConfig, StoryPublishInfo publishInfo) {
        Pair pair;
        Pair pair2;
        float offsetX;
        Intrinsics.checkNotNullParameter(generateStickerConfig, "<this>");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        if (!(generateStickerConfig.getPosition() instanceof RelativePosition)) {
            return generateStickerConfig;
        }
        float fFloatValue = publishInfo.getScreenSize().getFirst().floatValue() / publishInfo.getScreenSize().getSecond().intValue();
        float fFloatValue2 = publishInfo.getCanvasSize().getFirst().floatValue() / publishInfo.getCanvasSize().getSecond().intValue();
        if (fFloatValue2 > fFloatValue) {
            pair = TuplesKt.to(Float.valueOf(publishInfo.getScreenSize().getFirst().floatValue() * publishInfo.getCanvasScale()), Float.valueOf((publishInfo.getScreenSize().getFirst().floatValue() / fFloatValue2) * publishInfo.getCanvasScale()));
        } else {
            pair = TuplesKt.to(Float.valueOf(publishInfo.getScreenSize().getSecond().floatValue() * fFloatValue2 * publishInfo.getCanvasScale()), Float.valueOf(publishInfo.getScreenSize().getSecond().floatValue() * publishInfo.getCanvasScale()));
        }
        Pair pair3 = TuplesKt.to(Float.valueOf(publishInfo.getScreenSize().getFirst().floatValue() / 2.0f), Float.valueOf(publishInfo.getScreenSize().getSecond().floatValue() / 2.0f));
        float f = 2;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(((Number) pair3.getFirst()).floatValue() - (((Number) pair.getFirst()).floatValue() / f)), Float.valueOf(((Number) pair3.getSecond()).floatValue() - (((Number) pair.getSecond()).floatValue() / f)), Float.valueOf(((Number) pair3.getFirst()).floatValue() + (((Number) pair.getFirst()).floatValue() / f)), Float.valueOf(((Number) pair3.getSecond()).floatValue() + (((Number) pair.getSecond()).floatValue() / f))});
        StickerPosition position = generateStickerConfig.getPosition();
        Intrinsics.checkNotNull(position, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.RelativePosition");
        RelativePosition relativePosition = (RelativePosition) position;
        int alignSide = relativePosition.getAlignSide();
        float offsetY = 0.5f;
        if (alignSide != 1) {
            if (alignSide != 2) {
                if (alignSide != 3) {
                    if (alignSide != 4) {
                        if (generateStickerConfig.getPosition().getOffsetX() == -1.0f) {
                            offsetX = 0.5f;
                        } else {
                            offsetX = relativePosition.getOffsetX();
                        }
                        Float fValueOf = Float.valueOf(offsetX);
                        if (generateStickerConfig.getPosition().getOffsetY() != -1.0f) {
                            offsetY = relativePosition.getOffsetY();
                        }
                        pair2 = TuplesKt.to(fValueOf, Float.valueOf(offsetY));
                    } else {
                        if (generateStickerConfig.getPosition().getOffsetX() != -1.0f) {
                            offsetY = relativePosition.getOffsetX();
                        }
                        pair2 = TuplesKt.to(Float.valueOf(offsetY), Float.valueOf((((Number) listListOf.get(3)).floatValue() + relativePosition.getMarginPix()) / publishInfo.getScreenSize().getSecond().floatValue()));
                    }
                } else {
                    Float fValueOf2 = Float.valueOf((((Number) listListOf.get(2)).floatValue() + relativePosition.getMarginPix()) / publishInfo.getScreenSize().getFirst().floatValue());
                    if (generateStickerConfig.getPosition().getOffsetY() != -1.0f) {
                        offsetY = relativePosition.getOffsetY();
                    }
                    pair2 = TuplesKt.to(fValueOf2, Float.valueOf(offsetY));
                }
            } else {
                if (generateStickerConfig.getPosition().getOffsetX() != -1.0f) {
                    offsetY = relativePosition.getOffsetX();
                }
                pair2 = TuplesKt.to(Float.valueOf(offsetY), Float.valueOf((((Number) listListOf.get(1)).floatValue() - relativePosition.getMarginPix()) / publishInfo.getScreenSize().getSecond().floatValue()));
            }
        } else {
            Float fValueOf3 = Float.valueOf((((Number) listListOf.get(0)).floatValue() - relativePosition.getMarginPix()) / publishInfo.getScreenSize().getFirst().floatValue());
            if (generateStickerConfig.getPosition().getOffsetY() != -1.0f) {
                offsetY = relativePosition.getOffsetY();
            }
            pair2 = TuplesKt.to(fValueOf3, Float.valueOf(offsetY));
        }
        GenerateStickerConfig generateStickerConfigCopy = generateStickerConfig.copy(new AbsolutePosition(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue()), generateStickerConfig.rotate, generateStickerConfig.scale, generateStickerConfig.layerWeight, generateStickerConfig.width, generateStickerConfig.height, generateStickerConfig.endTime, generateStickerConfig.deletable, generateStickerConfig.stickerText, generateStickerConfig.extra, generateStickerConfig.extra2, generateStickerConfig.extra3, generateStickerConfig.isLyric, generateStickerConfig.inStickerId, generateStickerConfig.inDuration, generateStickerConfig.filePath);
        generateStickerConfigCopy.setUseVERender(generateStickerConfig.getUseVERender());
        return generateStickerConfigCopy;
    }
}
