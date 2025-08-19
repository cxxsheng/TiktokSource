package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712110Rpm extends AbstractC712450RqK {
    public final MusicBgmParams LIZIZ;

    public C712110Rpm(MusicBgmParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
        if (params.LIZIZ != null) {
            if (params.LJIILJJIL == null) {
                LJI(" 0.init MusicBgmParams expected has musicId");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("MusicBgmOperation.filePath can not be null");
    }

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        NLETrackSlot nLETrackSlot;
        String uuid;
        String uuid2;
        NLETrackSlot next;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrack nLETrackLJJJJI = nleEditor.LJIIIZ().LJJJJI("AudioTrackType", this.LIZIZ.LIZ.name());
        String uuid3 = null;
        if (nLETrackLJJJJI != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL()) != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            nLETrackSlot = next;
            if (nLETrackSlot == null) {
                nLETrackSlot = null;
            }
        } else {
            nLETrackLJJJJI = null;
            nLETrackSlot = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.find track ");
        if (nLETrackLJJJJI != null) {
            uuid = nLETrackLJJJJI.getUUID();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        sb.append(" slot ");
        if (nLETrackSlot != null) {
            uuid2 = nLETrackSlot.getUUID();
        } else {
            uuid2 = null;
        }
        sb.append(uuid2);
        LJFF(StringBuilderCache.release(sb));
        if (nLETrackSlot != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" 2.update ");
            if (nLETrackLJJJJI != null) {
                uuid3 = nLETrackLJJJJI.getUUID();
            }
            sb2.append(uuid3);
            sb2.append(" slot ");
            sb2.append(nLETrackSlot.getUUID());
            sb2.append(' ');
            LJFF(StringBuilderCache.release(sb2));
            LJII(nLETrackSlot);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.ies.nle.editor_jni.NLETrackSlot r5) {
        /*
            r4 = this;
            java.lang.String r0 = "slot"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r5.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLESegmentAudio r1 = com.bytedance.ies.nle.editor_jni.NLESegmentAudio.dynamicCast(r0)
            r3 = 1
            if (r1 == 0) goto L3e
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r4.LIZIZ
            boolean r0 = r0.LJIILLIIL
            if (r0 == 0) goto L80
            int r0 = com.bytedance.ies.nle.editor_jni.NLESegmentAudio.getREPEAT_INFINITE()
        L1a:
            r1.setRepeatCount(r0)
            com.bytedance.ies.nle.editor_jni.NLEResourceAV r2 = r1.getAVFile()
            if (r2 == 0) goto L3e
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r4.LIZIZ
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams$MVType r0 = r0.LJIIZILJ
            if (r0 == 0) goto L7d
            int[] r1 = X.C712130Rpo.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L7a
            r0 = 2
            if (r1 == r0) goto L77
            r0 = 3
            if (r1 != r0) goto L7d
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.MUSIC_MV_AUDIO
        L3b:
            r2.LJIJ(r0)
        L3e:
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r4.LIZIZ
            java.lang.String r1 = r0.LJIILJJIL
            if (r1 == 0) goto L91
            java.lang.String r0 = "d_bgmId"
            r5.setExtra(r0, r1)
            boolean r0 = X.C714990RuQ.LIZJ
            if (r0 == 0) goto L91
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r5.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r0.getResource()
            java.lang.String r3 = "biz_res_id"
            java.lang.String r0 = r0.getExtra(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L91
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r5.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r2 = r0.getResource()
            int r0 = r1.length()
            if (r0 != 0) goto L85
            java.security.InvalidParameterException r1 = new java.security.InvalidParameterException
            java.lang.String r0 = "genMusicUrs but musicId is empty"
            r1.<init>(r0)
            throw r1
        L77:
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.ALGORITHM_MV_AUDIO
            goto L3b
        L7a:
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.NORMAL_MV_AUDIO
            goto L3b
        L7d:
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = com.bytedance.ies.nle.editor_jni.NLEResType.AUDIO
            goto L3b
        L80:
            int r0 = com.bytedance.ies.nle.editor_jni.NLESegmentAudio.getREPEAT_NORMAL()
            goto L1a
        L85:
            java.lang.String r1 = com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI.NLEResourceIdConverter_convertMusicIdResource(r1)
            java.lang.String r0 = "convertMusicIdResource(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.setExtra(r3, r1)
        L91:
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r4.LIZIZ
            java.lang.String r1 = r0.LJIILL
            if (r1 == 0) goto L9c
            java.lang.String r0 = "d_bgmName"
            r5.setExtra(r0, r1)
        L9c:
            X.0Rqf r1 = new X.0Rqf
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r4.LIZIZ
            r1.<init>(r0)
            com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams r0 = r4.LIZIZ
            X.C712660Rqf.LJII(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C712110Rpm.LJII(com.bytedance.ies.nle.editor_jni.NLETrackSlot):void");
    }
}
