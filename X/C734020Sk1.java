package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.sticker.text2.edit.video.VideoTextStickerEditScene$textTemplateController$2$1;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734020Sk1 extends AbstractC737950SqM {
    public final InterfaceC734040Sk3 LJI;

    @Override // X.AbstractC737950SqM
    public final void LJIIIIZZ() {
    }

    @Override // X.AbstractC737950SqM
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC737950SqM
    public final int LIZJ() {
        int i;
        C733600SjL c733600SjL = this.LIZLLL;
        if (c733600SjL != null) {
            InterfaceC734140SkD textStickerApi = this.LJI.getTextStickerApi();
            i = 0;
            if (textStickerApi != null) {
                textStickerApi.o71(c733600SjL, 0);
            }
            LJIIJ(false);
        } else {
            i = -1;
        }
        this.LIZLLL = null;
        return i;
    }

    public final boolean LJIILLIIL() {
        if (!TextTemplateStickerTransformOpt.LIZ() && !this.LJI.LJLJJLL().invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    public final float LJIILL() {
        float fLIZJ;
        if (LJIILLIIL()) {
            fLIZJ = this.LJI.LJFF().invoke().getSecond().floatValue();
        } else {
            C736350Snm.LIZ.getClass();
            fLIZJ = C736350Snm.LIZJ(null);
        }
        return fLIZJ / 3.0f;
    }

    public final float LJIILJJIL() {
        if (LJIILLIIL()) {
            return this.LJI.LJFF().invoke().getFirst().floatValue() / 2.0f;
        }
        if (C098S.LIZIZ(this.LJI.LIZJ().invoke()) || (C098S.LIZIZ(this.LJI.LJLJJLL().invoke()) && ExtensionKt.LJIIJ())) {
            float fFloatValue = this.LJI.LJFF().invoke().getFirst().floatValue() / 2.0f;
            C0S5E c0s5e = C0S5E.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("editInputScreenCenterX = ");
            sb.append(fFloatValue);
            c0s5e.LIZ(StringBuilderCache.release(sb));
            return fFloatValue;
        }
        C736350Snm.LIZ.getClass();
        return C736350Snm.LJ(null) / 2.0f;
    }

    @Override // X.AbstractC737950SqM
    public final void LJ() {
        Pair<Integer, Integer> pairInvoke;
        String str;
        float fLJII;
        float fLJIILJJIL;
        int iIntValue;
        int iMax;
        Pair pairLIZIZ;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        TextTemplateParam textTemplateParamLIZIZ;
        InterfaceC732900SiD editor = this.LJI.getEditor();
        float fLJIILL = LJIILL();
        boolean zLJIILLIIL = LJIILLIIL();
        if (zLJIILLIIL || this.LJI.LIZJ().invoke().booleanValue() || (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ())) {
            pairInvoke = this.LJI.LJFF().invoke();
        } else {
            C733600SjL c733600SjL = this.LIZLLL;
            if (c733600SjL != null) {
                str = c733600SjL.j;
            } else {
                str = null;
            }
            VESize vESizeLJJIIJ = editor.LJJIIJ(str);
            pairInvoke = TuplesKt.to(Integer.valueOf(vESizeLJJIIJ.width), Integer.valueOf(vESizeLJJIIJ.height));
        }
        if (this.LJI.LJLJJLL().invoke().booleanValue()) {
            pairLIZIZ = AbstractC737950SqM.LIZIZ(LJIILJJIL(), LJIILL(), pairInvoke, zLJIILLIIL);
        } else if (this.LJI.LIZJ().invoke().booleanValue() || (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ())) {
            Pair<Integer, Integer> pairLIZIZ2 = C0LLV.LIZIZ();
            fLJIILL = LJIILL() + (((pairLIZIZ2.getSecond().floatValue() * 1.0f) - pairInvoke.getSecond().floatValue()) / 4);
            if (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ()) {
                int iIntValue2 = pairLIZIZ2.getSecond().intValue();
                fLJII = 1 - (((fLJIILL - (Math.max(iIntValue2 - r8, 0) / 2.0f)) * 2.0f) / pairInvoke.getSecond().intValue());
            } else {
                fLJII = C733960Sjv.LJII(fLJIILL, pairLIZIZ2.getSecond().intValue(), pairInvoke.getSecond().intValue());
            }
            if (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ()) {
                fLJIILJJIL = LJIILJJIL();
                int iIntValue3 = pairLIZIZ2.getFirst().intValue();
                iIntValue = pairInvoke.getFirst().intValue();
                iMax = Math.max(iIntValue3 - iIntValue, 0);
            } else {
                fLJIILJJIL = LJIILJJIL();
                int iIntValue4 = pairLIZIZ2.getFirst().intValue();
                iIntValue = pairInvoke.getFirst().intValue();
                iMax = iIntValue4 - iIntValue;
            }
            pairLIZIZ = TuplesKt.to(Float.valueOf((((fLJIILJJIL - (iMax / 2.0f)) * 2.0f) / iIntValue) - 1), Float.valueOf(fLJII));
        } else {
            pairLIZIZ = AbstractC737950SqM.LIZIZ(LJIILJJIL(), LJIILL(), pairInvoke, zLJIILLIIL);
        }
        float fFloatValue = ((Number) pairLIZIZ.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pairLIZIZ.getSecond()).floatValue();
        C733600SjL c733600SjL2 = this.LIZLLL;
        if (c733600SjL2 != null) {
            TextTemplateStickerModel textTemplateStickerModel2 = c733600SjL2.L.LIZIZ;
            String uuid = textTemplateStickerModel2.getUuid();
            textTemplateStickerModel2.setOffsetX(fFloatValue);
            textTemplateStickerModel2.setOffsetY(fFloatValue2);
            C733920Sjr c733920SjrInvoke = this.LJI.LJII().invoke();
            C733910Sjq c733910SjqInvoke = this.LJI.LJ().invoke();
            if ((this.LJI.LJLJJLL().invoke().booleanValue() || (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ())) && c733920SjrInvoke != null && c733910SjqInvoke != null) {
                float f = 2;
                float f2 = (c733920SjrInvoke.LIZLLL - c733910SjqInvoke.LIZLLL) / f;
                textTemplateStickerModel2.setCenterY(fLJIILL + f2);
                textTemplateStickerModel2.setCenterX(LJIILJJIL() + ((c733920SjrInvoke.LIZJ - c733910SjqInvoke.LIZJ) / f));
            } else {
                textTemplateStickerModel2.setCenterX(LJIILJJIL());
                textTemplateStickerModel2.setCenterY(fLJIILL);
            }
            textTemplateStickerModel2.setRotation(0.0f);
            textTemplateStickerModel2.setScale(1.0f);
            editor.LLFZ(uuid, C733960Sjv.LJIIIIZZ(fFloatValue), C733960Sjv.LJIIIZ(fFloatValue2), 1.0f, 0.0f, 1.0f, 0L, Long.valueOf(editor.LJJLIIIJ(r4)), null, c733600SjL2.j, null);
            String strLJLJI = editor.LJLJI(uuid, c733600SjL2.j);
            if (strLJLJI != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLJLJI)) != null) {
                textTemplateStickerModel2.setTextList(textTemplateParamLIZIZ.getTextList());
            }
            c733600SjL2.LLILII();
        }
        C733600SjL c733600SjL3 = this.LIZLLL;
        if (c733600SjL3 != null && (c732290ShE = c733600SjL3.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
            TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) this.LJ.getValue();
            String effectID = textTemplateStickerModel.getEffectID();
            C2301101EvR c2301101EvR = new C2301101EvR(textTemplateStickerModel.getDependResJsonString(), textTemplateStickerModel.getDependResIDList(), textTemplateStickerModel.getDependResPathList());
            textTemplateEffectHelper.getClass();
            Intrinsics.checkNotNullParameter(effectID, "effectID");
            if (!C1383040lz9.LIZ(textTemplateEffectHelper.LIZJ, effectID)) {
                C1383040lz9.LIZIZ(textTemplateEffectHelper.LIZJ, effectID, c2301101EvR);
            }
        }
    }

    @Override // X.AbstractC737950SqM
    public final void LJII(TextStickerV2 textStickerV2) {
        InterfaceC734300SkT interfaceC734300SkTLJI = this.LJI.LJI();
        if (interfaceC734300SkTLJI != null) {
            interfaceC734300SkTLJI.jS(textStickerV2);
        }
    }

    @Override // X.AbstractC737950SqM
    public final void LJIIJ(boolean z) {
        InterfaceC732900SiD editor = this.LJI.getEditor();
        C733600SjL c733600SjL = this.LIZLLL;
        if (c733600SjL != null) {
            TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
            if (z) {
                editor.LJJIIZI(textTemplateStickerModel.getUuid(), c733600SjL.j);
                editor.LJLLI(c733600SjL.j);
            } else {
                editor.LJIILLIIL(c733600SjL.j);
            }
        }
    }

    @Override // X.AbstractC737950SqM
    public final void LIZ(TextTemplateStickerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LIZJ();
        InterfaceC732900SiD editor = this.LJI.getEditor();
        if (model.getSegment() != null) {
            C733600SjL c733600SjLUn = null;
            if (1 != 0 && (this.LJI.LIZJ().invoke().booleanValue() || this.LJI.LIZIZ().invoke().booleanValue())) {
                NLETrackSlot segment = model.getSegment();
                Intrinsics.checkNotNull(segment);
                editor.LJJJJL(segment, model.getPresetUUIDs(), this.LJI.LIZ().invoke());
                InterfaceC734140SkD textStickerApi = this.LJI.getTextStickerApi();
                if (textStickerApi != null) {
                    c733600SjLUn = textStickerApi.Un(model, this.LJI.LIZ().invoke(), AFLambdaS373S0000000_17.get$arr$(71));
                }
                this.LIZLLL = c733600SjLUn;
                return;
            }
        }
        C733600SjL c733600SjLUn2 = null;
        model.setUuid(editor.LJIJJ(model.getPath(), model.getDependResIDList(), model.getDependResPathList(), C733960Sjv.LJIIIIZZ(model.getOffsetX()), C733960Sjv.LJIIIZ(model.getOffsetY()), model.getTextMap(), model.getLayer(), model.getTemplateTextModes(), model.getTemplateTextColors(), model.getTemplateAlignModes(), model.getTemplateFontTypes(), model.getPresetUUIDs(), this.LJI.LIZ().invoke(), model.getStyle(), null, null, null, "", null, null));
        InterfaceC734140SkD textStickerApi2 = this.LJI.getTextStickerApi();
        if (textStickerApi2 != null) {
            c733600SjLUn2 = textStickerApi2.Un(model, this.LJI.LIZ().invoke(), AFLambdaS373S0000000_17.get$arr$(71));
        }
        this.LIZLLL = c733600SjLUn2;
    }

    @Override // X.AbstractC737950SqM
    public final void LIZLLL(C734030Sk2 param) {
        String str;
        Pair<Integer, Integer> pairInvoke;
        float fLJIILL;
        float fFloatValue;
        float fFloatValue2;
        int iLIZIZ;
        TextTemplateParam textTemplateParamLIZIZ;
        String id;
        boolean z;
        List<TextContent> textList;
        Intrinsics.checkNotNullParameter(param, "param");
        Effect effect = param.LIZ;
        EffectCategoryModel effectCategoryModel = param.LIZIZ;
        List<String> list = param.LIZLLL;
        List<String> list2 = param.LJ;
        Map<Integer, String> map = param.LJFF;
        InterfaceC732900SiD editor = this.LJI.getEditor();
        boolean zLJIILLIIL = LJIILLIIL();
        if (zLJIILLIIL || this.LJI.LIZJ().invoke().booleanValue()) {
            pairInvoke = this.LJI.LJFF().invoke();
        } else {
            C733600SjL c733600SjL = this.LIZLLL;
            if (c733600SjL != null) {
                str = c733600SjL.j;
            } else {
                str = null;
            }
            VESize vESizeLJJIIJ = editor.LJJIIJ(str);
            pairInvoke = TuplesKt.to(Integer.valueOf(vESizeLJJIIJ.width), Integer.valueOf(vESizeLJJIIJ.height));
        }
        if (this.LJI.LJLJJLL().invoke().booleanValue()) {
            fLJIILL = LJIILL();
            Pair pairLIZIZ = AbstractC737950SqM.LIZIZ(LJIILJJIL(), LJIILL(), pairInvoke, zLJIILLIIL);
            fFloatValue = ((Number) pairLIZIZ.getFirst()).floatValue();
            fFloatValue2 = ((Number) pairLIZIZ.getSecond()).floatValue();
        } else if (this.LJI.LIZJ().invoke().booleanValue()) {
            Pair<Integer, Integer> pairLIZIZ2 = C0LLV.LIZIZ();
            fLJIILL = LJIILL() + (((pairLIZIZ2.getSecond().floatValue() * 1.0f) - pairInvoke.getSecond().floatValue()) / 4);
            Pair pairLIZIZ3 = AbstractC737950SqM.LIZIZ(LJIILJJIL(), fLJIILL, pairInvoke, zLJIILLIIL);
            fFloatValue = ((Number) pairLIZIZ3.getFirst()).floatValue();
            ((Number) pairLIZIZ3.getSecond()).floatValue();
            fFloatValue2 = C733960Sjv.LJII(fLJIILL, pairLIZIZ2.getSecond().intValue(), pairInvoke.getSecond().intValue());
        } else {
            fLJIILL = LJIILL();
            Pair pairLIZIZ4 = AbstractC737950SqM.LIZIZ(LJIILJJIL(), LJIILL(), pairInvoke, zLJIILLIIL);
            fFloatValue = ((Number) pairLIZIZ4.getFirst()).floatValue();
            fFloatValue2 = ((Number) pairLIZIZ4.getSecond()).floatValue();
        }
        if (StringExtKt.isNotNullOrEmpty(param.LJI)) {
            iLIZIZ = param.LJII;
        } else {
            iLIZIZ = C718750S1e.LIZIZ();
        }
        C733600SjL c733600SjLUn = null;
        TextTemplateStickerModel textTemplateStickerModel = new TextTemplateStickerModel(-1, UUID.randomUUID().toString(), 0.0f, 0.0f, 0.0f, 0.0f, "", "", "", new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
        String unzipPath = effect.getUnzipPath();
        float fLJIIIIZZ = C733960Sjv.LJIIIIZZ(fFloatValue);
        float fLJIIIZ = C733960Sjv.LJIIIZ(fFloatValue2);
        Map<Integer, String> mapEmptyMap = param.LJFF;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String strLJIJJ = editor.LJIJJ(unzipPath, list, list2, fLJIIIIZZ, fLJIIIZ, mapEmptyMap, iLIZIZ, null, null, null, null, param.LJI, this.LJI.LIZ().invoke(), null, null, null, null, "", null, null);
        textTemplateStickerModel.setUuid(strLJIJJ);
        String strLJLJI = editor.LJLJI(textTemplateStickerModel.getUuid(), this.LJI.LIZ().invoke());
        if (strLJLJI != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLJLJI)) != null) {
            textTemplateParamLIZIZ.setPosition(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)));
            textTemplateParamLIZIZ.setDuration(editor.LJJLIIIJ(this.LJI.LIZ().invoke()) / 1000.0f);
            textTemplateParamLIZIZ.setLayer(iLIZIZ);
        } else {
            textTemplateParamLIZIZ = null;
        }
        textTemplateStickerModel.setPath(effect.getUnzipPath());
        textTemplateStickerModel.setEffectID(effect.getEffectId());
        textTemplateStickerModel.setDependResIDList(list);
        textTemplateStickerModel.setDependResPathList(list2);
        if (effectCategoryModel == null || (id = effectCategoryModel.getId()) == null) {
            id = "";
        }
        textTemplateStickerModel.setTabId(id);
        textTemplateStickerModel.setDynamicSticker(editor.LJJIFFI(strLJIJJ, this.LJI.LIZ().invoke()));
        textTemplateStickerModel.updateFromJson(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue(), textTemplateParamLIZIZ, LJIILLIIL());
        C733920Sjr c733920SjrInvoke = this.LJI.LJII().invoke();
        C733910Sjq c733910SjqInvoke = this.LJI.LJ().invoke();
        if (this.LJI.LJLJJLL().invoke().booleanValue() && c733920SjrInvoke != null && c733910SjqInvoke != null) {
            float f = 2;
            float f2 = (c733920SjrInvoke.LIZLLL - c733910SjqInvoke.LIZLLL) / f;
            textTemplateStickerModel.setCenterY(fLJIILL + f2);
            textTemplateStickerModel.setCenterX(textTemplateStickerModel.getCenterX() + ((c733920SjrInvoke.LIZJ - c733910SjqInvoke.LIZJ) / f));
        } else {
            textTemplateStickerModel.setCenterY(fLJIILL);
        }
        String str2 = param.LJI;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        textTemplateStickerModel.setInPixelTemplate(!z);
        textTemplateStickerModel.setPresetUUIDs(param.LJI);
        if (textTemplateParamLIZIZ != null && (textList = textTemplateParamLIZIZ.getTextList()) != null) {
            for (TextContent textContent : textList) {
                if (map == null || !map.containsKey(Integer.valueOf(textContent.getIndex()))) {
                    textTemplateStickerModel.getDefaultText().put(Integer.valueOf(textContent.getIndex()), textContent.getValue());
                }
            }
        }
        InterfaceC734140SkD textStickerApi = this.LJI.getTextStickerApi();
        if (textStickerApi != null) {
            c733600SjLUn = textStickerApi.Un(textTemplateStickerModel, this.LJI.LIZ().invoke(), AFLambdaS373S0000000_17.get$arr$(71));
        }
        this.LIZLLL = c733600SjLUn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C734020Sk1(FragmentActivity context, VideoTextStickerEditScene$textTemplateController$2$1 funcGetter) {
        super(funcGetter.LIZJ, context, funcGetter.LJIIIIZZ());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(funcGetter, "funcGetter");
        this.LJI = funcGetter;
        C736350Snm.LIZ.getClass();
        C736350Snm.LJ(null);
        C736350Snm.LIZJ(null);
    }

    @Override // X.AbstractC737950SqM
    public final int LJIIJJI(int i, String text) {
        Object next;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC732900SiD editor = this.LJI.getEditor();
        C733600SjL c733600SjL = this.LIZLLL;
        if (c733600SjL != null) {
            TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
            String uuid = textTemplateStickerModel.getUuid();
            Iterator<T> it = textTemplateStickerModel.getTextList().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((TextContent) next).getIndex() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TextContent textContent = (TextContent) next;
            if (textContent == null) {
                textTemplateStickerModel.getTextList().add(new TextContent(i, text, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
            } else {
                textContent.setValue(text);
            }
            editor.LJJIJIIJIL(i, uuid, text, this.LJI.LIZ().invoke());
            return 0;
        }
        return -1;
    }

    @Override // X.AbstractC737950SqM
    public final void LJI(C737930SqK originInfo, boolean z) {
        String str;
        Pair<Integer, Integer> pairInvoke;
        Pair pairLIZIZ;
        TextTemplateParam textTemplateParamLIZIZ;
        int i;
        TextTemplateParam textTemplateParamLIZIZ2;
        Intrinsics.checkNotNullParameter(originInfo, "originInfo");
        InterfaceC732900SiD editor = this.LJI.getEditor();
        boolean zLJIILLIIL = LJIILLIIL();
        if (zLJIILLIIL || this.LJI.LIZJ().invoke().booleanValue()) {
            pairInvoke = this.LJI.LJFF().invoke();
        } else {
            C733600SjL c733600SjL = this.LIZLLL;
            if (c733600SjL != null) {
                str = c733600SjL.j;
            } else {
                str = null;
            }
            VESize vESizeLJJIIJ = editor.LJJIIJ(str);
            pairInvoke = TuplesKt.to(Integer.valueOf(vESizeLJJIIJ.width), Integer.valueOf(vESizeLJJIIJ.height));
        }
        Pair<Integer, Integer> pairLIZIZ2 = C0LLV.LIZIZ();
        if (z) {
            pairLIZIZ = AbstractC737950SqM.LIZIZ(originInfo.LIZ, originInfo.LIZIZ, pairInvoke, zLJIILLIIL);
        } else {
            C733920Sjr c733920SjrInvoke = this.LJI.LJII().invoke();
            C733910Sjq c733910SjqInvoke = this.LJI.LJ().invoke();
            if (this.LJI.LJLJJLL().invoke().booleanValue() && c733920SjrInvoke != null && c733910SjqInvoke != null) {
                float f = 2;
                pairLIZIZ = TuplesKt.to(Float.valueOf(C733960Sjv.LJ(originInfo.LIZ - ((c733920SjrInvoke.LIZJ - c733910SjqInvoke.LIZJ) / f), pairInvoke.getFirst().intValue(), zLJIILLIIL)), Float.valueOf(C733960Sjv.LJI(originInfo.LIZIZ - ((c733920SjrInvoke.LIZLLL - c733910SjqInvoke.LIZLLL) / f), pairInvoke.getSecond().intValue(), zLJIILLIIL)));
            } else if (this.LJI.LIZJ().invoke().booleanValue() || (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ())) {
                float f2 = originInfo.LIZ;
                int iIntValue = pairLIZIZ2.getFirst().intValue();
                pairLIZIZ = TuplesKt.to(Float.valueOf((((f2 - ((iIntValue - r2) / 2.0f)) * 2.0f) / pairInvoke.getFirst().intValue()) - 1), Float.valueOf(C733960Sjv.LJII(originInfo.LIZIZ, pairLIZIZ2.getSecond().intValue(), pairInvoke.getSecond().intValue())));
            } else {
                pairLIZIZ = TuplesKt.to(Float.valueOf(C733960Sjv.LJ(originInfo.LIZ, pairInvoke.getFirst().intValue(), zLJIILLIIL)), Float.valueOf(C733960Sjv.LJI(originInfo.LIZIZ, pairInvoke.getSecond().intValue(), zLJIILLIIL)));
            }
        }
        float fFloatValue = ((Number) pairLIZIZ.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pairLIZIZ.getSecond()).floatValue();
        C733600SjL c733600SjL2 = this.LIZLLL;
        if (c733600SjL2 != null) {
            TextTemplateStickerModel textTemplateStickerModel = c733600SjL2.L.LIZIZ;
            String uuid = textTemplateStickerModel.getUuid();
            editor.LLFZ(uuid, C733960Sjv.LJIIIIZZ(fFloatValue), C733960Sjv.LJIIIZ(fFloatValue2), originInfo.LJFF, originInfo.LJI, 1.0f, Long.valueOf(c733600SjL2.LJJJLZIJ()), Long.valueOf(c733600SjL2.LJJIIZI()), null, c733600SjL2.j, null);
            C733920Sjr c733920SjrInvoke2 = this.LJI.LJII().invoke();
            C733910Sjq c733910SjqInvoke2 = this.LJI.LJ().invoke();
            if (this.LJI.LJLJJLL().invoke().booleanValue() && c733920SjrInvoke2 != null && c733910SjqInvoke2 != null) {
                String strLJLJI = editor.LJLJI(uuid, c733600SjL2.j);
                if (strLJLJI != null && (textTemplateParamLIZIZ2 = C741020SvJ.LIZIZ(strLJLJI)) != null) {
                    i = 2;
                    textTemplateParamLIZIZ2.setPosition(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)));
                    textTemplateParamLIZIZ2.setRotation(originInfo.LJI);
                    textTemplateParamLIZIZ2.setScale(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(originInfo.LJFF), Float.valueOf(originInfo.LJFF)));
                } else {
                    i = 2;
                    textTemplateParamLIZIZ2 = null;
                }
                textTemplateStickerModel.updateFromJson(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue(), textTemplateParamLIZIZ2, zLJIILLIIL);
                float f3 = i;
                textTemplateStickerModel.setCenterY(textTemplateStickerModel.getCenterY() + ((c733920SjrInvoke2.LIZLLL - c733910SjqInvoke2.LIZLLL) / f3));
                textTemplateStickerModel.setCenterX(textTemplateStickerModel.getCenterX() + ((c733920SjrInvoke2.LIZJ - c733910SjqInvoke2.LIZJ) / f3));
                List<TextContent> textList = textTemplateStickerModel.getTextList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textList, 10));
                Iterator<T> it = textList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((TextContent) it.next()).getValue());
                }
                textTemplateStickerModel.setTextStrAry((String[]) arrayList.toArray(new String[0]));
                LJIIJ(false);
                if (this.LJI.LIZJ().invoke().booleanValue()) {
                    c733600SjL2.L.LIZIZ.setWidth(0.0f);
                    c733600SjL2.L.LIZIZ.setHeight(0.0f);
                }
                c733600SjL2.LLILII();
            } else if (this.LJI.LIZJ().invoke().booleanValue() || (this.LJI.LIZIZ().invoke().booleanValue() && ExtensionKt.LJIIJ())) {
                c733600SjL2.L.LIZIZ.setWidth(0.0f);
                c733600SjL2.L.LIZIZ.setHeight(0.0f);
                c733600SjL2.LLILII();
            } else {
                String strLJLJI2 = editor.LJLJI(uuid, c733600SjL2.j);
                if (strLJLJI2 != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLJLJI2)) != null) {
                    textTemplateParamLIZIZ.setPosition(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2)));
                    textTemplateParamLIZIZ.setRotation(originInfo.LJI);
                    textTemplateParamLIZIZ.setScale(CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(originInfo.LJFF), Float.valueOf(originInfo.LJFF)));
                } else {
                    textTemplateParamLIZIZ = null;
                }
                textTemplateStickerModel.updateFromJson(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue(), textTemplateParamLIZIZ, zLJIILLIIL);
                List<TextContent> textList2 = textTemplateStickerModel.getTextList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textList2, 10));
                Iterator<T> it2 = textList2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((TextContent) it2.next()).getValue());
                }
                textTemplateStickerModel.setTextStrAry((String[]) arrayList2.toArray(new String[0]));
                LJIIJ(false);
                c733600SjL2.LLILII();
            }
        }
        this.LIZLLL = null;
    }

    @Override // X.AbstractC737950SqM
    public final void LJIIL(int i, Integer num, Integer num2, Integer num3, C1371380lgL c1371380lgL) {
        String str;
        InterfaceC732900SiD editor = this.LJI.getEditor();
        C733600SjL c733600SjL = this.LIZLLL;
        if (c733600SjL != null) {
            TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
            String uuid = textTemplateStickerModel.getUuid();
            if (num != null) {
                textTemplateStickerModel.getTemplateTextModes().put(Integer.valueOf(i), Integer.valueOf(num.intValue()));
            }
            if (num2 != null) {
                textTemplateStickerModel.getTemplateTextColors().put(Integer.valueOf(i), Integer.valueOf(num2.intValue()));
            }
            if (num3 != null) {
                textTemplateStickerModel.getTemplateAlignModes().put(Integer.valueOf(i), Integer.valueOf(num3.intValue()));
            }
            if (c1371380lgL != null && (str = c1371380lgL.LJ) != null) {
                textTemplateStickerModel.getTemplateFontTypes().put(Integer.valueOf(i), str);
            }
            editor.LJJJ(uuid, i, textTemplateStickerModel.getTemplateTextModes().get(Integer.valueOf(i)), textTemplateStickerModel.getTemplateTextColors().get(Integer.valueOf(i)), textTemplateStickerModel.getTemplateAlignModes().get(Integer.valueOf(i)), textTemplateStickerModel.getTemplateFontTypes().get(Integer.valueOf(i)), this.LJI.LIZ().invoke());
        }
    }
}
