package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REX {
    public static final AVMusic LIZ(FaceStickerBean faceStickerBean) {
        Intrinsics.checkNotNullParameter(faceStickerBean, "<this>");
        String effectId = String.valueOf(faceStickerBean.getStickerId());
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        InterfaceC1357850lKW interfaceC1357850lKW = C0RBG.LIZ.get(effectId);
        if (interfaceC1357850lKW instanceof AVMusic) {
            return (AVMusic) interfaceC1357850lKW;
        }
        return null;
    }
}
