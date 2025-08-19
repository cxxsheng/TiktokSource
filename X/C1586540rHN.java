package X;

import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.event.ImageSendInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586540rHN {
    public static final C1586890rHw LIZ(IDanmakuRichTextMessage iDanmakuRichTextMessage, int i) {
        C1576850r1k c1576850r1k;
        String text;
        Intrinsics.checkNotNullParameter(iDanmakuRichTextMessage, "<this>");
        C1586890rHw c1586890rHw = new C1586890rHw();
        if (iDanmakuRichTextMessage.getSelfFakeRichContent() != null) {
            InterfaceC2582409xT selfFakeRichContent = iDanmakuRichTextMessage.getSelfFakeRichContent();
            if ((selfFakeRichContent instanceof C1576850r1k) && (c1576850r1k = (C1576850r1k) selfFakeRichContent) != null) {
                String str = c1576850r1k.LIZ;
                int start = 0;
                for (ImageSendInfo imageSendInfo : c1576850r1k.LIZIZ) {
                    if (imageSendInfo != null) {
                        float selfDanmakuScale = i * imageSendInfo.getSelfDanmakuScale();
                        String strSubstring = str.substring(start, imageSendInfo.getStart());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        c1586890rHw.LIZIZ(C1596190rWw.LJFF(strSubstring));
                        float intrinsicWidth = (imageSendInfo.getImageSpan().getDrawable().getIntrinsicWidth() / imageSendInfo.getImageSpan().getDrawable().getIntrinsicHeight()) * selfDanmakuScale;
                        if (C1414590mo2.LIZ.getValue().booleanValue()) {
                            text = imageSendInfo.getText();
                        } else {
                            text = " ";
                        }
                        c1586890rHw.LIZIZ(C1596190rWw.LIZJ(text, imageSendInfo.getImageModel(), (int) intrinsicWidth, (int) selfDanmakuScale));
                        start = imageSendInfo.getStart() + imageSendInfo.getLength();
                    }
                }
                int length = str.length();
                Integer value = AnonymousClass0839.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (start < length - value.intValue()) {
                    String strSubstring2 = str.substring(start);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    c1586890rHw.LIZIZ(C1596190rWw.LJFF(strSubstring2));
                }
            }
            return c1586890rHw;
        }
        if (iDanmakuRichTextMessage.getRichTextContent() == null) {
            c1586890rHw.LIZIZ(C1596190rWw.LJFF(iDanmakuRichTextMessage.getDefaultContent()));
            return c1586890rHw;
        }
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LJFF = true;
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        IText richTextContent = iDanmakuRichTextMessage.getRichTextContent();
        if (richTextContent == null) {
            return c1586890rHw;
        }
        return C1596210rWy.LIZIZ(richTextContent, c1587540rIzLIZ);
    }
}
