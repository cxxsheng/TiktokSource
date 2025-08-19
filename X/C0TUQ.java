package X;

import Y.ACallableS10S1100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.brush.BrushContextData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TUQ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TUQ extends C0TU4 {
    public final VideoPublishEditModel LJFF;
    public final String LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_brush_png";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return null;
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        NLETrack next;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        NLESegment nLESegmentLJJLIIIJILLIZJL2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(this.LJFF.getNleData());
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        String strRelease = null;
        if (nLEModelLJIIIZ != null) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ2, 0);
                    if (nLETrackSlot2 != null) {
                        nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlot2.LJJLIIIJILLIZJL();
                    } else {
                        nLESegmentLJJLIIIJILLIZJL2 = null;
                    }
                    if (NLESegmentBrushSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL2) != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrack nLETrack = next;
            if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0)) != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            } else {
                nLESegmentLJJLIIIJILLIZJL = null;
            }
            NLESegmentBrushSticker nLESegmentBrushStickerLJIIIZ = NLESegmentBrushSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL);
            if (nLESegmentBrushStickerLJIIIZ != null) {
                BrushContextData brushContextData = (BrushContextData) GsonProtectorUtils.fromJson(new Gson(), nLESegmentBrushStickerLJIIIZ.LJIIJJI(), BrushContextData.class);
                if (brushContextData != null) {
                    strRelease = brushContextData.getBrushContext_cache_path();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("brush_snapshot.png");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        boolean zLJIILJJIL = FileUtils.LJIILJJIL(strRelease);
        if (strRelease != null && zLJIILJJIL) {
            Task.callInBackground(new ACallableS10S1100000_18(this, strRelease, 1)).continueWith(new AContinuationS304S0200000_18(listener, this, 10));
            return;
        }
        listener.LIZ(false);
        LJII();
        LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TUQ(Application application, VideoPublishEditModel videoPublishEditModel) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        this.LJFF = videoPublishEditModel;
        String newCoverEditDir = this.LIZIZ.LIZIZ;
        this.LJI = newCoverEditDir;
        Intrinsics.checkNotNullExpressionValue(newCoverEditDir, "newCoverEditDir");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(newCoverEditDir, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(newCoverEditDir);
            sb.append(separator);
            this.LJI = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJI);
        sb2.append("new_brush_edit");
        String strRelease = StringBuilderCache.release(sb2);
        this.LJI = strRelease;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(separator);
        String strRelease2 = StringBuilderCache.release(sb3);
        this.LJI = strRelease2;
        new File(strRelease2).mkdirs();
    }
}
