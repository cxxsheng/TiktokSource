package X;

import android.graphics.Typeface;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTemplateStickerParam;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734120SkB {
    public static final ImageStickerItemModel LIZ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        return new ImageStickerItemModel(stickerItemModel.type, stickerItemModel.w, stickerItemModel.h, stickerItemModel.currentOffsetX, stickerItemModel.currentOffsetY, stickerItemModel.scale, -stickerItemModel.rotateAngle, stickerItemModel.path, null, "", false, stickerItemModel.layerWeight, new String[0], null, -1, "", stickerItemModel.stickerMobParams);
    }

    public static final String LJFF(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final ImageStickerItemModel LIZJ(StickerItemModel stickerItemModel) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        Object objFromJson = GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, (Class<Object>) TextStickerData.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        TextStickerData textStickerData = (TextStickerData) objFromJson;
        C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
        String fontType = textStickerData.getFontType();
        c0t36LJIIIIZZ.getClass();
        C1371380lgL c1371380lgLLJ = C0T36.LJ(fontType);
        int i = stickerItemModel.type;
        float f = stickerItemModel.currentOffsetX;
        float f2 = stickerItemModel.currentOffsetY;
        float f3 = stickerItemModel.scale;
        float f4 = stickerItemModel.rotateAngle;
        int bgMode = textStickerData.getBgMode();
        int color = textStickerData.getColor();
        if (c1371380lgLLJ != null) {
            zLIZIZ = c1371380lgLLJ.LIZIZ();
        } else {
            C0T36 c0t36LJIIIIZZ2 = C0T36.LJIIIIZZ();
            c0t36LJIIIIZZ2.getClass();
            ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZ;
            if (threadSafeLinkedHashMap.get(c0t36LJIIIIZZ2.LIZIZ) != null) {
                zLIZIZ = ((C1371380lgL) threadSafeLinkedHashMap.get(c0t36LJIIIIZZ2.LIZIZ)).LIZIZ();
            } else {
                zLIZIZ = false;
            }
        }
        return new ImageStickerItemModel(i, 0.0f, 0.0f, f, f2, f3, f4, stickerItemModel.path, new ImageTextStickerParam(bgMode, color, zLIZIZ, textStickerData.getAlign(), C744300T1l.LJIILLIIL(textStickerData.getTextWrapList()), textStickerData.getFontSize(), 4.0f, textStickerData.getFontType()), "", false, stickerItemModel.layerWeight, new String[0], null, -1, "", null);
    }

    public static final TextStickerModel LJI(ImageStickerItemModel imageStickerItemModel) {
        int textMode;
        int textColor;
        int alignMode;
        List<String> arrayList;
        float fontSize;
        float strokeWidth;
        String fontType;
        Intrinsics.checkNotNullParameter(imageStickerItemModel, "<this>");
        TextStickerModel textStickerModel = new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
        textStickerModel.setCenterX(imageStickerItemModel.getOffsetX());
        textStickerModel.setCenterY(imageStickerItemModel.getOffsetY());
        textStickerModel.setScale(imageStickerItemModel.getScale());
        textStickerModel.setRotation(imageStickerItemModel.getAngle());
        ImageTextStickerParam textParam = imageStickerItemModel.getTextParam();
        if (textParam != null) {
            textMode = textParam.getTextMode();
        } else {
            textMode = 1;
        }
        textStickerModel.setTextMode(textMode);
        ImageTextStickerParam textParam2 = imageStickerItemModel.getTextParam();
        if (textParam2 != null) {
            textColor = textParam2.getTextColor();
        } else {
            textColor = -1;
        }
        textStickerModel.setTextColor(textColor);
        ImageTextStickerParam textParam3 = imageStickerItemModel.getTextParam();
        if (textParam3 != null) {
            alignMode = textParam3.getAlignMode();
        } else {
            alignMode = 2;
        }
        textStickerModel.setAlignMode(alignMode);
        ImageTextStickerParam textParam4 = imageStickerItemModel.getTextParam();
        if (textParam4 == null || (arrayList = textParam4.getTextList()) == null) {
            arrayList = new ArrayList<>();
        }
        textStickerModel.setTextList(arrayList);
        ImageTextStickerParam textParam5 = imageStickerItemModel.getTextParam();
        if (textParam5 != null) {
            fontSize = textParam5.getFontSize();
        } else {
            fontSize = 28.0f;
        }
        textStickerModel.setFontSize(fontSize);
        ImageTextStickerParam textParam6 = imageStickerItemModel.getTextParam();
        if (textParam6 != null) {
            strokeWidth = textParam6.getStrokeWidth();
        } else {
            strokeWidth = 4.0f;
        }
        textStickerModel.setStrokeWidth(strokeWidth);
        ImageTextStickerParam textParam7 = imageStickerItemModel.getTextParam();
        if (textParam7 != null) {
            fontType = textParam7.getFontType();
        } else {
            fontType = null;
        }
        textStickerModel.setFontType(fontType);
        C734130SkC.LIZIZ(textStickerModel);
        return textStickerModel;
    }

    public static final List<ImageStickerItemModel> LIZIZ(List<? extends BaseSticker> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (BaseSticker baseSticker : list) {
            if (baseSticker instanceof C733480Sj9) {
                C733480Sj9 c733480Sj9 = (C733480Sj9) baseSticker;
                Intrinsics.checkNotNullParameter(c733480Sj9, "<this>");
                arrayList.add(new ImageStickerItemModel(c733480Sj9.L.LIZIZ.getInfoStickerType(), c733480Sj9.LJJLIIIJJI(), c733480Sj9.LJJIL(), c733480Sj9.LJIL(), c733480Sj9.LJJ(), c733480Sj9.LJJJJZI(), -c733480Sj9.LJJJJLI(), c733480Sj9.L.LIZIZ.getPath(), null, c733480Sj9.L.LIZIZ.getStickerId(), c733480Sj9.L.LIZIZ.getHasTextSticker(), c733480Sj9.LJJJIL(), c733480Sj9.L.LIZIZ.getExtras(), null, -1, "", c733480Sj9.L.LIZIZ.getMobParams()));
            } else if (baseSticker instanceof TextStickerV2) {
                TextStickerV2 textStickerV2 = (TextStickerV2) baseSticker;
                Intrinsics.checkNotNullParameter(textStickerV2, "<this>");
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                Typeface typeface = textStickerV2.LLIILII().LIZIZ.getTypeface();
                c0t36LJIIIIZZ.getClass();
                arrayList.add(new ImageStickerItemModel(textStickerV2.K, textStickerV2.LJJI().getWidth(), textStickerV2.LJJI().getHeight(), textStickerV2.LLIILII().LIZIZ.getCenterX(), textStickerV2.LLIILII().LIZIZ.getCenterY(), textStickerV2.LLIILII().LIZIZ.getScale(), textStickerV2.LLIILII().LIZIZ.getRotation(), null, new ImageTextStickerParam(textStickerV2.LLIILII().LIZIZ.getTextMode(), textStickerV2.LLIILII().LIZIZ.getTextColor(), textStickerV2.LLIILII().LIZIZ.getApplyShadow(), textStickerV2.LLIILII().LIZIZ.getAlignMode(), textStickerV2.LLIILII().LIZIZ.getTextList(), textStickerV2.LLIILII().LIZIZ.getFontSize(), textStickerV2.LLIILII().LIZIZ.getStrokeWidth(), C0T36.LJIIIZ(typeface)), "", false, textStickerV2.LJJJIL(), new String[0], null, -1, "", null));
            } else if (baseSticker instanceof C733600SjL) {
                C733600SjL c733600SjL = (C733600SjL) baseSticker;
                Intrinsics.checkNotNullParameter(c733600SjL, "<this>");
                TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
                textTemplateStickerModel.setLayer(c733600SjL.LJJJIL());
                float width = textTemplateStickerModel.getWidth();
                float height = textTemplateStickerModel.getHeight();
                float offsetX = textTemplateStickerModel.getOffsetX();
                float offsetY = textTemplateStickerModel.getOffsetY();
                float scale = textTemplateStickerModel.getScale();
                float rotation = textTemplateStickerModel.getRotation();
                String path = textTemplateStickerModel.getPath();
                String effectID = textTemplateStickerModel.getEffectID();
                int iLJJJIL = c733600SjL.LJJJIL();
                String tabId = textTemplateStickerModel.getTabId();
                List<String> dependResIDList = textTemplateStickerModel.getDependResIDList();
                List<String> dependResPathList = textTemplateStickerModel.getDependResPathList();
                float centerX = textTemplateStickerModel.getCenterX();
                float centerY = textTemplateStickerModel.getCenterY();
                List<TextContent> textList = textTemplateStickerModel.getTextList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textList, 10));
                Iterator<T> it = textList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((TextContent) it.next()).getValue());
                }
                arrayList.add(new ImageStickerItemModel(23, width, height, offsetX, offsetY, scale, rotation, path, null, effectID, false, iLJJJIL, new String[0], new ImageTemplateStickerParam(tabId, dependResIDList, dependResPathList, centerX, centerY, arrayList2, textTemplateStickerModel.getTextMode(), textTemplateStickerModel.getTextColor(), textTemplateStickerModel.getAlignMode(), textTemplateStickerModel.getFontType(), textTemplateStickerModel.getTemplateText()), -1, "", null));
            }
        }
        return arrayList;
    }

    public static final TextTemplateStickerModel LJII(ImageStickerItemModel imageStickerItemModel) {
        String tabId;
        Intrinsics.checkNotNullParameter(imageStickerItemModel, "<this>");
        float width = imageStickerItemModel.getWidth();
        float height = imageStickerItemModel.getHeight();
        String filePath = imageStickerItemModel.getFilePath();
        String str = "";
        if (filePath == null) {
            filePath = "";
        }
        String stickerId = imageStickerItemModel.getStickerId();
        ImageTemplateStickerParam textTemplateParam = imageStickerItemModel.getTextTemplateParam();
        if (textTemplateParam != null && (tabId = textTemplateParam.getTabId()) != null) {
            str = tabId;
        }
        TextTemplateStickerModel textTemplateStickerModel = new TextTemplateStickerModel(-1, UUID.randomUUID().toString(), imageStickerItemModel.getOffsetX(), imageStickerItemModel.getOffsetY(), width, height, str, stickerId, filePath, new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
        textTemplateStickerModel.setLayer(imageStickerItemModel.getSubLayer());
        textTemplateStickerModel.setIndex(imageStickerItemModel.getVeIndex());
        textTemplateStickerModel.setRotation(imageStickerItemModel.getAngle());
        textTemplateStickerModel.setScale(imageStickerItemModel.getScale());
        ImageTemplateStickerParam textTemplateParam2 = imageStickerItemModel.getTextTemplateParam();
        if (textTemplateParam2 != null) {
            textTemplateStickerModel.setCenterX(textTemplateParam2.getX());
            textTemplateStickerModel.setCenterY(textTemplateParam2.getY());
            textTemplateStickerModel.setTabId(textTemplateParam2.getTabId());
            textTemplateStickerModel.setDependResIDList(textTemplateParam2.getDependResIDList());
            textTemplateStickerModel.setDependResPathList(textTemplateParam2.getDependResPathList());
            List<String> textList = textTemplateParam2.getTextList();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textList, 10));
            int i = 0;
            for (Object obj : textList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new TextContent(i, (String) obj, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
                i = i2;
            }
            textTemplateStickerModel.setTextList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
            textTemplateStickerModel.setTextMode(textTemplateParam2.getTextMode());
            textTemplateStickerModel.setTextColor(textTemplateParam2.getTextColor());
            textTemplateStickerModel.setAlignMode(textTemplateParam2.getAlignMode());
            textTemplateStickerModel.setFontType(textTemplateParam2.getFontType());
            textTemplateStickerModel.setTemplateText(textTemplateParam2.getTemplateText());
        }
        return textTemplateStickerModel;
    }

    public static final C0SFO LIZLLL(ImageStickerItemModel imageStickerItemModel, C0SCY factory) {
        Intrinsics.checkNotNullParameter(imageStickerItemModel, "<this>");
        Intrinsics.checkNotNullParameter(factory, "factory");
        float offsetX = imageStickerItemModel.getOffsetX();
        float offsetY = imageStickerItemModel.getOffsetY();
        float scale = imageStickerItemModel.getScale();
        C733290Siq c733290SiqLIZIZ = factory.LIZIZ(offsetX, offsetY, 0.0f, 0.0f, imageStickerItemModel.getWidth(), imageStickerItemModel.getHeight(), 1.0f, -imageStickerItemModel.getAngle(), scale, 0.0f, 0.0f, 1.0f, 0, 0, 0, 0, 0, 0, imageStickerItemModel.getSubLayer(), true, true, true, true, true, true, false, false, true, true, true, null, CollectionsKt__CollectionsKt.emptyList());
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        infoStickerBizModel.setIndex(imageStickerItemModel.getVeIndex());
        String filePath = imageStickerItemModel.getFilePath();
        if (filePath == null) {
            filePath = "";
        }
        infoStickerBizModel.setPath(filePath);
        infoStickerBizModel.setStickerId(imageStickerItemModel.getStickerId());
        infoStickerBizModel.setInfoStickerType(imageStickerItemModel.getType());
        infoStickerBizModel.setHasTextSticker(imageStickerItemModel.getHasTextSticker());
        infoStickerBizModel.setSubLayer(imageStickerItemModel.getSubLayer());
        infoStickerBizModel.setExtras(imageStickerItemModel.getExtras());
        infoStickerBizModel.setMobParams(imageStickerItemModel.getMobParams());
        return new C0SFO(c733290SiqLIZIZ, infoStickerBizModel);
    }

    public static final ImageStickerItemModel LJ(ImageStickerItemModel imageStickerItemModel, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(imageStickerItemModel, "<this>");
        ImageStickerItemModel imageStickerItemModel2 = new ImageStickerItemModel(imageStickerItemModel.getType(), f, f2, f3, f4, imageStickerItemModel.getScale(), imageStickerItemModel.getAngle(), imageStickerItemModel.getFilePath(), imageStickerItemModel.getTextParam(), imageStickerItemModel.getStickerId(), imageStickerItemModel.getHasTextSticker(), imageStickerItemModel.getSubLayer(), new String[0], null, -1, "", null);
        imageStickerItemModel2.setTextTemplateParam(imageStickerItemModel.getTextTemplateParam());
        imageStickerItemModel2.setVeIndex(imageStickerItemModel.getVeIndex());
        imageStickerItemModel2.setExtras(imageStickerItemModel.getExtras());
        imageStickerItemModel2.setMobParams(imageStickerItemModel.getMobParams());
        return imageStickerItemModel2;
    }
}
