package X;

import X.C724810SOm;
import X.C733590SjK;
import X.C733890Sjo;
import X.C737430SpW;
import X.InterfaceC732900SiD;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.EnableDowngradeAlgoWhenDragStickerInterval;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733890Sjo implements InterfaceC733660SjR {
    public final InterfaceC733900Sjp LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Function2<Integer, TextTemplateStickerModel, Boolean> LIZLLL;
    public final Function3<Integer, TextTemplateStickerModel, String, Unit> LJ;
    public final Function1<C733600SjL, Unit> LJFF;
    public final Function5<Integer, TextTemplateStickerModel, Boolean, String, Boolean, Unit> LJI;
    public final Function6<Integer, TextTemplateStickerModel, Boolean, String, Integer, Boolean, Unit> LJII;
    public final Function4<Integer, TextTemplateStickerModel, Integer, String, Unit> LJIIIIZZ;

    @Override // X.InterfaceC733660SjR
    public final Function1<C733600SjL, Unit> LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC733660SjR
    public final Function3<Integer, TextTemplateStickerModel, String, Unit> LJII() {
        return this.LJ;
    }

    @Override // X.InterfaceC733660SjR
    public final Function4<Integer, TextTemplateStickerModel, Integer, String, Unit> LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC733660SjR
    public final Function5<Integer, TextTemplateStickerModel, Boolean, String, Boolean, Unit> LJIIJJI() {
        return this.LJI;
    }

    @Override // X.InterfaceC733660SjR
    public final Function2<Integer, TextTemplateStickerModel, Boolean> LJIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC733660SjR
    public final Function6<Integer, TextTemplateStickerModel, Boolean, String, Integer, Boolean, Unit> LJIILL() {
        return this.LJII;
    }

    @Override // X.InterfaceC733660SjR
    public final int LJ() {
        return this.LIZ.LJFF().LJLLL(null);
    }

    @Override // X.InterfaceC733660SjR
    public final void LJIILJJIL() {
        InterfaceC732900SiD interfaceC732900SiDLJFF = this.LIZ.LJFF();
        String strLIZIZ = GsonUtil.LIZIZ(new C0SMR(ActionType.REMOVE_TEXT_TEMPLATE.getNameId()));
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(...)");
        interfaceC732900SiDLJFF.LJIIIZ(null, null, strLIZIZ);
    }

    public final Pair<Integer, Integer> LJIILLIIL() {
        int i;
        C733920Sjr c733920SjrLIZ = this.LIZ.LIZ();
        int i2 = -1;
        if (c733920SjrLIZ != null) {
            i = c733920SjrLIZ.LIZJ;
        } else {
            i = -1;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (c733920SjrLIZ != null) {
            i2 = c733920SjrLIZ.LIZLLL;
        }
        return new Pair<>(numValueOf, Integer.valueOf(i2));
    }

    @Override // X.InterfaceC733660SjR
    public final NLETrackSlot LJIILIIL(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZ.LJFF().LJJJJJL(uuid, null);
    }

    @Override // X.InterfaceC733660SjR
    public final String LIZJ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (((Boolean) SCreationConfig.LJJIJLIJ.getValue()).booleanValue() && this.LIZ.isDestroyed()) {
            return null;
        }
        return this.LIZ.LJFF().LJLJI(uuid, null);
    }

    public C733890Sjo(C733930Sjs funcGetter) {
        Intrinsics.checkNotNullParameter(funcGetter, "funcGetter");
        this.LIZ = funcGetter;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1027));
        this.LIZLLL = new ALambdaS954S0100000_17(this, 131);
        this.LJ = new ALambdaS1004S0100000_17(this, 15);
        this.LJFF = new ALambdaS901S0100000_17(this, 854);
        this.LJI = new Function5<Integer, TextTemplateStickerModel, Boolean, String, Boolean, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.texttemplate.VideoTextTemplateStickerEditor$updateTextTemplateSticker$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, TextTemplateStickerModel textTemplateStickerModel, Boolean bool, String str, Boolean bool2) {
                num.intValue();
                TextTemplateStickerModel model = textTemplateStickerModel;
                boolean zBooleanValue = bool.booleanValue();
                String str2 = str;
                boolean zBooleanValue2 = bool2.booleanValue();
                Intrinsics.checkNotNullParameter(model, "model");
                if (C733590SjK.LIZ(model)) {
                    this.this$0.LJIIZILJ(model, zBooleanValue, str2, 0);
                } else {
                    this.this$0.LJIJ(model, zBooleanValue, str2, 0, zBooleanValue2, ActionType.EDIT_TEXT_STICKER);
                }
                return Unit.INSTANCE;
            }
        };
        this.LJII = new Function6<Integer, TextTemplateStickerModel, Boolean, String, Integer, Boolean, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.texttemplate.VideoTextTemplateStickerEditor$updateTextTemplateStickerByCanvasHeight$1
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, TextTemplateStickerModel textTemplateStickerModel, Boolean bool, String str, Integer num2, Boolean bool2) {
                num.intValue();
                TextTemplateStickerModel model = textTemplateStickerModel;
                boolean zBooleanValue = bool.booleanValue();
                String str2 = str;
                int iIntValue = num2.intValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                Intrinsics.checkNotNullParameter(model, "model");
                if (C733590SjK.LIZ(model)) {
                    this.this$0.LJIIZILJ(model, zBooleanValue, str2, iIntValue);
                } else {
                    this.this$0.LJIJ(model, zBooleanValue, str2, iIntValue, zBooleanValue2, ActionType.EDIT_TEXT_STICKER);
                }
                return Unit.INSTANCE;
            }
        };
        this.LJIIIIZZ = new Function4<Integer, TextTemplateStickerModel, Integer, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.texttemplate.VideoTextTemplateStickerEditor$updateStickerLayer$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, TextTemplateStickerModel textTemplateStickerModel, Integer num2, String str) {
                int iIntValue = num.intValue();
                TextTemplateStickerModel model = textTemplateStickerModel;
                int iIntValue2 = num2.intValue();
                String str2 = str;
                Intrinsics.checkNotNullParameter(model, "model");
                C733890Sjo c733890Sjo = this.this$0;
                if (str2 == null) {
                    str2 = "";
                }
                InterfaceC732900SiD interfaceC732900SiDLJFF = c733890Sjo.LIZ.LJFF();
                model.setLayer(iIntValue2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[TextTemplateStickerEditor:updateTemplateStickerLayer] index: ");
                sb.append(iIntValue);
                sb.append(", model: ");
                sb.append(model);
                sb.append(", layer: ");
                sb.append(iIntValue2);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                interfaceC732900SiDLJFF.LJJIIZ(iIntValue2, model.getUuid(), str2);
                if (!C724810SOm.LIZ() && !C733590SjK.LIZIZ(model)) {
                    interfaceC732900SiDLJFF.LJIIIZ(null, null, ActionType.EDIT_OR_PROCESS_TEXT_TEMPLATE.getNameId());
                }
                return Unit.INSTANCE;
            }
        };
        new C694510R5y();
    }

    @Override // X.InterfaceC733660SjR
    public final float LIZIZ(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZ.LJFF().LIZIZ(uuid, str);
    }

    @Override // X.InterfaceC733660SjR
    public final Map<String, String> LIZLLL(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZ.LJFF().LIZLLL(uuid, str);
    }

    @Override // X.InterfaceC733660SjR
    public final float[] LJFF(String uuid, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.LIZ.LJFF().LJFF(uuid, str);
    }

    @Override // X.InterfaceC733660SjR
    public final void LJIIJ(TextTemplateStickerModel textTemplateStickerModel, String str) {
        if (textTemplateStickerModel == null) {
            return;
        }
        this.LIZ.LJFF().LJIILJJIL(textTemplateStickerModel.getUuid(), textTemplateStickerModel.getAlpha(), str);
    }

    @Override // X.InterfaceC733660SjR
    public final void LJIIIZ(Object obj, String str, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ.LJFF().LJIIIZ(obj, str, action);
    }

    @Override // X.InterfaceC733660SjR
    public final void LJI(String uuid, String str, Function1<? super Map<String, float[]>, Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJFF().LJI(uuid, str, callback);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel r20, boolean r21, java.lang.String r22, int r23) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C733890Sjo.LJIIZILJ(com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel, boolean, java.lang.String, int):void");
    }

    public final boolean LJIJ(TextTemplateStickerModel textTemplateStickerModel, boolean z, String str, int i, boolean z2, ActionType actionType) {
        Pair pair;
        EditStickerAdaptApi editStickerAdaptApi;
        InterfaceC733950Sju interfaceC733950SjuM6;
        C736360Snn c736360SnnLJIIIZ;
        List<BaseSticker> list;
        List listFilterIsInstance;
        EditStickerAdaptApi editStickerAdaptApi2;
        InterfaceC733880Sjn interfaceC733880SjnX60;
        InterfaceC732900SiD interfaceC732900SiDLJFF = this.LIZ.LJFF();
        boolean zLIZ = TextTemplateStickerTransformOpt.LIZ();
        if (zLIZ) {
            pair = TuplesKt.to(Integer.valueOf(this.LIZ.getCanvasWidth()), Integer.valueOf(this.LIZ.getCanvasHeight()));
        } else if (this.LIZ.LIZJ()) {
            Integer numValueOf = Integer.valueOf(this.LIZ.getCanvasWidth());
            if (i <= 0) {
                i = this.LIZ.getCanvasHeight();
            }
            pair = TuplesKt.to(numValueOf, Integer.valueOf(i));
        } else {
            VESize vESizeLJJIIJ = interfaceC732900SiDLJFF.LJJIIJ(str);
            pair = TuplesKt.to(Integer.valueOf(vESizeLJJIIJ.width), Integer.valueOf(vESizeLJJIIJ.height));
        }
        C733920Sjr c733920SjrLIZ = this.LIZ.LIZ();
        C733910Sjq c733910SjqLIZLLL = this.LIZ.LIZLLL();
        if (c733920SjrLIZ != null && c733910SjqLIZLLL != null) {
            int i2 = c733920SjrLIZ.LIZJ;
            int i3 = c733920SjrLIZ.LIZLLL;
            int i4 = c733910SjqLIZLLL.LIZJ;
            int i5 = c733910SjqLIZLLL.LIZLLL;
            if (C0S4R.LIZ()) {
                textTemplateStickerModel.toTextTemplateParamInPixel(i4, i5, i4, i5);
            } else {
                textTemplateStickerModel.toTextTemplateParamInPixel(i2, i3, i4, i5);
            }
        } else if (this.LIZ.LIZJ() || (this.LIZ.LIZIZ() && ExtensionKt.LJIIJ())) {
            Pair<Integer, Integer> pairLJIILLIIL = LJIILLIIL();
            this.LIZ.LJI();
            textTemplateStickerModel.toTextTemplateParamInPixel(pairLJIILLIIL.getFirst().intValue(), pairLJIILLIIL.getSecond().intValue(), ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
            if (((Boolean) EnableDowngradeAlgoWhenDragStickerInterval.LIZ.getValue()).booleanValue()) {
                InterfaceC732900SiD interfaceC732900SiDLJFF2 = this.LIZ.LJFF();
                if (z) {
                    this.LIZIZ = false;
                    interfaceC732900SiDLJFF2.LJZ(str, textTemplateStickerModel.getInPixelTemplate());
                } else if (!this.LIZIZ) {
                    this.LIZIZ = true;
                    interfaceC732900SiDLJFF2.LJJIJ(((Number) EnableDowngradeAlgoWhenDragStickerInterval.LIZIZ.getValue()).intValue(), str, textTemplateStickerModel.getInPixelTemplate());
                }
            }
        } else {
            textTemplateStickerModel.toTextTemplateParam(LJIILLIIL().getFirst().intValue(), ((Number) pair.getSecond()).intValue(), zLIZ);
        }
        float fLJIIIIZZ = C733960Sjv.LJIIIIZZ(textTemplateStickerModel.getOffsetX());
        float fLJIIIZ = C733960Sjv.LJIIIZ(textTemplateStickerModel.getOffsetY());
        if (z) {
            long startTime = textTemplateStickerModel.getStartTime();
            long endTime = textTemplateStickerModel.getEndTime();
            boolean zLJJI = interfaceC732900SiDLJFF.LJJI(textTemplateStickerModel.getUuid(), fLJIIIIZZ, fLJIIIZ, textTemplateStickerModel.getScale(), textTemplateStickerModel.getRotation(), textTemplateStickerModel.getAlpha(), Integer.valueOf(textTemplateStickerModel.getLayer()), null, textTemplateStickerModel.getTextList());
            interfaceC732900SiDLJFF.LLFZ(textTemplateStickerModel.getUuid(), fLJIIIIZZ, fLJIIIZ, textTemplateStickerModel.getScale(), textTemplateStickerModel.getRotation(), textTemplateStickerModel.getAlpha(), Long.valueOf(startTime), Long.valueOf(endTime), Integer.valueOf(textTemplateStickerModel.getLayer()), null, textTemplateStickerModel.getTextList());
            Object obj = null;
            if (zLJJI && z2) {
                interfaceC732900SiDLJFF.LJIIIZ(null, null, actionType.getNameId());
            }
            if (str != null && (editStickerAdaptApi = (EditStickerAdaptApi) this.LIZJ.getValue()) != null && (interfaceC733950SjuM6 = editStickerAdaptApi.M6(str)) != null && (c736360SnnLJIIIZ = interfaceC733950SjuM6.LJIIIZ()) != null && (list = c736360SnnLJIIIZ.LIZLLL.LIZJ) != null && (listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(list, C733600SjL.class)) != null) {
                Iterator it = listFilterIsInstance.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((C733600SjL) next).L.LIZIZ.getUuid(), textTemplateStickerModel.getUuid())) {
                        obj = next;
                        break;
                    }
                }
                C733600SjL c733600SjL = (C733600SjL) obj;
                if (c733600SjL != null && zLJJI && (editStickerAdaptApi2 = (EditStickerAdaptApi) this.LIZJ.getValue()) != null && (interfaceC733880SjnX60 = editStickerAdaptApi2.x60()) != null) {
                    interfaceC733880SjnX60.LIZJ(c733600SjL, EditStickerAdaptApi.StickerEventType.POSITION_CHANGE);
                }
            }
            return zLJJI;
        }
        interfaceC732900SiDLJFF.LJJJLIIL(fLJIIIIZZ, fLJIIIZ, Float.valueOf(textTemplateStickerModel.getScale()), Float.valueOf(textTemplateStickerModel.getRotation()), textTemplateStickerModel.getUuid(), str);
        return false;
    }
}
