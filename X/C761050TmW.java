package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.property.FixTemplateScale;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761050TmW {
    public static final void LIZIZ(InterfaceC741680SwN interfaceC741680SwN) {
        InterfaceC732090Sgu interfaceC732090Sgu;
        PackEditorRuntime editor = interfaceC741680SwN.getEditor();
        if (editor == null || (interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.firstOrNull((List) editor.LJIIJ().LLJ())) == null) {
            return;
        }
        ClipCropDecoration clipCropDecorationLJJJ = interfaceC732090Sgu.LJJJ();
        NLEModel nLEModelLJIIIZ = editor.LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        Pair<Float, Float> leftTopPoint = clipCropDecorationLJJJ.getLeftTopPoint();
        if (leftTopPoint == null) {
            leftTopPoint = new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        Pair<Float, Float> rightBottomPoint = clipCropDecorationLJJJ.getRightBottomPoint();
        if (rightBottomPoint == null) {
            rightBottomPoint = new Pair<>(Float.valueOf(1.0f), Float.valueOf(1.0f));
        }
        interfaceC732090Sgu.LJJII(nLEModelLJIIIZ, leftTopPoint, rightBottomPoint);
        ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090Sgu.LJIL();
        Intrinsics.checkNotNullParameter(clipTransformDecorationLJIL, "<this>");
        if (clipTransformDecorationLJIL.getFunctionRotation() != 0.0f) {
            NLEModel nLEModelLJIIIZ2 = editor.LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
            interfaceC732090Sgu.LJJIIJ(nLEModelLJIIIZ2, clipTransformDecorationLJIL.getFunctionRotation());
        }
        if (C760680Tlv.LIZ(clipTransformDecorationLJIL)) {
            NLEModel nLEModelLJIIIZ3 = editor.LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ3, "getModel(...)");
            interfaceC732090Sgu.LJJIZ(nLEModelLJIIIZ3, clipTransformDecorationLJIL.isMirrorX(), clipTransformDecorationLJIL.isMirrorY());
        }
        if (clipTransformDecorationLJIL.getFitScale() != 1.0f) {
            interfaceC732090Sgu.LIZ(clipTransformDecorationLJIL.getFitScale(), clipTransformDecorationLJIL.getFitScale());
        }
        interfaceC732090Sgu.LIZJ(0.0f, 0.0f);
    }

    public static final PreviewRenderInfo LIZ(InterfaceC741680SwN pack, Pair<Integer, Integer> surfaceSize, boolean z, CreationData creationData, RenderChangeFrom changeFrom) {
        boolean zIs9to16;
        PreviewRenderInfo previewRenderInfoLIZ;
        float f;
        float fFloatValue;
        float f2;
        InterfaceC762500Tor interfaceC762500Tor;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        List<InterfaceC732090Sgu> listLLJ = pack.getEditor().LJIIJ().LLJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10));
        for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
            arrayList.add(TuplesKt.to(Float.valueOf(interfaceC732090Sgu.LJFF(true).getFirst().intValue()), Float.valueOf(interfaceC732090Sgu.LJFF(true).getSecond().intValue())));
        }
        Pair pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02BF
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Pair pair2 = (Pair) t2;
                Pair pair3 = (Pair) t3;
                return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((Number) pair2.getFirst()).floatValue() / ((Number) pair2.getSecond()).floatValue()), Float.valueOf(((Number) pair3.getFirst()).floatValue() / ((Number) pair3.getSecond()).floatValue()));
            }
        }));
        if (pair == null) {
            return null;
        }
        if (((Number) pair.getFirst()).floatValue() / ((Number) pair.getSecond()).floatValue() == 0.5625f) {
            zIs9to16 = true;
        } else {
            zIs9to16 = false;
        }
        Pair pair2 = TuplesKt.to(Integer.valueOf((int) ((Number) pair.getFirst()).floatValue()), Integer.valueOf((int) ((Number) pair.getSecond()).floatValue()));
        if (CoverExtKt.LJIJJ(creationData)) {
            if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
                interfaceC762500Tor = C762390Tog.LIZIZ;
            } else {
                interfaceC762500Tor = C762460Ton.LIZIZ;
            }
            C762070ToA c762070ToA = C761400Tn5.LIZ;
            previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("MVPackComposer2NLEModel.buildNLE", changeFrom, new C762170ToK(pair2, surfaceSize, 4), false, 24), interfaceC762500Tor);
        } else if (z) {
            C762070ToA c762070ToA2 = C761400Tn5.LIZ;
            previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("MVPackComposer2NLEModel.buildNLE", changeFrom, new C762170ToK(pair2, surfaceSize, 4), false, 24), C762470Too.LIZIZ);
        } else if (CreationReviewerExtKt.LLLZ(creationData)) {
            C762070ToA c762070ToA3 = C761400Tn5.LIZ;
            previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("MVPackComposer2NLEModel.buildNLE", changeFrom, new C762170ToK(pair2, surfaceSize, 4), false, 24), new C762450Tom());
        } else {
            C762070ToA c762070ToA4 = C761400Tn5.LIZ;
            previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("MVPackComposer2NLEModel.buildNLE", changeFrom, new C762170ToK(pair2, surfaceSize, 4), false, 24), new C762440Tol());
        }
        previewRenderInfoLIZ.updateRenderSize(previewRenderInfoLIZ);
        float canvasHeightOnSurface = previewRenderInfoLIZ.getCanvasHeightOnSurface() * 1.0f;
        float canvasWidthOnSurface = previewRenderInfoLIZ.getCanvasWidthOnSurface() * 1.0f;
        float fFloatValue2 = ((Number) pair.getFirst()).floatValue();
        float fFloatValue3 = ((Number) pair.getSecond()).floatValue();
        float f3 = canvasWidthOnSurface / canvasHeightOnSurface;
        float f4 = fFloatValue2 / fFloatValue3;
        if (f4 > f3) {
            f = canvasWidthOnSurface / fFloatValue2;
        } else {
            f = canvasHeightOnSurface / fFloatValue3;
        }
        C769070TzS c769070TzS = C769070TzS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("crop: veScale[");
        sb.append(f);
        sb.append(']');
        ToolsLogUtil.i(c769070TzS, StringBuilderCache.release(sb));
        float functionRotation = (((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ())).LJIL().getFunctionRotation() + 360.0f) % 360.0f;
        if (functionRotation == 270.0f || functionRotation == 90.0f) {
            zIs9to16 = RatioUtils.INSTANCE.is9to16(fFloatValue3 / fFloatValue2);
            fFloatValue2 = fFloatValue3;
            fFloatValue3 = fFloatValue2;
        }
        if (((Boolean) FixTemplateScale.LIZ.getValue()).booleanValue()) {
            return previewRenderInfoLIZ;
        }
        if (CoverExtKt.LJIJJ(creationData)) {
            if (f4 <= f3) {
                f2 = ((canvasWidthOnSurface * 1.0f) / fFloatValue2) / f;
                ToolsLogUtil.i(c769070TzS, "crop re-scale called: cropResourceWidth[" + fFloatValue2 + "], cropResourceHeight[" + fFloatValue3 + "], surfaceSize[" + surfaceSize.getFirst().intValue() + ", " + surfaceSize.getSecond().intValue() + "], is9to16[" + zIs9to16 + "], newScale[" + f2 + ']');
                InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ());
                NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                interfaceC732090Sgu2.LJJIIZI(nLEModelLJIIIZ, f2, f2);
                return previewRenderInfoLIZ;
            }
        } else if (zIs9to16) {
            canvasHeightOnSurface = surfaceSize.getSecond().floatValue();
        } else {
            fFloatValue = (surfaceSize.getFirst().floatValue() * 1.0f) / fFloatValue2;
            f2 = fFloatValue / f;
            ToolsLogUtil.i(c769070TzS, "crop re-scale called: cropResourceWidth[" + fFloatValue2 + "], cropResourceHeight[" + fFloatValue3 + "], surfaceSize[" + surfaceSize.getFirst().intValue() + ", " + surfaceSize.getSecond().intValue() + "], is9to16[" + zIs9to16 + "], newScale[" + f2 + ']');
            InterfaceC732090Sgu interfaceC732090Sgu22 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ());
            NLEModel nLEModelLJIIIZ2 = pack.getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
            interfaceC732090Sgu22.LJJIIZI(nLEModelLJIIIZ2, f2, f2);
            return previewRenderInfoLIZ;
        }
        fFloatValue = (canvasHeightOnSurface * 1.0f) / fFloatValue3;
        f2 = fFloatValue / f;
        ToolsLogUtil.i(c769070TzS, "crop re-scale called: cropResourceWidth[" + fFloatValue2 + "], cropResourceHeight[" + fFloatValue3 + "], surfaceSize[" + surfaceSize.getFirst().intValue() + ", " + surfaceSize.getSecond().intValue() + "], is9to16[" + zIs9to16 + "], newScale[" + f2 + ']');
        InterfaceC732090Sgu interfaceC732090Sgu222 = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ());
        NLEModel nLEModelLJIIIZ22 = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ22, "getModel(...)");
        interfaceC732090Sgu222.LJJIIZI(nLEModelLJIIIZ22, f2, f2);
        return previewRenderInfoLIZ;
    }
}
