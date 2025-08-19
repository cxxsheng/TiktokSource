package com.bytedance.android.livesdk.interactivity.api.entity;

import X.AnonymousClass0671;
import X.C1578100r3l;
import X.C1586560rHP;
import X.C1586890rHw;
import X.C1587540rIz;
import X.C1588480rKV;
import X.C1596210rWy;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588880rL9;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.interactivity.textmessage.render.TextMessageSpanAction;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenRichTextUtilsKt {
    public static final Function1<C1586890rHw, C1586890rHw> LIZJ(IPublicAreaCommon iPublicAreaCommon, C1587540rIz config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new ALambdaS505S0200000_32(iPublicAreaCommon, config, 150);
    }

    public static final C1586890rHw LIZ(IRichTextMessage message, C1587540rIz config, boolean z, TextMessageSpanAction action) {
        int i;
        IImageModel.IContent imageContent;
        String name;
        InterfaceC1585630rFu value;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1588480rKV c1588480rKVLLJIJIL;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(action, "action");
        C1586890rHw c1586890rHw = new C1586890rHw();
        IText richText = message.getRichText();
        if (richText != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            c1586890rHw = C1596210rWy.LIZIZ(richText, config);
        }
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null && (interfaceC1588880rL9LLJI = value.LLJI()) != null && (c1588480rKVLLJIJIL = interfaceC1588880rL9LLJI.LLJIJIL()) != null) {
            i = c1588480rKVLLJIJIL.LIZ;
        } else {
            i = 0;
        }
        for (RenderPiece renderPiece : c1586890rHw.LIZ) {
            ITextPieceImage imageValue = renderPiece.getImageValue();
            if (imageValue != null) {
                int scalingRate = (int) (i * imageValue.getScalingRate());
                if (imageValue.getScalingRate() > 0.0f) {
                    imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                    imageValue.setHeight(scalingRate);
                }
                if (C1586560rHP.LIZ.getValue().booleanValue()) {
                    imageValue.setExtraOpt(ITextPieceImage.ExtraOpt.OTHER);
                }
                IImageModel imageModel = imageValue.getImageModel();
                if (imageModel != null && (imageContent = imageModel.getImageContent()) != null && (name = imageContent.getName()) != null) {
                    renderPiece.setText(name);
                }
            }
            if (z && (renderPiece.getType() == PieceType.STRING.getPieceType() || renderPiece.getType() == PieceType.IMAGE.getPieceType())) {
                renderPiece.setClickAction(action);
            }
        }
        return c1586890rHw;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1586890rHw LIZIZ(X.C1586890rHw r14, com.bytedance.android.live.base.model.message.IRichTextMessage r15, X.C1587540rIz r16, boolean r17, com.bytedance.android.livesdk.interactivity.textmessage.render.TextMessageSpanAction r18) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt.LIZIZ(X.0rHw, com.bytedance.android.live.base.model.message.IRichTextMessage, X.0rIz, boolean, com.bytedance.android.livesdk.interactivity.textmessage.render.TextMessageSpanAction):X.0rHw");
    }
}
