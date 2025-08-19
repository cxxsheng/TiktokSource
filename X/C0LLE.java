package X;

import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.sticker.NewHashtagStickerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLE {
    public static InteractStickerStruct LIZ(NewHashtagStickerConfig hashtagStickerConfig) {
        Intrinsics.checkNotNullParameter(hashtagStickerConfig, "hashtagStickerConfig");
        HashtagStruct hashtagStruct = new HashtagStruct();
        hashtagStruct.hashtagNewStyle = true;
        hashtagStruct.setHashtagName(hashtagStickerConfig.getTextInfo());
        hashtagStruct.setHashtagId(hashtagStickerConfig.getChallengeId());
        hashtagStruct.isJoinMode = true;
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setTextStruct(hashtagStickerConfig.getTextInfo());
        interactStickerStruct.setType(30);
        interactStickerStruct.setIndex(30);
        interactStickerStruct.setHashtagInfo(hashtagStruct);
        return interactStickerStruct;
    }
}
