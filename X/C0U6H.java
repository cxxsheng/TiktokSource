package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.NoteMultiSlotImageResize;
import com.ss.android.ugc.aweme.property.VideoTemplateCommitOptimize;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6H, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6H {
    public static final void LIZ(InfiniWindowsPreviewApi infiniWindowsPreviewApi, C771410U7s config) {
        PackEditorRuntime editor;
        Object next;
        boolean z;
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t == null || (interfaceC741680SwN = c771160U6t.LJFF) == null || (editor = interfaceC741680SwN.getEditor()) == null) {
            editor = config.LIZLLL.LIZIZ.getEditor();
        }
        editor.LJIIJ().LJJJLL("applyVideoTemplateSuccess");
        List<InterfaceC732090Sgu> listLLJ = editor.LJIIJ().LLJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10));
        for (InterfaceC732090Sgu interfaceC732090Sgu : listLLJ) {
            arrayList.add(TuplesKt.to(Float.valueOf(interfaceC732090Sgu.LJFF(true).getFirst().intValue()), Float.valueOf(interfaceC732090Sgu.LJFF(true).getSecond().intValue())));
        }
        Iterator it = arrayList.iterator();
        Boolean boolValueOf = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Pair pair = (Pair) next;
                float fFloatValue = ((Number) pair.getFirst()).floatValue() / ((Number) pair.getSecond()).floatValue();
                do {
                    Object next2 = it.next();
                    Pair pair2 = (Pair) next2;
                    float fFloatValue2 = ((Number) pair2.getFirst()).floatValue() / ((Number) pair2.getSecond()).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it.hasNext());
            }
        }
        Intrinsics.checkNotNull(next);
        Pair pair3 = (Pair) next;
        Pair pair4 = TuplesKt.to(Integer.valueOf((int) ((Number) pair3.getFirst()).floatValue()), Integer.valueOf((int) ((Number) pair3.getSecond()).floatValue()));
        Pair<Integer, Integer> pairLIZIZ = C732690Shs.LIZIZ(infiniWindowsPreviewApi);
        Pair<Integer, Integer> pairLIZ = C732690Shs.LIZ(config.LIZLLL.LIZ);
        int iIntValue = pairLIZ.getFirst().intValue();
        int iIntValue2 = pairLIZ.getSecond().intValue();
        C762070ToA c762070ToA = C761400Tn5.LIZ;
        C762410Toi c762410Toi = new C762410Toi("GenericTemplateCoreComponent.updateRenderInfo", C761230Tmo.LIZ(RenderBuz.GENERIC_TEMPLATE, RenderOp.APPLY), new C762170ToK(pair4, pairLIZIZ, 4), false, 24);
        Pair pair5 = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        boolean z2 = false;
        if (config.LJ != null) {
            z = false;
        } else {
            z = true;
        }
        PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(c762410Toi, new C762480Top(z, pair5));
        C771160U6t c771160U6t2 = config.LJ;
        if (c771160U6t2 != null) {
            boolValueOf = Boolean.valueOf(c771160U6t2.LIZLLL);
        }
        if (C759160TjT.LIZLLL(boolValueOf) && NoteMultiSlotImageResize.LIZ() > 0) {
            previewRenderInfoLIZ.setResizeWidth(NoteMultiSlotImageResize.LIZ());
            previewRenderInfoLIZ.setResizeHeight(NoteMultiSlotImageResize.LIZ());
        }
        previewRenderInfoLIZ.updateRenderSize(previewRenderInfoLIZ);
        if (VideoTemplateCommitOptimize.LIZ() || config.LJ != null) {
            z2 = true;
        }
        editor.LJIIJ().LJJIII().LIZIZ(previewRenderInfoLIZ, true, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCanvasForTemplate ");
        sb.append(C771150U6s.LIZIZ(config.LIZJ));
        sb.append(" renderInfo:");
        sb.append(previewRenderInfoLIZ);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
    }

    public static final void LIZIZ(InfiniWindowsPreviewApi infiniWindowsPreviewApi, CreationData creationData, C771070U6k config) {
        InterfaceC741680SwN interfaceC741680SwN;
        boolean z;
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(config, "config");
        C771160U6t c771160U6t = config.LIZLLL;
        if (c771160U6t == null || (interfaceC741680SwN = c771160U6t.LJFF) == null) {
            interfaceC741680SwN = config.LIZJ.LIZIZ;
        }
        PackEditorRuntime editor = interfaceC741680SwN.getEditor();
        editor.LJIIJ().LJJJLL("removeVideoTemplateSuccess");
        PreviewRenderInfo previewRenderInfoLIZ = C761050TmW.LIZ(interfaceC741680SwN, C732690Shs.LIZIZ(infiniWindowsPreviewApi), CreationReviewerExtKt.E(creationData), creationData, C761230Tmo.LIZ(RenderBuz.GENERIC_TEMPLATE, RenderOp.CANCEL));
        if (previewRenderInfoLIZ != null) {
            previewRenderInfoLIZ.setFrom("VideoTemplateRemoverRecover");
            InterfaceC762350Toc interfaceC762350TocLJJIII = editor.LJIIJ().LJJIII();
            if (VideoTemplateCommitOptimize.LIZ()) {
                z = true;
            } else {
                z = config.LIZJ.LIZJ instanceof C0U7D;
            }
            interfaceC762350TocLJJIII.LIZIZ(previewRenderInfoLIZ, true, z);
        } else {
            previewRenderInfoLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recoverCanvasForTemplate ");
        sb.append(C771150U6s.LIZIZ(config.LIZIZ));
        sb.append(" renderInfo:");
        sb.append(previewRenderInfoLIZ);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
    }
}
