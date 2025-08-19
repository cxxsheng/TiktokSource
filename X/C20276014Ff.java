package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagContainerTemplate;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagElementType;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelImageInfo;
import com.ss.ugc.aweme.LabelMultiImagesInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20276014Ff {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(LabelElement labelElement) {
        if (labelElement.type != TemplateTagElementType.IMAGE.getValue() && labelElement.type != TemplateTagElementType.MULTI_IMAGES.getValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(LabelElement labelElement) {
        if (labelElement.type != TemplateTagElementType.TEXT.getValue() && labelElement.type != TemplateTagElementType.MULTI_TEXTS.getValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(LabelElement labelElement) {
        boolean z;
        List<LabelImageInfo> list;
        LabelImageInfo labelImageInfo;
        UrlModel urlModel;
        List<String> urlList;
        String str;
        LabelMultiImagesInfo labelMultiImagesInfo = labelElement.multiImages;
        if (labelMultiImagesInfo != null && (list = labelMultiImagesInfo.images) != null && (labelImageInfo = (LabelImageInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (urlModel = labelImageInfo.image) != null && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static boolean LIZLLL(LabelContainer containerData) {
        Intrinsics.checkNotNullParameter(containerData, "containerData");
        int i = containerData.template;
        TemplateTagContainerTemplate templateTagContainerTemplate = TemplateTagContainerTemplate.TEXT;
        if (i >= templateTagContainerTemplate.getValue()) {
            TemplateTagContainerTemplate templateTagContainerTemplate2 = TemplateTagContainerTemplate.IMAGE_TEXT_IMAGE;
            if (i <= templateTagContainerTemplate2.getValue()) {
                List<LabelElement> list = containerData.elements;
                if (list != null && !list.isEmpty()) {
                    if (i == templateTagContainerTemplate.getValue()) {
                        if (list.size() != 1) {
                            C1900080zR5.LIZJ("TemplateTagDataVal", "verify: TEXT size error");
                            return false;
                        }
                        LabelElement labelElement = list.get(0);
                        Intrinsics.checkNotNullExpressionValue(labelElement, "get(...)");
                        if (!LIZJ(labelElement)) {
                            C1900080zR5.LIZJ("TemplateTagDataVal", "verify: TEXT type error");
                            return false;
                        }
                    } else {
                        if (i == TemplateTagContainerTemplate.IMAGE_TEXT.getValue()) {
                            if (list.size() != 2) {
                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT size error");
                                return false;
                            }
                            LabelElement labelElement2 = list.get(0);
                            Intrinsics.checkNotNullExpressionValue(labelElement2, "get(...)");
                            if (LIZIZ(labelElement2)) {
                                LabelElement labelElement3 = list.get(1);
                                Intrinsics.checkNotNullExpressionValue(labelElement3, "get(...)");
                                if (LIZJ(labelElement3)) {
                                    LabelElement labelElement4 = list.get(0);
                                    Intrinsics.checkNotNullExpressionValue(labelElement4, "get(...)");
                                    if (!LIZ(labelElement4)) {
                                        C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT url error");
                                        return false;
                                    }
                                }
                            }
                            C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT type error");
                            return false;
                        }
                        if (i == TemplateTagContainerTemplate.IMAGE.getValue()) {
                            if (list.size() != 1) {
                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE size error");
                                return false;
                            }
                            LabelElement labelElement5 = list.get(0);
                            Intrinsics.checkNotNullExpressionValue(labelElement5, "get(...)");
                            if (!LIZIZ(labelElement5)) {
                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE type error");
                                return false;
                            }
                            LabelElement labelElement6 = list.get(0);
                            Intrinsics.checkNotNullExpressionValue(labelElement6, "get(...)");
                            if (!LIZ(labelElement6)) {
                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT url error");
                                return false;
                            }
                        } else {
                            if (i == TemplateTagContainerTemplate.TEXT_IMAGE.getValue()) {
                                if (list.size() != 2) {
                                    C1900080zR5.LIZJ("TemplateTagDataVal", "verify: TEXT_IMAGE size error");
                                    return false;
                                }
                                LabelElement labelElement7 = list.get(0);
                                Intrinsics.checkNotNullExpressionValue(labelElement7, "get(...)");
                                if (LIZJ(labelElement7)) {
                                    LabelElement labelElement8 = list.get(1);
                                    Intrinsics.checkNotNullExpressionValue(labelElement8, "get(...)");
                                    if (LIZIZ(labelElement8)) {
                                        LabelElement labelElement9 = list.get(1);
                                        Intrinsics.checkNotNullExpressionValue(labelElement9, "get(...)");
                                        if (!LIZ(labelElement9)) {
                                            C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT url error");
                                            return false;
                                        }
                                    }
                                }
                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: TEXT_IMAGE type error");
                                return false;
                            }
                            if (i == templateTagContainerTemplate2.getValue()) {
                                if (list.size() != 3) {
                                    C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT_IMAGE size error");
                                    return false;
                                }
                                LabelElement labelElement10 = list.get(0);
                                Intrinsics.checkNotNullExpressionValue(labelElement10, "get(...)");
                                if (LIZIZ(labelElement10)) {
                                    LabelElement labelElement11 = list.get(1);
                                    Intrinsics.checkNotNullExpressionValue(labelElement11, "get(...)");
                                    if (LIZJ(labelElement11)) {
                                        LabelElement labelElement12 = list.get(2);
                                        Intrinsics.checkNotNullExpressionValue(labelElement12, "get(...)");
                                        if (LIZIZ(labelElement12)) {
                                            LabelElement labelElement13 = list.get(0);
                                            Intrinsics.checkNotNullExpressionValue(labelElement13, "get(...)");
                                            if (!LIZ(labelElement13)) {
                                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT url error");
                                                return false;
                                            }
                                            LabelElement labelElement14 = list.get(2);
                                            Intrinsics.checkNotNullExpressionValue(labelElement14, "get(...)");
                                            if (!LIZ(labelElement14)) {
                                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT url error");
                                                return false;
                                            }
                                        }
                                    }
                                }
                                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: IMAGE_TEXT_IMAGE type error");
                                return false;
                            }
                        }
                    }
                    return true;
                }
                C1900080zR5.LIZJ("TemplateTagDataVal", "verify: elements is empty");
                return false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify: templateValue ");
        sb.append(i);
        sb.append(" outside");
        C1900080zR5.LIZJ("TemplateTagDataVal", StringBuilderCache.release(sb));
        return false;
    }
}
