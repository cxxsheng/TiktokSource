package X;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;

/* renamed from: X.0rX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596230rX0 extends AbstractC1596410rXI {
    public static final C1596230rX0 LIZIZ = new C1596230rX0();
    public static final int LIZJ = C1621630sBy.LIZJ(20.0f);
    public static final Boolean LIZLLL = C1586560rHP.LIZ.getValue();

    public C1596230rX0() {
        super(PieceType.IMAGE);
    }

    public static final void LIZIZ(int i, int i2, Drawable drawable, SpannableString spannableString, RenderPiece renderPiece) {
        String accessibilityText;
        ITextPieceImage.ScaleType scaleType;
        C1597000rYF c1597000rYF;
        IImageModel imageModel;
        IImageModel.IContent imageContent;
        ITextPieceImage imageValue = renderPiece.getImageValue();
        if (imageValue == null || (imageModel = imageValue.getImageModel()) == null || (imageContent = imageModel.getImageContent()) == null || (accessibilityText = imageContent.getAccessibilityText()) == null) {
            accessibilityText = "";
        }
        ITextPieceImage imageValue2 = renderPiece.getImageValue();
        if (imageValue2 != null) {
            scaleType = imageValue2.getScaleType();
        } else {
            scaleType = null;
        }
        if (spannableString.length() != 0 && i >= 0 && i <= spannableString.length() && i <= i2) {
            if (scaleType == ITextPieceImage.ScaleType.FIT_TEXT_SIZE) {
                c1597000rYF = new C1597130rYS(drawable);
            } else if (scaleType == ITextPieceImage.ScaleType.FIT_TEXT_SIZE_CENTER_CANVAS) {
                c1597000rYF = new C1597140rYT(drawable);
            } else {
                c1597000rYF = new C1597000rYF(drawable);
            }
            c1597000rYF.a = accessibilityText;
            spannableString.setSpan(c1597000rYF, i, i2, 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    @Override // X.AbstractC1596410rXI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1596330rXA LIZ(java.lang.String r14, android.text.SpannableString r15, com.bytedance.android.live.base.model.message.ITextFormat r16, X.C1587540rIz r17, com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece r18, int r19, X.InterfaceC1596510rXS r20) {
        /*
            r13 = this;
            java.lang.String r0 = "currentPieceStr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "spannable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r0 = "parseConfig"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "renderPiece"
            r7 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.live.base.model.message.ITextPieceImage r0 = r7.getImageValue()
            r4 = 0
            if (r0 != 0) goto L20
            return r4
        L20:
            com.bytedance.android.live.base.model.message.ITextPieceImage r0 = r7.getImageValue()
            if (r0 == 0) goto Led
            com.bytedance.android.live.base.model.message.ITextPieceImage$ResourceType r0 = r0.getResourceType()
            if (r0 == 0) goto Led
            com.bytedance.android.live.base.model.message.ITextPieceImage r3 = r7.getImageValue()
            if (r3 == 0) goto Lec
            com.bytedance.android.live.base.model.message.SchemaInfo r1 = r7.getConvertedSchema()
            com.bytedance.android.live.base.model.message.SchemaInfo r0 = r7.getConvertedSchema()
            if (r0 == 0) goto Lcc
            java.lang.String r0 = r0.getSchemaUrl()
        L40:
            if (r1 == 0) goto L4c
            if (r0 == 0) goto L4c
            X.0rXU r0 = new X.0rXU
            r0.<init>()
            r7.setClickAction(r0)
        L4c:
            boolean r0 = r3.isNeedExtraSpace()
            r2 = 1
            if (r0 == 0) goto Lc7
            int r6 = r14.length()
            int r6 = r6 - r2
        L58:
            if (r20 == 0) goto Lc5
            float r11 = r20.getScale()
        L5e:
            X.0rX0 r0 = X.C1596230rX0.LIZIZ
            r0.getClass()
            com.bytedance.android.live.base.model.message.ITextPieceImage$ResourceType r1 = r3.getResourceType()
            com.bytedance.android.live.base.model.message.ITextPieceImage$ResourceType r0 = com.bytedance.android.live.base.model.message.ITextPieceImage.ResourceType.Local
            r5 = r19
            if (r1 == r0) goto L75
            if (r20 == 0) goto Ld3
            boolean r0 = r20.LIZIZ()
            if (r0 != r2) goto Ld3
        L75:
            X.0rWy r0 = X.C1596210rWy.LIZIZ
            X.0rXH r0 = X.C1596210rWy.LIZJ(r3)
            if (r0 == 0) goto Ld3
            android.graphics.drawable.Drawable r2 = r0.LIZ(r3, r11)
            if (r2 == 0) goto Ld3
            int r3 = r5 + r6
            com.bytedance.android.live.base.model.message.ITextPieceImage r0 = r7.getImageValue()
            if (r0 == 0) goto Lc3
            com.bytedance.android.live.base.model.message.ITextPieceImage$ExtraOpt r1 = r0.getExtraOpt()
        L8f:
            com.bytedance.android.live.base.model.message.ITextPieceImage$ExtraOpt r0 = com.bytedance.android.live.base.model.message.ITextPieceImage.ExtraOpt.NONE
            if (r1 == r0) goto Lcf
            X.0rX4 r0 = X.C1596210rWy.LIZJ
            r0.getClass()
            java.util.List r1 = X.C1596270rX4.LIZ(r5, r3, r2, r15, r7)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lb7
            java.util.Iterator r1 = r1.iterator()
        La8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof android.text.style.DynamicDrawableSpan
            if (r0 == 0) goto La8
        Lb6:
            return r4
        Lb7:
            java.lang.Boolean r0 = X.C1596230rX0.LIZLLL
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb6
            LIZIZ(r5, r3, r2, r15, r7)
            return r4
        Lc3:
            r1 = r4
            goto L8f
        Lc5:
            r11 = 0
            goto L5e
        Lc7:
            int r6 = r14.length()
            goto L58
        Lcc:
            r0 = r4
            goto L40
        Lcf:
            LIZIZ(r5, r3, r2, r15, r7)
            return r4
        Ld3:
            X.0rXN r12 = new X.0rXN
            r12.<init>()
            int r1 = r14.length()
            int r1 = r1 + r5
            r0 = 33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r15, r12, r5, r1, r0)
            X.0rXA r4 = new X.0rXA
            int r6 = r6 + r5
            r8 = 0
            r9 = -1
            r10 = r9
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        Lec:
            return r4
        Led:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1596230rX0.LIZ(java.lang.String, android.text.SpannableString, com.bytedance.android.live.base.model.message.ITextFormat, X.0rIz, com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece, int, X.0rXS):X.0rXA");
    }
}
