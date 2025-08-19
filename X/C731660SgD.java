package X;

import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731660SgD {
    /* JADX WARN: Multi-variable type inference failed */
    public static final StickerItemModel LIZ(TextTemplateParams textTemplateParams, float f, int i, int i2, CreationData creationData) {
        String str;
        TextContent textContent;
        Intrinsics.checkNotNullParameter(textTemplateParams, "<this>");
        float x = textTemplateParams.getX();
        float y = textTemplateParams.getY();
        String value = null;
        Integer numValueOf = null;
        float f2 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        TextTemplateParam textTemplateParam = new TextTemplateParam(CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf), 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(1.0f), Float.valueOf(1.0f)), 0, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(fValueOf, fValueOf, fValueOf, fValueOf), new ArrayList());
        textTemplateParam.setStartTime(textTemplateParams.getStartTime() / 1000.0f);
        textTemplateParam.setDuration(f);
        Map<Integer, String> map = textTemplateParams.b;
        boolean z = true;
        if (map != null && !map.isEmpty()) {
            textTemplateParam.setTextList(new ArrayList());
            Map<Integer, String> map2 = textTemplateParams.b;
            if (map2 != null) {
                for (Map.Entry<Integer, String> entry : map2.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getValue())) {
                        List<TextContent> textList = textTemplateParam.getTextList();
                        int iIntValue = entry.getKey().intValue();
                        String value2 = entry.getValue();
                        String str2 = textTemplateParams.d.get(entry.getKey());
                        Float[] fArr = {Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2)};
                        f2 = f2;
                        textList.add(new TextContent(iIntValue, value2, f2, f2, CollectionsKt__CollectionsKt.mutableListOf(fArr), null, f2, f2, 0, 0, false, null, null, str2));
                    }
                }
            }
        }
        textTemplateParam.setLayer(textTemplateParams.getLayer());
        textTemplateParam.setRotation(textTemplateParams.getRotation());
        textTemplateParam.setScale(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(textTemplateParams.getScale()), Float.valueOf(textTemplateParams.getScale())));
        TextTemplateStickerModel textTemplateStickerModel = new TextTemplateStickerModel(-1, UUID.randomUUID().toString(), f2, f2, f2, f2, "", "", "", new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
        String uuid = textTemplateParams.getUuid();
        Intrinsics.checkNotNull(uuid);
        textTemplateStickerModel.setUuid(uuid);
        String str3 = textTemplateParams.a;
        Intrinsics.checkNotNull(str3);
        textTemplateStickerModel.setPath(str3);
        textTemplateStickerModel.setDependResIDList(CollectionsKt___CollectionsKt.toMutableList((Collection) textTemplateParams.h));
        textTemplateStickerModel.setDependResPathList(CollectionsKt___CollectionsKt.toMutableList((Collection) textTemplateParams.i));
        String str4 = textTemplateParams.f;
        if (str4 == null) {
            str4 = "";
        }
        textTemplateStickerModel.setEffectID(str4);
        textTemplateStickerModel.setResourceId(textTemplateParams.g);
        textTemplateStickerModel.setDynamicSticker(false);
        List<TextContent> textList2 = textTemplateParam.getTextList();
        if (textList2 != null && (textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textList2)) != null) {
            value = textContent.getValue();
        }
        textTemplateStickerModel.setTemplateText(value);
        textTemplateStickerModel.setStartTime((int) textTemplateParams.getStartTime());
        textTemplateStickerModel.setEndTime((int) textTemplateParams.getEndTime());
        textTemplateStickerModel.setUiStartTime((int) textTemplateParams.getStartTime());
        textTemplateStickerModel.setUiEndTime((int) textTemplateParams.getEndTime());
        textTemplateStickerModel.setLayer(textTemplateParams.getLayer());
        textTemplateStickerModel.setScale(textTemplateParams.getScale());
        if (textTemplateParams.getRotation() != f2) {
            z = false;
        }
        float rotation = textTemplateParams.getRotation();
        if (!z) {
            rotation = -rotation;
        }
        textTemplateStickerModel.setRotation(rotation);
        textTemplateStickerModel.setPresetUUIDs(textTemplateParams.getPresetUUIDs());
        textTemplateStickerModel.setStyle(textTemplateParams.j);
        textTemplateStickerModel.setSubtitlesId(textTemplateParams.u);
        textTemplateStickerModel.setSubtitlesTemplateId(textTemplateParams.v);
        textTemplateStickerModel.setTextColor(textTemplateParams.w);
        NLEStyText nLEStyText = (NLEStyText) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateParams.j);
        if (nLEStyText != null) {
            numValueOf = Integer.valueOf(nLEStyText.LIZ());
        }
        textTemplateStickerModel.setAlignMode(numValueOf);
        textTemplateStickerModel.setNormalTextSticker(textTemplateParams.l);
        textTemplateStickerModel.updateFromJson(i, i2, textTemplateParam, TextTemplateStickerTransformOpt.LIZ());
        for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : TextTemplateParams.TextTemplateBizDataKey.values()) {
            String str5 = textTemplateParams.z.get(textTemplateBizDataKey);
            if (str5 != null) {
                switch (C731490Sfw.LIZ[textTemplateBizDataKey.ordinal()]) {
                    case 1:
                        textTemplateStickerModel.setHasReadTextAudio(Boolean.parseBoolean(str5));
                        break;
                    case 2:
                        textTemplateStickerModel.setNleAudioTrackUuid(str5);
                        break;
                    case 3:
                        textTemplateStickerModel.setAudioTrackDuration(Integer.parseInt(str5));
                        break;
                    case 4:
                        textTemplateStickerModel.setTabId(str5);
                        break;
                    case 5:
                        textTemplateStickerModel.setSpeakerID(str5);
                        break;
                    case 6:
                        textTemplateStickerModel.setVoiceEffectId(str5);
                        break;
                    case 7:
                        C433200Grz c433200Grz = C433200Grz.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("toModel it.templateTTSBindId = ");
                        sb.append(str5);
                        C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
                        textTemplateStickerModel.setTemplateTTSBindId(str5);
                        break;
                    case 8:
                        C433200Grz c433200Grz2 = C433200Grz.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("toModel it.nleAudioTrackUuidFromTemplate = ");
                        sb2.append(str5);
                        C1G59.LIZJ(c433200Grz2, StringBuilderCache.release(sb2));
                        textTemplateStickerModel.setTemplateOriginalSlotId(str5);
                        break;
                    case 9:
                        C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("it.audioTrackFilePath = ");
                        sb3.append(str5);
                        C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                        textTemplateStickerModel.setAudioTrackFilePath(str5);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        textTemplateStickerModel.setUseNewTextTemplate(textTemplateParams.f13185m);
        if (C733590SjK.LIZ(textTemplateStickerModel)) {
            textTemplateStickerModel.setNeedExtraBoundingBoxPadding(Boolean.TRUE);
            float f3 = 2;
            textTemplateStickerModel.setOffsetX((x - 0.5f) * f3);
            textTemplateStickerModel.setOffsetY((0.5f - y) * f3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("offsetY: ");
            sb4.append(textTemplateStickerModel.getOffsetY());
            StringBuilderCache.release(sb4);
        } else {
            if (textTemplateParams.f13185m) {
                textTemplateStickerModel.setNeedExtraBoundingBoxPadding(Boolean.TRUE);
                textTemplateStickerModel.getTemplateTextColors().clear();
                textTemplateStickerModel.getTemplateTextModes().clear();
                textTemplateStickerModel.getTemplateAlignModes().clear();
                textTemplateStickerModel.getTemplateFontTypes().clear();
                Iterator it = textTemplateParams.o.keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue2 = ((Number) it.next()).intValue();
                    C713940Rsj c713940Rsj = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(iIntValue2));
                    if (c713940Rsj != null) {
                        Integer num = c713940Rsj.LIZ;
                        if (num != null) {
                            textTemplateStickerModel.getTemplateTextColors().put(Integer.valueOf(iIntValue2), Integer.valueOf(num.intValue()));
                        }
                        Integer num2 = c713940Rsj.LIZIZ;
                        if (num2 != null) {
                            textTemplateStickerModel.getTemplateTextModes().put(Integer.valueOf(iIntValue2), Integer.valueOf(num2.intValue()));
                        }
                        Integer num3 = c713940Rsj.LIZJ;
                        if (num3 != null) {
                            textTemplateStickerModel.getTemplateAlignModes().put(Integer.valueOf(iIntValue2), Integer.valueOf(num3.intValue()));
                        }
                        str = c713940Rsj.LIZLLL;
                    } else {
                        str = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(str)) {
                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                        Map<Integer, String> templateFontTypes = textTemplateStickerModel.getTemplateFontTypes();
                        Intrinsics.checkNotNull(c713940Rsj);
                        String str6 = c713940Rsj.LIZLLL;
                        Intrinsics.checkNotNull(str6);
                        templateFontTypes.put(numValueOf2, str6);
                    }
                }
            } else {
                textTemplateStickerModel.setNeedExtraBoundingBoxPadding(textTemplateParams.k);
            }
            textTemplateStickerModel.setInPixelTemplate(StringExtKt.isNotNullOrEmpty(textTemplateParams.getPresetUUIDs()));
        }
        StickerItemModel stickerItemModel = new StickerItemModel(textTemplateParams.f, textTemplateParams.a, GsonProtectorUtils.toJson(CukaieManifest.LJ(), textTemplateStickerModel), -textTemplateParams.getLayer(), true, (int) textTemplateParams.getStartTime(), (int) textTemplateParams.getEndTime(), C737390SpS.LIZ(23));
        stickerItemModel.scale = textTemplateParams.getScale();
        stickerItemModel.maxScale = 11.0f;
        textTemplateParams.setRotation(textTemplateParams.getRotation());
        stickerItemModel.rotateAngle = textTemplateParams.getRotation();
        stickerItemModel.extra2 = textTemplateParams.getUuid();
        stickerItemModel.uiStartTime = (int) textTemplateParams.getStartTime();
        stickerItemModel.uiEndTime = (int) textTemplateParams.getEndTime();
        stickerItemModel.startTime = (int) textTemplateParams.getStartTime();
        stickerItemModel.endTime = (int) textTemplateParams.getEndTime();
        stickerItemModel.subtitlesId = textTemplateParams.u;
        stickerItemModel.subtitlesTemplateId = textTemplateParams.v;
        stickerItemModel.isUseNewTextTemplate = textTemplateParams.f13185m;
        if (!C733590SjK.LIZ(textTemplateStickerModel)) {
            stickerItemModel.inPixelTemplate = StringExtKt.isNotNullOrEmpty(textTemplateParams.getPresetUUIDs());
        }
        Pair<String, String> pairLJJJJL = MobUtilsKt.LJJJJL(creationData);
        String first = pairLJJJJL.getFirst();
        String second = pairLJJJJL.getSecond();
        stickerItemModel.editable = textTemplateParams.getEditable();
        stickerItemModel.stickerMobParams = new StickerMobParams("mv_auto", "pixel_template", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", StringExtKt.isNotNullOrEmpty(textTemplateParams.getPresetUUIDs()), false, false, false, false, first, second);
        return stickerItemModel;
    }
}
