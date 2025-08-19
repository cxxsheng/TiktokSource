package X;

import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceTextImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.message.TextPieceTextImage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596180rWv {
    public static final List<Integer> LIZ;
    public static final Map<Integer, List<Integer>> LIZIZ;
    public static final Boolean LIZJ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ = linkedHashMap;
        LIZJ = C1414620mo5.LIZ.getValue();
        arrayList.add(51);
        arrayList.add(52);
        arrayList.add(53);
        arrayList.add(55);
        arrayList.add(56);
        arrayList.add(57);
        linkedHashMap.put(51, CollectionsKt__CollectionsJVMKt.listOf(7));
        linkedHashMap.put(50, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 51}));
        linkedHashMap.put(52, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 51, 50}));
        linkedHashMap.put(53, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 51, 50, 52}));
        linkedHashMap.put(58, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{34, 35}));
        linkedHashMap.put(59, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{53, 52, 50, 58, 34, 35, 4, 57}));
    }

    @JvmStatic
    public static final List<RenderPiece> LIZIZ(List<? extends IImageModel> badgeImageList) {
        Intrinsics.checkNotNullParameter(badgeImageList, "badgeImageList");
        List<RenderPiece> listLIZ = LIZ(badgeImageList);
        LJII(listLIZ);
        LJI(listLIZ);
        return listLIZ;
    }

    public static int LJFF(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.tex9.ut.ren14", "getTextColor$community_service_release", "java/lang/Exception", ProfileManager.VERSION);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    public static void LJII(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ITextPieceImage imageValue = ((RenderPiece) it.next()).getImageValue();
            if (imageValue != null) {
                imageValue.setNeedExtraSpace(true);
            }
        }
    }

    public static RenderPiece LIZJ(IImageModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getWidth() != 0 && model.getHeight() != 0) {
            return C1596190rWw.LIZJ("", model, (int) (C1587880rJX.LIZ() * model.getWidth()), (int) (C1587880rJX.LIZ() * model.getHeight()));
        }
        return C1596190rWw.LIZLLL("", model, C1587880rJX.LIZ() / 3.0f);
    }

    public static void LJI(List list) {
        IImageModel imageModel;
        IImageModel.IContent imageContent;
        String accessibilityText;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ITextPieceImage imageValue = ((RenderPiece) it.next()).getImageValue();
            if (imageValue != null && (imageModel = imageValue.getImageModel()) != null && (imageContent = imageModel.getImageContent()) != null && ((accessibilityText = imageContent.getAccessibilityText()) == null || accessibilityText.length() == 0)) {
                imageContent.setAccessibilityText("勋章");
            }
        }
    }

    public static RenderPiece LIZLLL(IImageModel model) {
        TextPieceTextImage textPieceTextImageLIZ;
        TextPieceTextImage textPieceTextImageLIZ2;
        Intrinsics.checkNotNullParameter(model, "model");
        TextPieceTextImage textPieceTextImage = null;
        if (model.getWidth() != 0 && model.getHeight() != 0) {
            int iLIZ = (int) (C1587880rJX.LIZ() * model.getWidth());
            int iLIZ2 = (int) (C1587880rJX.LIZ() * model.getHeight());
            RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
            renderPiece.setType(PieceType.IMAGE.getPieceType());
            renderPiece.setText("");
            InterfaceC1549605vH interfaceC1549605vH = C1549405vF.LIZ;
            if (interfaceC1549605vH != null && (textPieceTextImageLIZ2 = interfaceC1549605vH.LIZ()) != null) {
                textPieceTextImageLIZ2.setResourceType(ITextPieceImage.ResourceType.NetWork);
                textPieceTextImageLIZ2.setImageModel(model);
                textPieceTextImageLIZ2.setWidth(iLIZ);
                textPieceTextImageLIZ2.setHeight(iLIZ2);
                textPieceTextImage = textPieceTextImageLIZ2;
            }
            renderPiece.setImageValue(textPieceTextImage);
            return renderPiece;
        }
        float fLIZ = C1587880rJX.LIZ() / 3.0f;
        RenderPiece renderPiece2 = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece2.setType(PieceType.IMAGE.getPieceType());
        renderPiece2.setText("");
        InterfaceC1549605vH interfaceC1549605vH2 = C1549405vF.LIZ;
        if (interfaceC1549605vH2 != null && (textPieceTextImageLIZ = interfaceC1549605vH2.LIZ()) != null) {
            textPieceTextImageLIZ.setResourceType(ITextPieceImage.ResourceType.NetWork);
            textPieceTextImageLIZ.setImageModel(model);
            textPieceTextImageLIZ.setScaleX(fLIZ);
            textPieceTextImageLIZ.setScaleY(fLIZ);
            textPieceTextImage = textPieceTextImageLIZ;
        }
        renderPiece2.setImageValue(textPieceTextImage);
        return renderPiece2;
    }

    public static List LIZ(List list) {
        RenderPiece renderPieceLIZLLL;
        IImageModel imageModel;
        IImageModel imageModel2;
        IImageModel imageModel3;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IImageModel iImageModel = (IImageModel) it.next();
            if (iImageModel.getImageType() == 5 && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue).setTextType(2);
                ITextPieceImage imageValue2 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue2, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue2).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue3 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue3, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue3).setTextColor(LJFF(fontColor));
            } else if (iImageModel.getImageType() == 7 && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue4 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue4, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue4).setTextType(1);
                ITextPieceImage imageValue5 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue5, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue5).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue6 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue6, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor2 = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor2, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue6).setTextColor(LJFF(fontColor2));
            } else if (iImageModel.getImageType() == 50 && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue7 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue7, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue7).setTextType(4);
                ITextPieceImage imageValue8 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue8, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue8).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue9 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue9, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor3 = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor3, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue9).setTextColor(LJFF(fontColor3));
            } else if ((iImageModel.getImageType() == 51 || iImageModel.getImageType() == 55 || iImageModel.getImageType() == 56) && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue10 = renderPieceLIZLLL.getImageValue();
                if (imageValue10 != null && (imageModel = imageValue10.getImageModel()) != null) {
                    imageModel.setIsResizableImg(true);
                }
                ITextPieceImage imageValue11 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue11, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue11).setTextType(5);
                ITextPieceImage imageValue12 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue12, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue12).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue13 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue13, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor4 = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor4, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue13).setTextColor(LJFF(fontColor4));
                ITextPieceImage imageValue14 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue14, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue14).setTextSizeRate(0.55f);
            } else if ((iImageModel.getImageType() == 52 || iImageModel.getImageType() == 53) && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue15 = renderPieceLIZLLL.getImageValue();
                if (imageValue15 != null && (imageModel2 = imageValue15.getImageModel()) != null) {
                    imageModel2.setIsResizableImg(true);
                }
                ITextPieceImage imageValue16 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue16, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue16).setTextType(5);
                ITextPieceImage imageValue17 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue17, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue17).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue18 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue18, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor5 = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor5, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue18).setTextColor(LJFF(fontColor5));
                ITextPieceImage imageValue19 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue19, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue19).setTextSizeRate(0.55f);
            } else if (iImageModel.getImageType() == 57 && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue20 = renderPieceLIZLLL.getImageValue();
                if (imageValue20 != null && (imageModel3 = imageValue20.getImageModel()) != null) {
                    imageModel3.setIsResizableImg(true);
                }
                ITextPieceImage imageValue21 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue21, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue21).setTextType(5);
                ITextPieceImage imageValue22 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue22, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue22).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue23 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue23, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor6 = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor6, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue23).setTextColor(LJFF(fontColor6));
                ITextPieceImage imageValue24 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue24, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue24).setTextSizeRate(0.55f);
            } else if (iImageModel.getImageType() == 8 && IImageModel.IContent.CC.isValid(iImageModel.getImageContent())) {
                renderPieceLIZLLL = LIZLLL(iImageModel);
                ITextPieceImage imageValue25 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue25, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue25).setTextType(3);
                ITextPieceImage imageValue26 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue26, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue26).setTextContent(iImageModel.getImageContent().getName());
                ITextPieceImage imageValue27 = renderPieceLIZLLL.getImageValue();
                Intrinsics.checkNotNull(imageValue27, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor7 = iImageModel.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor7, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue27).setTextColor(LJFF(fontColor7));
            } else {
                renderPieceLIZLLL = LIZJ(iImageModel);
            }
            renderPieceLIZLLL.setBadgePiece(true);
            arrayList.add(renderPieceLIZLLL);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0225  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece> LJ(com.bytedance.android.live.base.model.user.IBaseUser r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1596180rWv.LJ(com.bytedance.android.live.base.model.user.IBaseUser, boolean, boolean):java.util.List");
    }
}
