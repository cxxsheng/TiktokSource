package X;

import com.ss.android.ugc.aweme.shortvideo.sticker.FlashMobCreateFrom;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Syu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743250Syu {
    public static final void LIZ(InteractStickerStruct interactStickerStruct, FlashMobCreateFrom createFrom) {
        Intrinsics.checkNotNullParameter(interactStickerStruct, "<this>");
        Intrinsics.checkNotNullParameter(createFrom, "createFrom");
        if (interactStickerStruct.getParams() == null) {
            interactStickerStruct.setParams(new HashMap<>());
        }
        HashMap<String, String> params = interactStickerStruct.getParams();
        Intrinsics.checkNotNullExpressionValue(params, "getParams(...)");
        params.put("flash_mob_create_from", createFrom.name());
    }
}
