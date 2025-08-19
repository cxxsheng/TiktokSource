package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceGIF;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideoAnimation;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Rt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714170Rt6 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(NLEEditor nleEditor, HashMap map, Function1 log) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLETrack nLETrack;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        ArrayList<NLEVideoAnimation> arrayListLJJLIL;
        NLEVideoAnimation nLEVideoAnimation;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL;
        String strLIZ;
        NLESegmentVideoAnimation nLESegmentVideoAnimationLJJJIL2;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(log, "log");
        log.invoke("updatePath: -------------");
        ArrayList<NLEResourceNode> arrayListLJJJJJL = nleEditor.LJIIIZ().LJJJJJL();
        Intrinsics.checkNotNull(arrayListLJJJJJL);
        Iterator<NLEResourceNode> it = arrayListLJJJJJL.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            NLEResourceNode next = it.next();
            long jNLEResourceGIF_dynamicCast = NLEEditorJniJNI.NLEResourceGIF_dynamicCast(NLENode.getCPtr(next), next);
            if (jNLEResourceGIF_dynamicCast == 0) {
                NLEResourceAV nLEResourceAVLJIJJ = NLEResourceAV.LJIJJ(next);
                if (nLEResourceAVLJIJJ != null) {
                    if (nLEResourceAVLJIJJ.LJJIFFI() && (str3 = (String) map.get(nLEResourceAVLJIJJ.LJIL())) != null) {
                        nLEResourceAVLJIJJ.LJJIII(str3);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("replace hit code 1: src");
                        sb.append(nLEResourceAVLJIJJ.LJIL());
                        sb.append(" dst");
                        sb.append(str3);
                        sb.append(' ');
                        log.invoke(StringBuilderCache.release(sb));
                    }
                    if (nLEResourceAVLJIJJ.LJJII() && (str2 = (String) map.get(nLEResourceAVLJIJJ.LJJI())) != null) {
                        nLEResourceAVLJIJJ.LJJIIJZLJL(str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("replace hit code 2: src");
                        sb2.append(nLEResourceAVLJIJJ.LJJI());
                        sb2.append(" dst");
                        sb2.append(str2);
                        sb2.append(' ');
                        log.invoke(StringBuilderCache.release(sb2));
                    }
                }
                if (next.LJIIJ() && (str = (String) map.get(next.LJ())) != null) {
                    next.LJIILJJIL(str);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("replace hit code 3: src");
                    sb3.append(next.LJ());
                    sb3.append(" dst");
                    sb3.append(str);
                    sb3.append(' ');
                    log.invoke(StringBuilderCache.release(sb3));
                }
            } else {
                NLEResourceGIF nLEResourceGIF = new NLEResourceGIF(jNLEResourceGIF_dynamicCast, true);
                if (nLEResourceGIF.LJIL() && nLEResourceGIF.LJIJJLI().size() > 0) {
                    ArrayList<String> arrayListLJIJJLI = nLEResourceGIF.LJIJJLI();
                    Intrinsics.checkNotNull(arrayListLJIJJLI);
                    Iterator it2 = arrayListLJIJJLI.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (map.get(next2) != null) {
                            arrayListLJIJJLI.set(i, map.get(next2));
                        }
                        i = i2;
                    }
                    nLEResourceGIF.LJJ(arrayListLJIJJLI);
                }
            }
        }
        NLEModel nLEModelLJIIIZ = nleEditor.LJIIIZ();
        if (nLEModelLJIIIZ != null && (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) != null && (!arrayListLJJLIIIJL.isEmpty()) && (nLETrack = (NLETrack) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJL)) != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null && (!arrayListLJJLIIIJLLLLLLLZ.isEmpty()) && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLJJLIL = nLETrackSlot.LJJLIL()) != null && (!arrayListLJJLIL.isEmpty()) && (nLEVideoAnimation = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL)) != null && (nLESegmentVideoAnimationLJJJIL = nLEVideoAnimation.LJJJIL()) != null && (strLIZ = nLESegmentVideoAnimationLJJJIL.LIZ()) != null && strLIZ.length() != 0) {
            String strLIZ2 = C1267390iyc.LIZ(strLIZ);
            for (Map.Entry entry : map.entrySet()) {
                if (strLIZ2 != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZ2, (CharSequence) entry.getKey(), false, 2, (Object) null)) {
                    strLIZ2 = StringsKt__StringsJVMKt.replace$default(strLIZ2, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
                }
            }
            NLEVideoAnimation nLEVideoAnimation2 = (NLEVideoAnimation) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIL);
            if (nLEVideoAnimation2 != null && (nLESegmentVideoAnimationLJJJIL2 = nLEVideoAnimation2.LJJJIL()) != null) {
                nLESegmentVideoAnimationLJJJIL2.LJ(strLIZ2);
            }
        }
        nleEditor.LIZJ();
        nleEditor.LJFF();
    }
}
