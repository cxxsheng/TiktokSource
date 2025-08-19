package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Sk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734010Sk0 extends LogicComponent<InterfaceC734100Sk9> implements InterfaceC734100Sk9, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC734040Sk3 x0() {
        return (InterfaceC734040Sk3) this.b.getValue(this, e[0]);
    }

    public final InfiniWindowsPreviewApi z0() {
        return (InfiniWindowsPreviewApi) this.d.getValue(this, e[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C734010Sk0.class, "funcGetter", "getFuncGetter()Lcom/ss/android/ugc/gamora/editor/sticker/texttemplate/VideoTextTemplateStickerController$VideoTextTemplateFuncGetter;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C734010Sk0.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C734010Sk0.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void Cf1(C733600SjL sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC734140SkD textStickerApi = x0().getTextStickerApi();
        if (textStickerApi != null) {
            textStickerApi.o71(sticker, 0);
        }
    }

    public C734010Sk0(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC734040Sk3.class);
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    public final C733600SjL s0(TextTemplateStickerModel model) {
        ?? r0;
        boolean z;
        Object next;
        String value;
        TextTemplateParam textTemplateParamLIZIZ;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!x0().LIZLLL().invoke().booleanValue()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114e59, C2274291DtI.LJFF(this));
            return null;
        }
        InterfaceC732900SiD editor = x0().getEditor();
        if (model.getSegment() != null && x0().LIZJ().invoke().booleanValue()) {
            NLETrackSlot segment = model.getSegment();
            Intrinsics.checkNotNull(segment);
            editor.LJJJJL(segment, model.getPresetUUIDs(), x0().LIZ().invoke());
            InterfaceC734140SkD textStickerApi = x0().getTextStickerApi();
            if (textStickerApi == null) {
                return null;
            }
            return textStickerApi.Un(model, x0().LIZ().invoke(), AFLambdaS373S0000000_17.get$arr$(71));
        }
        if (model.isUseNewTextTemplate()) {
            model.setNeedExtraBoundingBoxPadding(Boolean.TRUE);
            InterfaceC732900SiD editor2 = ((EditStickerAdaptApi) this.c.getValue(this, e[1])).jy().getEditor();
            String path = model.getPath();
            if (path == null) {
                path = "";
            }
            List<String> dependResIDList = model.getDependResIDList();
            List<String> dependResPathList = model.getDependResPathList();
            float fLJIIIIZZ = C733960Sjv.LJIIIIZZ(model.getOffsetX());
            float fLJIIIZ = C733960Sjv.LJIIIZ(model.getOffsetY());
            Map<Integer, String> textMap = model.getTextMap();
            int layer = model.getLayer();
            Float fValueOf = Float.valueOf(model.getScale());
            Float fValueOf2 = Float.valueOf(model.getRotation());
            Long lValueOf2 = Long.valueOf(model.getStartTime());
            if (model.getEndTime() > 0) {
                lValueOf = Long.valueOf(model.getEndTime());
            } else {
                lValueOf = null;
            }
            model.setUuid(editor2.LJJIZ(path, dependResIDList, dependResPathList, fLJIIIIZZ, fLJIIIZ, textMap, layer, null, fValueOf, fValueOf2, lValueOf2, lValueOf, model.getHighlightList(), null, model.getSubtitlesId(), model.getSubtitlesTemplateId(), model.getTextColor(), null, null, null, null, null, null, ""));
            r0 = 1;
            z = 0;
        } else {
            r0 = 1;
            z = 0;
            model.setUuid(editor.LJIJJ(model.getPath(), model.getDependResIDList(), model.getDependResPathList(), C733960Sjv.LJIIIIZZ(model.getOffsetX()), C733960Sjv.LJIIIZ(model.getOffsetY()), model.getTextMap(), model.getLayer(), model.getTemplateTextModes(), model.getTemplateTextColors(), model.getTemplateAlignModes(), model.getTemplateFontTypes(), model.getPresetUUIDs(), x0().LIZ().invoke(), model.getStyle(), Float.valueOf(model.getScale()), Float.valueOf(model.getRotation()), model.getEffectID(), "", null, null));
        }
        if (!model.isUseNewTextTemplate()) {
            String strLJLJI = editor.LJLJI(model.getUuid(), x0().LIZ().invoke());
            if (strLJLJI != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLJLJI)) != null) {
                textTemplateParamLIZIZ.setDuration(editor.LJJLIIIJ(x0().LIZ().invoke()) / 1000.0f);
            } else {
                textTemplateParamLIZIZ = null;
            }
            Pair pairLIZJ = C2276561Dwx.LIZJ(z);
            int canvasHeightOnSurface = z0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
            if (textTemplateParamLIZIZ != null) {
                model.setCenterX(C733960Sjv.LIZJ(textTemplateParamLIZIZ.getPosition().get(z).floatValue(), ((Number) pairLIZJ.getFirst()).intValue(), r0));
                model.setCenterY(C733960Sjv.LIZLLL(textTemplateParamLIZIZ.getPosition().get(r0).floatValue(), canvasHeightOnSurface, r0));
                model.setWidth((((textTemplateParamLIZIZ.getBoundingBox().get(2).floatValue() - textTemplateParamLIZIZ.getBoundingBox().get(z).floatValue()) * ((Number) pairLIZJ.getFirst()).floatValue()) * 0.5f) / textTemplateParamLIZIZ.getScale().get(z).floatValue());
                model.setHeight((((textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue() - textTemplateParamLIZIZ.getBoundingBox().get(r0).floatValue()) * canvasHeightOnSurface) * 0.5f) / textTemplateParamLIZIZ.getScale().get(r0).floatValue());
                model.setOffsetX(textTemplateParamLIZIZ.getPosition().get(z).floatValue());
                model.setOffsetY(textTemplateParamLIZIZ.getPosition().get(r0).floatValue());
            }
        } else {
            List<TextContent> textList = model.getTextList();
            model.getTextList().clear();
            TextTemplateParams textTemplateParamsLJJI = z0().r5().getEditor().LJIILJJIL().LJJI(model.getUuid());
            if (textTemplateParamsLJJI != null) {
                Iterator it = CollectionsKt___CollectionsKt.sorted(textTemplateParamsLJJI.b.keySet()).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Iterator<T> it2 = textList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((TextContent) next).getIndex() == iIntValue) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    TextContent textContent = (TextContent) next;
                    if (textContent != null) {
                        value = textContent.getValue();
                    } else {
                        value = null;
                    }
                    if (value == null && (value = textTemplateParamsLJJI.b.get(Integer.valueOf(iIntValue))) == null) {
                        value = "";
                    }
                    Float[] fArr = new Float[4];
                    fArr[z] = Float.valueOf(0.0f);
                    fArr[1] = Float.valueOf(0.0f);
                    fArr[2] = Float.valueOf(0.0f);
                    fArr[3] = Float.valueOf(0.0f);
                    TextContent textContent2 = new TextContent(iIntValue, value, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(fArr), null, 0.0f, 0.0f, z, z, z, null, null, null);
                    textContent2.setWidgetName(textTemplateParamsLJJI.d.get(Integer.valueOf(iIntValue)));
                    model.getTextList().add(textContent2);
                }
            }
        }
        InterfaceC734140SkD textStickerApi2 = x0().getTextStickerApi();
        if (textStickerApi2 == null) {
            return null;
        }
        return textStickerApi2.Un(model, x0().LIZ().invoke(), AFLambdaS373S0000000_17.get$arr$(71));
    }

    public final void u0(C733600SjL sticker, String content, Integer num, Integer num2) {
        Object next;
        int iIntValue;
        int length;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC732900SiD editor = x0().getEditor();
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        String uuid = textTemplateStickerModel.getUuid();
        Iterator<T> it = textTemplateStickerModel.getTextList().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((TextContent) next).getIndex() != 0);
        TextContent textContent = (TextContent) next;
        if (textContent == null) {
            textTemplateStickerModel.getTextList().add(new TextContent(0, content, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
        } else {
            textContent.setValue(content);
        }
        if (textTemplateStickerModel.isUseNewTextTemplate()) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (num2 != null) {
                length = num2.intValue();
            } else {
                length = content.length();
            }
            editor.LJLLJ(0, iIntValue, length, uuid, content, x0().LIZ().invoke());
        } else {
            editor.LJJIJIIJIL(0, uuid, content, x0().LIZ().invoke());
        }
        EditStickerAdaptApi editStickerAdaptApi = (EditStickerAdaptApi) this.c.getValue(this, e[1]);
        if (editStickerAdaptApi != null) {
            editStickerAdaptApi.onStickerEvent(sticker, x0().LIZ().invoke(), EditStickerAdaptApi.StickerEventType.TEXT_CHANGE);
        }
        C0SMR c0smr = new C0SMR(ActionType.EDIT_OR_PROCESS_TEXT_TEMPLATE.getNameId());
        IUndoEditor iUndoEditorLJIIZILJ = z0().r5().getEditor().LJIIZILJ();
        String strLIZIZ = GsonUtil.LIZIZ(c0smr);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(...)");
        iUndoEditorLJIIZILJ.LJLZ(null, null, strLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    public final void t0(C733600SjL sticker, Integer num, Integer num2, Integer num3, String str) {
        String uuid;
        T next;
        InfiniPackData data;
        Integer num4 = num2;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC732900SiD editor = x0().getEditor();
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        String uuid2 = textTemplateStickerModel.getUuid();
        if (num4 == null) {
            num4 = textTemplateStickerModel.getTemplateTextColors().get(0);
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = z0().r5();
        if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (str != null) {
            Iterator<T> it = textTemplateStickerModel.getDependResPathList().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) str, false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            objectRef.element = next;
        }
        if (num != null) {
            editor.LJIIZILJ(uuid2, 0, Integer.valueOf(NewInfiniSubtitleScene.y2[num.intValue() + 1].getFlag()), num4, num3, str, (String) objectRef.element, uuid, 0);
        } else {
            editor.LJIIZILJ(uuid2, 0, num, num4, num3, str, (String) objectRef.element, uuid, 0);
        }
        C0SMR c0smr = new C0SMR(ActionType.EDIT_OR_PROCESS_TEXT_TEMPLATE.getNameId());
        IUndoEditor iUndoEditorLJIIZILJ = z0().r5().getEditor().LJIIZILJ();
        String strLIZIZ = GsonUtil.LIZIZ(c0smr);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(...)");
        iUndoEditorLJIIZILJ.LJLZ(null, null, strLIZIZ);
    }

    public final void sm0(C733600SjL sticker, int i, Integer num, Integer num2, Integer num3, String str) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        x0().getEditor().LJJJ(sticker.L.LIZIZ.getUuid(), 0, num, num2, num3, str, x0().LIZ().invoke());
        C0SMR c0smr = new C0SMR(ActionType.EDIT_OR_PROCESS_TEXT_TEMPLATE.getNameId());
        IUndoEditor iUndoEditorLJIIZILJ = z0().r5().getEditor().LJIIZILJ();
        String strLIZIZ = GsonUtil.LIZIZ(c0smr);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(...)");
        iUndoEditorLJIIZILJ.LJLZ(null, null, strLIZIZ);
    }
}
