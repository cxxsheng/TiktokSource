package X;

import Y.AFunctionS445S0100000_12;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.IVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StickerTextConfig;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0LKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545510LKw {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZJ(IVideoEditGenerator videoEditStickerGenerator, StoryPublishInfo publishInfo) {
        Intrinsics.checkNotNullParameter(videoEditStickerGenerator, "videoEditStickerGenerator");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Observable<R> observableFlatMap = videoEditStickerGenerator.getTextStickers().flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(publishInfo, 846), 38));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public static TextStickerData LIZ(GenerateStickerConfig generateStickerConfig, StoryPublishInfo storyPublishInfo) {
        TextStickerData textStickerData = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
        StickerTextConfig stickerText = generateStickerConfig.getStickerText();
        if (stickerText != null) {
            textStickerData.setTextStr(stickerText.getText());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String textStr = textStickerData.getTextStr();
            String str = "";
            if (textStr == null) {
                textStr = "";
            }
            linkedHashMap.put(new TextStickerString(textStr), new ArrayList());
            String textStr2 = textStickerData.getTextStr();
            if (textStr2 != null) {
                str = textStr2;
            }
            Pair pair = new Pair(str, new ArrayList());
            textStickerData.setTextWrapList(CollectionsKt__CollectionsKt.arrayListOf(new TextStickerTextWrap(linkedHashMap, pair, ((String) pair.getFirst()).length(), false, false)));
            textStickerData.setFontSize(stickerText.getFontSizeSp());
            textStickerData.setColor(stickerText.getColorInt());
            textStickerData.setFontType(stickerText.getFontType());
            textStickerData.setDisallowAllInteraction(stickerText.isDisAllowAllInteraction());
            textStickerData.setAlpha(stickerText.getAlpha());
            textStickerData.setTextExtraList(stickerText.getTextExtraList());
        }
        textStickerData.setAlign(2);
        textStickerData.setBgMode(TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag());
        textStickerData.setEndTime(generateStickerConfig.getEndTime());
        textStickerData.setUiEndTime(generateStickerConfig.getEndTime());
        textStickerData.setScale(generateStickerConfig.getScale());
        if (generateStickerConfig.getUseVERender()) {
            textStickerData.setX(generateStickerConfig.getPosition().getOffsetX());
            textStickerData.setY(generateStickerConfig.getPosition().getOffsetY());
        } else {
            textStickerData.setX(generateStickerConfig.getPosition().getOffsetX() * storyPublishInfo.getScreenSize().getFirst().floatValue());
            textStickerData.setY(generateStickerConfig.getPosition().getOffsetY() * storyPublishInfo.getScreenSize().getSecond().floatValue());
        }
        textStickerData.setUseVERender(generateStickerConfig.getUseVERender());
        return textStickerData;
    }

    public static Observable LIZIZ(FragmentActivity activity, IVideoEditGenerator videoEditStickerGenerator, StoryPublishInfo publishInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoEditStickerGenerator, "videoEditStickerGenerator");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 2;
        Observable observableSubscribeOn = videoEditStickerGenerator.getTextStickers().flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS235S0300000_12(activity, publishInfo, intRef, 79), 38)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
