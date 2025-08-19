package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rX4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596270rX4 {
    public final Map<Integer, AbstractC1596410rXI> LIZ = new HashMap();

    public final void LIZIZ(AbstractC1596410rXI pieceRender) {
        Intrinsics.checkNotNullParameter(pieceRender, "pieceRender");
        ((HashMap) this.LIZ).put(Integer.valueOf(pieceRender.LIZ.getPieceType()), pieceRender);
    }

    public static List LIZ(int i, int i2, Drawable drawable, SpannableString spannable, RenderPiece renderPiece) {
        String accessibilityText;
        IImageModel imageModel;
        IImageModel.IContent imageContent;
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        Intrinsics.checkNotNullParameter(renderPiece, "renderPiece");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((HashSet) C1596210rWy.LIZLLL).iterator();
        while (it.hasNext()) {
            List<CharacterStyle> listLIZ = ((InterfaceC1586970rI4) it.next()).LIZ(renderPiece, drawable);
            if (listLIZ != null) {
                arrayList.addAll(listLIZ);
                for (CharacterStyle characterStyle : listLIZ) {
                    if (characterStyle instanceof C1597000rYF) {
                        C1597000rYF c1597000rYF = (C1597000rYF) characterStyle;
                        ITextPieceImage imageValue = renderPiece.getImageValue();
                        if (imageValue != null && (imageModel = imageValue.getImageModel()) != null && (imageContent = imageModel.getImageContent()) != null) {
                            accessibilityText = imageContent.getAccessibilityText();
                        } else {
                            accessibilityText = null;
                        }
                        c1597000rYF.a = accessibilityText;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannable, characterStyle, i, i2, 33);
                }
            }
        }
        return arrayList;
    }
}
