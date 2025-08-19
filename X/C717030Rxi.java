package X;

import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioAddOperation;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717030Rxi {
    public static C717020Rxh LIZ(C717080Rxn initParam, NLEEditor empty) {
        NLEResType nLEResType;
        String str;
        List<VEUtils.VEAudioFileInfo> audioFileInfoForAllTracks;
        boolean z;
        boolean z2;
        long jLongValue;
        float fFloatValue;
        long jLongValue2;
        String str2;
        ROTATE_DEGREE rotate_degree;
        Intrinsics.checkNotNullParameter(initParam, "initParam");
        Intrinsics.checkNotNullParameter(empty, "empty");
        empty.LJIIIZ().LJJJIL();
        C717020Rxh c717020Rxh = new C717020Rxh();
        NLETrack nLETrack = new NLETrack();
        C1146840fqB.LJ(nLETrack);
        nLETrack.LJJIIJ(0);
        boolean z3 = true;
        nLETrack.LJLIL(true);
        String[] strArr = initParam.LIZ;
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            long j = 0;
            while (i < length) {
                String str3 = strArr[i];
                int i3 = i2 + 1;
                String[] strArr2 = initParam.LJ;
                if (strArr2 != null) {
                    str = strArr2[i2];
                } else {
                    str = null;
                }
                C717040Rxj c717040Rxj = new C717040Rxj();
                if ((str == null || str.length() == 0) && ((audioFileInfoForAllTracks = VEUtils.getAudioFileInfoForAllTracks(str3)) == null || audioFileInfoForAllTracks.isEmpty())) {
                    z = false;
                } else {
                    z = true;
                }
                c717040Rxj.LJII = z;
                if (str != null && str.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                c717040Rxj.LJIIIIZZ = !z2;
                if (FileAdapterUtils.LJIJ(str3, z3)) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = z3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str3, options);
                    NLEResType nLEResType2 = NLEResType.NONE;
                    c717040Rxj.LJIIIZ = Integer.valueOf(options.outWidth);
                    c717040Rxj.LJIIJ = Integer.valueOf(options.outHeight);
                    c717040Rxj.LJIIJJI = Long.valueOf(PageSessionHandleDelay.DEFAULT);
                    c717040Rxj.LJIIL = str3;
                } else {
                    NLEResType nLEResType3 = NLEResType.NONE;
                    c717040Rxj.LJIIL = str3;
                    VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str3);
                    if (videoFileInfo != null) {
                        c717040Rxj.LJIIJJI = Long.valueOf(videoFileInfo.duration);
                        c717040Rxj.LJIIIZ = Integer.valueOf(videoFileInfo.width);
                        c717040Rxj.LJIIJ = Integer.valueOf(videoFileInfo.height);
                        c717040Rxj.LIZIZ = 0L;
                        c717040Rxj.LIZJ = Long.valueOf(videoFileInfo.duration);
                    }
                }
                if (initParam.LIZIZ != null) {
                    c717040Rxj.LIZIZ = Long.valueOf(r0[i2]);
                }
                if (initParam.LIZJ != null) {
                    c717040Rxj.LIZJ = Long.valueOf(r0[i2]);
                }
                c717040Rxj.LIZLLL = j;
                Long l = c717040Rxj.LIZJ;
                long jLongValue3 = -1;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                Long l2 = c717040Rxj.LIZIZ;
                if (l2 != null) {
                    jLongValue3 = l2.longValue();
                }
                long jLongValue4 = jLongValue - jLongValue3;
                if (jLongValue4 <= 0) {
                    Long l3 = c717040Rxj.LJIIJJI;
                    if (l3 != null) {
                        jLongValue4 = l3.longValue();
                    } else {
                        jLongValue4 = 0;
                    }
                }
                c717040Rxj.LJIIJJI = Long.valueOf(jLongValue4);
                ROTATE_DEGREE[] rotate_degreeArr = initParam.LJI;
                if (rotate_degreeArr != null && (rotate_degree = rotate_degreeArr[i2]) != null) {
                    c717040Rxj.LJFF = Float.valueOf(C1IBC.LIZJ(rotate_degree));
                }
                float[] fArr = initParam.LJFF;
                if (fArr != null) {
                    c717040Rxj.LJI = Float.valueOf(fArr[i2]);
                }
                float f = jLongValue4;
                Float f2 = c717040Rxj.LJI;
                float fFloatValue2 = 1.0f;
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                j += (long) (f / fFloatValue);
                Long l4 = c717040Rxj.LJIIJJI;
                if (l4 != null) {
                    jLongValue2 = l4.longValue();
                } else {
                    jLongValue2 = 0;
                }
                float f3 = jLongValue2;
                Float f4 = c717040Rxj.LJI;
                if (f4 != null) {
                    fFloatValue2 = f4.floatValue();
                }
                c717040Rxj.LJ = ((long) (f3 / fFloatValue2)) + c717040Rxj.LIZLLL;
                String[] strArr3 = initParam.LIZLLL;
                if (strArr3 != null && (str2 = strArr3[i2]) != null) {
                    c717040Rxj.LJIILIIL = str2;
                }
                c717020Rxh.LIZ.add(c717040Rxj);
                i++;
                i2 = i3;
                z3 = true;
            }
        }
        Iterator<C717040Rxj> it = new C714190Rt8(c717020Rxh).LIZIZ.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C717040Rxj next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C717040Rxj c717040Rxj2 = next;
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            nLETrackSlot.LJJIJLIJ(c717040Rxj2.LIZLLL * 1000);
            nLETrackSlot.LJJIII(c717040Rxj2.LJ * 1000);
            Float f5 = c717040Rxj2.LJFF;
            if (f5 != null) {
                nLETrackSlot.LJJIJIL(f5.floatValue());
            }
            String str4 = c717040Rxj2.LJIILIIL;
            if (str4 != null) {
                NLESegmentTransition nLESegmentTransition = new NLESegmentTransition();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(str4);
                nLESegmentTransition.LJ(nLEResourceNode);
                nLETrackSlot.LJJZZIII(nLESegmentTransition);
            }
            NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            if (c717040Rxj2.LJIIIZ != null) {
                nLEResourceAV.LJIJI(r0.intValue());
            }
            if (c717040Rxj2.LJIIJ != null) {
                nLEResourceAV.LJIILIIL(r0.intValue());
            }
            Long l5 = c717040Rxj2.LJIIJJI;
            if (l5 != null) {
                nLEResourceAV.LJIIJJI(l5.longValue() * 1000);
            }
            String str5 = c717040Rxj2.LJIIL;
            if (str5 != null) {
                nLEResourceAV.LJIILJJIL(str5);
                if (FileUtils.LJIILJJIL(str5)) {
                    nLEResType = NLEResType.IMAGE;
                } else {
                    nLEResType = NLEResType.VIDEO;
                }
                nLEResourceAV.LJIJ(nLEResType);
            }
            nLEResourceAV.LJJIIJ(c717040Rxj2.LJII);
            nLEResourceAV.LJJ();
            nLESegmentVideo.setAVFile(nLEResourceAV);
            Float f6 = c717040Rxj2.LJI;
            if (f6 != null) {
                nLESegmentVideo.setSpeed(f6.floatValue());
            }
            Long l6 = c717040Rxj2.LIZIZ;
            if (l6 != null) {
                nLESegmentVideo.setTimeClipStart(l6.longValue() * 1000);
            }
            Long l7 = c717040Rxj2.LIZJ;
            if (l7 != null) {
                nLESegmentVideo.setTimeClipEnd(l7.longValue() * 1000);
            }
            nLETrackSlot.LJLIIL(nLESegmentVideo);
            c717040Rxj2.LIZ = nLETrackSlot.getName();
            nLETrackSlot.setExtra("has_origin_audio_slot", String.valueOf(c717040Rxj2.LJIIIIZZ));
            nLETrack.LJJJJ(nLETrackSlot);
        }
        empty.LJIIIZ().LJJJI(nLETrack);
        String[] strArr4 = initParam.LJ;
        if (strArr4 != null) {
            long j2 = 0;
            for (String str6 : strArr4) {
                AudioParams audioParams = new AudioParams(AudioParams.Type.ORIGIN);
                audioParams.LIZIZ = str6;
                if (VEUtils.getAudioFileInfo(str6) != null) {
                    audioParams.LIZLLL = 0L;
                    audioParams.LJ = r0.duration;
                }
                if (VEUtils.getAudioFileInfo(str6) != null) {
                    audioParams.LIZLLL = 0L;
                    audioParams.LJ = r0.duration;
                }
                audioParams.LJFF = j2;
                j2 += audioParams.LJ - audioParams.LIZLLL;
                new AudioAddOperation(audioParams, false).LIZJ(empty);
            }
        }
        NLETrack nLETrackLJJJJI = empty.LJIIIZ().LJJJJI("AudioTrackType", "ORIGIN");
        if (nLETrackLJJJJI != null) {
            C1146840fqB.LJ(nLETrackLJJJJI);
        }
        return c717020Rxh;
    }
}
