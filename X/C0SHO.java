package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.INLEMediaSettings;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import com.ss.ugc.android.editor.core.handler.real.BaseNLEHandler;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHO, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHO extends BaseNLEHandler implements InterfaceC723650SKa {
    public static final /* synthetic */ int g = 0;

    @Override // X.InterfaceC723650SKa
    public final void LJJI() {
    }

    @Override // X.InterfaceC723650SKa
    public final float LJJJZ() {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL())) != null) {
            return nLESegmentVideoDynamicCast.getAbsSpeed();
        }
        return 1.0f;
    }

    public final void LJJLIIIJJI() {
        NLETrack selectedTrack = this.a.getSelectedTrack();
        if (selectedTrack != null) {
            if (!selectedTrack.hasExtra("track_extra_is_video_edit_speed")) {
                selectedTrack.setExtra("track_extra_is_video_edit_speed", "true");
            }
            if (selectedTrack.LJJLIIIJ()) {
                this.a.getMainTrack().LJLJJI();
                C721120SAh.LIZLLL(C722920SHf.LJIIJ(this.a));
                C721120SAh.LJIIIIZZ(C722920SHf.LJIIJ(this.a));
                C721120SAh.LIZJ(C722920SHf.LJIIJ(this.a));
                C721120SAh.LJFF(C722920SHf.LJIIJ(this.a));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SHO(C0SHZ editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
    }

    @Override // X.InterfaceC723650SKa
    public final boolean LIZJ(CommitLevel commitLevel) {
        int i = C0SHV.LIZJ;
        return C0SHK.LIZJ(this.a);
    }

    public static void LJJLIIIJL(String str) {
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    @Override // X.InterfaceC723650SKa
    public final boolean LJII(CommitLevel commitLevel) throws NumberFormatException {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null) {
            return false;
        }
        int iLJIIIZ = (((int) nLETrackSlotLJJLIIIJILLIZJL.LJIIIZ()) - 90) % 360;
        String strValueOf = String.valueOf((int) Math.abs(nLETrackSlotLJJLIIIJILLIZJL.LJIIIZ()));
        String strValueOf2 = String.valueOf(Math.abs(iLJIIIZ));
        float f = 1.0f;
        if (Math.abs(iLJIIIZ) != 90 && Math.abs(iLJIIIZ) != 270) {
            if ((Math.abs(iLJIIIZ) == 0 || Math.abs(iLJIIIZ) == 180) && nLETrackSlotLJJLIIIJILLIZJL.LJIIJ() == nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL().getResource().LJIIIZ() / nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL().getResource().LIZJ()) {
                if (nLETrackSlotLJJLIIIJILLIZJL.hasExtra("slot_extra_init_scale")) {
                    String extra = nLETrackSlotLJJLIIIJILLIZJL.getExtra("slot_extra_init_scale");
                    Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                    f = Float.parseFloat(extra);
                }
                nLETrackSlotLJJLIIIJILLIZJL.LJJIJL(f);
            }
        } else {
            if (!nLETrackSlotLJJLIIIJILLIZJL.hasExtra("slot_extra_init_scale")) {
                nLETrackSlotLJJLIIIJILLIZJL.setExtra("slot_extra_init_scale", String.valueOf(nLETrackSlotLJJLIIIJILLIZJL.LJIIJ()));
            }
            nLETrackSlotLJJLIIIJILLIZJL.LJJIJL((nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL().getResource().LJIIIZ() * 1.0f) / nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL().getResource().LIZJ());
        }
        nLETrackSlotLJJLIIIJILLIZJL.LJJIJIL(iLJIIIZ);
        C722920SHf.LJIJI(this.a, "rotate_changed_event", Integer.valueOf(iLJIIIZ));
        int i = -iLJIIIZ;
        C722920SHf.LJIJI(this.a, "update_rotate_degree", new C723920SLb(true, String.valueOf(i)));
        C722920SHf.LJIJI(this.a, "current_rotate_degree", Integer.valueOf(i));
        if (!nLETrackLJJLIIIJ.hasExtra("track_extra_is_rotated")) {
            nLETrackLJJLIIIJ.setExtra("track_extra_is_rotated", "true");
        }
        nLETrackSlotLJJLIIIJILLIZJL.setExtra("function_rotation", String.valueOf((iLJIIIZ + 360) % 360));
        LJJL(commitLevel, GsonUtil.LIZIZ(new C0SMR(ActionType.ROTATE_FUNCTION.getNameId(), strValueOf, strValueOf2)));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    @Override // X.InterfaceC723650SKa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJ(com.ss.ugc.android.editor.core.api.CommitLevel r13) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SHO.LJIJJ(com.ss.ugc.android.editor.core.api.CommitLevel):boolean");
    }

    @Override // X.InterfaceC723650SKa
    public final boolean LJJIFFI(List<EditMedia> selectedMedias) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        boolean z;
        NLEResType nLEResType;
        long micros;
        long micros2;
        long jLIZLLL;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        int i = 0;
        if (nLETrackLJJLIIIJ == null || (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) == null) {
            return false;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrackLJJLIIIJ.LJJLIIJ();
        if (arrayListLJJLIIJ2.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        EditMedia editMedia = selectedMedias.get(0);
        long duration = nLETrackSlotLJJLIIIJILLIZJL.getDuration();
        C0SHZ c0shz = this.a;
        Intrinsics.checkNotNullParameter(c0shz, "<this>");
        NLETrackSlot selectedTrackSlot = c0shz.getSelectedTrackSlot();
        int i2 = -1;
        if (selectedTrackSlot != null) {
            long jLIZLLL2 = selectedTrackSlot.LIZLLL();
            long j = 1000;
            long j2 = jLIZLLL2 / j;
            NLETrack selectedTrack = c0shz.getSelectedTrack();
            if (selectedTrack != null && (arrayListLJJLIIJ = selectedTrack.LJJLIIJ()) != null) {
                Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                while (it.hasNext()) {
                    NLETrackSlot next = it.next();
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (next.LIZLLL() / j == j2) {
                        i2 = i;
                    }
                    i = i3;
                }
            }
        }
        String path = editMedia.getPath();
        editMedia.isVideo();
        C0LYG c0lygLIZIZ = C721520SBv.LIZIZ(this.a.getActivity(), path);
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL());
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        if (editMedia.isVideo()) {
            nLEResType = NLEResType.VIDEO;
        } else {
            nLEResType = NLEResType.IMAGE;
        }
        nLEResourceAV.LJIJ(nLEResType);
        if (z) {
            micros = TimeUnit.MILLISECONDS.toMicros(c0lygLIZIZ.LJ);
        } else {
            micros = duration;
        }
        nLEResourceAV.LJIIJJI(micros);
        nLEResourceAV.LJIILIIL(c0lygLIZIZ.LIZJ);
        nLEResourceAV.LJIJI(c0lygLIZIZ.LIZIZ);
        nLEResourceAV.LJIILJJIL(editMedia.getPath());
        nLESegmentVideoDynamicCast.setAVFile(nLEResourceAV);
        nLESegmentVideoDynamicCast.setTimeClipStart(0L);
        if (z) {
            micros2 = TimeUnit.MILLISECONDS.toMicros(c0lygLIZIZ.LJ);
        } else {
            micros2 = TimeUnit.MILLISECONDS.toMicros(duration / 1000);
        }
        nLESegmentVideoDynamicCast.setTimeClipEnd(micros2);
        nLESegmentVideoDynamicCast.setKeepTone(true);
        Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
        C721120SAh.LJI(nLESegmentVideoDynamicCast);
        nLETrackSlotLJJLIIIJILLIZJL.LJJIJLIJ(nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI());
        if (z) {
            jLIZLLL = TimeUnit.MILLISECONDS.toMicros(c0lygLIZIZ.LJ);
        } else {
            jLIZLLL = nLETrackSlotLJJLIIIJILLIZJL.LIZLLL();
        }
        nLETrackSlotLJJLIIIJILLIZJL.LJJIII(jLIZLLL);
        C721520SBv.LJJI(LJJIIJZLJL());
        nLETrackSlotLJJLIIIJILLIZJL.LJJIJL(1.0f);
        nLETrackSlotLJJLIIIJILLIZJL.LJJIIJ(nLETrackSlotLJJLIIIJILLIZJL.LIZJ());
        if (!nLETrackLJJLIIIJ.LJJLIIIJ()) {
            nLETrackSlotLJJLIIIJILLIZJL.LJJIJL(0.8f);
        }
        if (arrayListLJJLIIJ2.size() == 1 || i2 == 0) {
            nLETrackLJJLIIIJ.LJL(LJJLIIIJILLIZJL());
            nLETrackLJJLIIIJ.LJJJJ(nLETrackSlotLJJLIIIJILLIZJL);
        } else {
            NLETrackSlot nLETrackSlot = arrayListLJJLIIJ2.get(i2 - 1);
            nLETrackLJJLIIIJ.LJL(LJJLIIIJILLIZJL());
            nLETrackLJJLIIIJ.LJJJJI(nLETrackSlotLJJLIIIJILLIZJL, nLETrackSlot);
        }
        nLETrackLJJLIIIJ.LJLJJI();
        C722920SHf.LJFF(this.a);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ef  */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0SHT] */
    @Override // X.InterfaceC723650SKa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(final X.C0SHR r22) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SHO.LJJJJZ(X.0SHR):void");
    }

    @Override // X.InterfaceC723650SKa
    public final void LJIJI(float f, CommitLevel commitLevel) {
        NLETrack nLETrackLIZ;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2;
        boolean z;
        NLEModel nleModel = LJJIIJZLJL();
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        boolean z2 = Boolean.parseBoolean(nleModel.getExtra("stick_point_on_off_key"));
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        int i = 0;
        boolean z3 = true;
        if (nLETrackLJJJLL != null && (arrayListLJJLIIIJLLLLLLLZ2 = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (it.hasNext()) {
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null && nLESegmentVideoDynamicCast.getType() == NLEResType.VIDEO) {
                    nLESegmentVideoDynamicCast.setVolume(f);
                    if (z2) {
                        if (f == 0.0f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        nLESegmentVideoDynamicCast.setEnableAudio(!z);
                    }
                }
            }
        }
        if (f != 0.0f) {
            z3 = false;
        }
        NLETrack nLETrackLJJJLL2 = nleModel.LJJJLL();
        if (nLETrackLJJJLL2 != null) {
            nLETrackLJJJLL2.setExtra("is_maintrack_mute", String.valueOf(z3));
        }
        if (C0SB1.LIZIZ && (nLETrackLIZ = C721260SAv.LIZ(nleModel)) != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLIZ.LJJLIIIJLLLLLLLZ()) != null) {
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast != null) {
                    nLESegmentAudioDynamicCast.setVolume(f);
                }
                i = i2;
            }
        }
        LJJL(commitLevel, null);
    }

    @Override // X.InterfaceC723650SKa
    public final void LJJIJ(C0SHM param, CommitLevel commitLevel) {
        float absSpeed;
        boolean keepTone;
        Intrinsics.checkNotNullParameter(param, "param");
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null) {
            this.a.getNleSession().LJFF().LJIILIIL(30);
            NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL());
            if (nLESegmentVideoDynamicCast != null) {
                Float f = param.LIZ;
                if (f != null) {
                    absSpeed = f.floatValue();
                } else {
                    absSpeed = nLESegmentVideoDynamicCast.getAbsSpeed();
                }
                Boolean bool = param.LIZIZ;
                if (bool != null) {
                    keepTone = bool.booleanValue();
                } else {
                    keepTone = nLESegmentVideoDynamicCast.getKeepTone();
                }
                if (!param.LIZJ) {
                    this.f.pause();
                    nLESegmentVideoDynamicCast.setAbsSpeed(absSpeed);
                    long timeClipEnd = nLESegmentVideoDynamicCast.getTimeClipEnd() - nLESegmentVideoDynamicCast.getTimeClipStart();
                    nLETrackSlotLJJLIIIJILLIZJL.LJJIII(nLETrackSlotLJJLIIIJILLIZJL.LJIIJJI() + ((long) (timeClipEnd / nLESegmentVideoDynamicCast.getAbsSpeed())));
                    ArrayList<NLEVideoAnimation> arrayListLJJLIL = nLETrackSlotLJJLIIIJILLIZJL.LJJLIL();
                    if (arrayListLJJLIL != null) {
                        Iterator<NLEVideoAnimation> it = arrayListLJJLIL.iterator();
                        while (it.hasNext()) {
                            NLEVideoAnimation next = it.next();
                            next.LJJIII(next.LJIIJJI() + ((long) ((next.LIZIZ() - next.LJIIJJI()) / absSpeed)));
                        }
                    }
                    nLESegmentVideoDynamicCast.setKeepTone(keepTone);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("视频片段变速：nleSpeed=");
                    sb.append(absSpeed);
                    sb.append(", duration=");
                    sb.append(timeClipEnd);
                    sb.append(", endTime=");
                    sb.append(nLETrackSlotLJJLIIIJILLIZJL.LIZIZ());
                    C721270SAw.LIZIZ("NLE-Shadow", StringBuilderCache.release(sb));
                    C0SB1.LJI(C722920SHf.LJIIJ(this.a), nLETrackSlotLJJLIIIJILLIZJL, param);
                    LJJLIIIJJI();
                    LJJL(commitLevel, null);
                }
                if (nLESegmentVideoDynamicCast.getCurveAveSpeed() != 1.0d) {
                    nLESegmentVideoDynamicCast.clearSegCurveSpeedPoint();
                    nLESegmentVideoDynamicCast.setExtra("curve_speed_name", "");
                    LJJL(commitLevel, null);
                }
                C0SHN c0shn = param.LIZLLL;
                if (c0shn != null) {
                    c0shn.LIZ(absSpeed, keepTone);
                }
            }
        }
    }

    @Override // X.InterfaceC723650SKa
    public final void LJ(float f, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL;
        boolean z;
        Float fValueOf;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLESegmentVideo nLESegmentVideoDynamicCast2;
        NLETrack nLETrackLJJLIIIJ = LJJLIIIJ();
        if (nLETrackLJJLIIIJ != null && (nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null) {
            boolean z2 = Boolean.parseBoolean(LJJIIJZLJL().getExtra("stick_point_on_off_key"));
            if (Boolean.parseBoolean(nLETrackLJJLIIIJ.getExtra("is_maintrack_mute")) && f != 0.0f) {
                nLETrackLJJLIIIJ.setExtra("is_maintrack_mute", "false");
            }
            if (z2 && f != 0.0f && (nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL())) != null) {
                nLESegmentVideoDynamicCast2.setEnableAudio(true);
            }
            if (C722920SHf.LJIILJJIL(nLETrackLJJLIIIJ) == NLETrackType.VIDEO) {
                nLETrackLJJLIIIJ.setExtra("track_extra_is_video_edit_volume", "true");
            } else if (C722920SHf.LJIILJJIL(nLETrackLJJLIIIJ) == NLETrackType.AUDIO) {
                nLETrackLJJLIIIJ.setExtra("track_extra_is_audio_edit_volume", "true");
            }
            if (C721520SBv.LJIIL(nLETrackLJJLIIIJ) && nLETrackLJJLIIIJ.LJJLIIJ().size() > 1) {
                nLETrackLJJLIIIJ.setExtra("AudioTrackType", "EDITOR_MUSIC");
            }
            NLESegment nLESegmentLJJLIIIJILLIZJL = nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL();
            Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
            C721520SBv.LJIL(nLESegmentLJJLIIIJILLIZJL, f);
            NLEModel nleModel = LJJIIJZLJL();
            Intrinsics.checkNotNullParameter(nleModel, "nleModel");
            if (C0SB1.LIZIZ) {
                int iLIZ = C0SB1.LIZ(nleModel, nLETrackSlotLJJLIIIJILLIZJL);
                NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
                if (nLETrackLIZ != null && (nLETrackSlotLJJLIIIJL = nLETrackLIZ.LJJLIIIJL(iLIZ)) != null) {
                    NLESegment nLESegmentLJJLIIIJILLIZJL2 = nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL();
                    Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL2, "getMainSegment(...)");
                    C721520SBv.LJIL(nLESegmentLJJLIIIJILLIZJL2, f);
                }
            }
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (z && nLETrackLJJLIIIJ.LJJLIIIJ()) {
                if (z2 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJLIIIJILLIZJL.LJJLIIIJILLIZJL())) != null) {
                    nLESegmentVideoDynamicCast.setEnableAudio(false);
                }
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJLIIIJ.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast != null) {
                            fValueOf = Float.valueOf(nLESegmentAudioDynamicCast.getVolume());
                        } else {
                            fValueOf = null;
                        }
                        if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                            break;
                        }
                    } else {
                        nLETrackLJJLIIIJ.setExtra("is_maintrack_mute", "true");
                        break;
                    }
                }
            }
            LJJL(commitLevel, null);
        }
    }

    @Override // X.InterfaceC723650SKa
    public final void LJIIZILJ(C0SHM param, CommitLevel commitLevel) {
        float absSpeed;
        boolean keepTone;
        INLEMediaSettings iNLEMediaSettingsLJFF;
        Intrinsics.checkNotNullParameter(param, "param");
        NLEModel nleModel = C722920SHf.LJIIJ(this.a);
        C0SHZ editorContext = this.a;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nleModel.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            if (next != null) {
                INLEMediaSession nleSession = editorContext.getNleSession();
                if (nleSession != null && (iNLEMediaSettingsLJFF = nleSession.LJFF()) != null) {
                    iNLEMediaSettingsLJFF.LJIILIIL(30);
                }
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next.LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null) {
                    Float f = param.LIZ;
                    if (f != null) {
                        absSpeed = f.floatValue();
                    } else {
                        absSpeed = nLESegmentVideoDynamicCast.getAbsSpeed();
                    }
                    Boolean bool = param.LIZIZ;
                    if (bool != null) {
                        keepTone = bool.booleanValue();
                    } else {
                        keepTone = nLESegmentVideoDynamicCast.getKeepTone();
                    }
                    if (!param.LIZJ) {
                        editorContext.getPlayer().pause();
                        nLESegmentVideoDynamicCast.setAbsSpeed(absSpeed);
                        long timeClipEnd = nLESegmentVideoDynamicCast.getTimeClipEnd() - nLESegmentVideoDynamicCast.getTimeClipStart();
                        next.LJJIII(next.LJIIJJI() + ((long) (timeClipEnd / nLESegmentVideoDynamicCast.getAbsSpeed())));
                        ArrayList<NLEVideoAnimation> arrayListLJJLIL = next.LJJLIL();
                        if (arrayListLJJLIL != null) {
                            Iterator<NLEVideoAnimation> it2 = arrayListLJJLIL.iterator();
                            while (it2.hasNext()) {
                                NLEVideoAnimation next2 = it2.next();
                                next2.LJJIII(next2.LJIIJJI() + ((long) ((next2.LIZIZ() - next2.LJIIJJI()) / absSpeed)));
                            }
                        }
                        nLESegmentVideoDynamicCast.setKeepTone(keepTone);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("视频片段变速：nleSpeed=");
                        sb.append(absSpeed);
                        sb.append(", duration=");
                        sb.append(timeClipEnd);
                        sb.append(", endTime=");
                        sb.append(next.LIZIZ());
                        C721270SAw.LIZIZ("NLE-Shadow", StringBuilderCache.release(sb));
                        C0SB1.LJI(C722920SHf.LJIIJ(editorContext), next, param);
                    }
                    if (nLESegmentVideoDynamicCast.getCurveAveSpeed() != 1.0d) {
                        nLESegmentVideoDynamicCast.clearSegCurveSpeedPoint();
                        nLESegmentVideoDynamicCast.setExtra("curve_speed_name", "");
                    }
                    C0SHN c0shn = param.LIZLLL;
                    if (c0shn != null) {
                        c0shn.LIZ(absSpeed, keepTone);
                    }
                }
            }
        }
        LJJLIIIJJI();
        LJJL(commitLevel, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0097 A[SYNTHETIC] */
    @Override // X.InterfaceC723650SKa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(boolean r12, com.ss.ugc.android.editor.core.api.CommitLevel r13) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SHO.LJJIII(boolean, com.ss.ugc.android.editor.core.api.CommitLevel):void");
    }

    @Override // X.InterfaceC723650SKa
    public final NLETrackSlot LJJIL(List<EditMedia> selectedMedias, C0SHP param) {
        long jLJJ;
        long jLJJ2;
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        Intrinsics.checkNotNullParameter(param, "param");
        Long l = param.LIZIZ;
        NLETrackSlot nLETrackSlot = null;
        if (l != null) {
            long jLongValue = l.longValue();
            boolean z = false;
            String path = selectedMedias.get(0).getPath();
            selectedMedias.get(0).isVideo();
            C0LYG c0lygLIZIZ = C721520SBv.LIZIZ(this.a.getActivity(), path);
            int iLJJI = C721520SBv.LJJI(LJJIIJZLJL()) + 1;
            for (EditMedia editMedia : selectedMedias) {
                NLETrack nLETrack = new NLETrack();
                nLETrack.LJJIIJ(C721520SBv.LJ(LJJIIJZLJL(), UGCMonitor.TYPE_VIDEO));
                C721520SBv.LJIJJLI(nLETrack, UGCMonitor.TYPE_VIDEO);
                nLETrack.LJLIIL(NLETrackType.VIDEO);
                nLETrack.LJLIL(z);
                nLETrackSlot = new NLETrackSlot();
                nLETrackSlot.LJJIJL(0.8f);
                nLETrackSlot.LJJIIJ(iLJJI);
                NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                NLEResourceAV nLEResourceAV = new NLEResourceAV();
                if (editMedia.isVideo()) {
                    nLEResourceAV.LJIJ(NLEResType.VIDEO);
                } else {
                    nLEResourceAV.LJIJ(NLEResType.IMAGE);
                }
                if (editMedia.isVideo()) {
                    Intrinsics.checkNotNull(c0lygLIZIZ);
                    jLJJ = C721520SBv.LJJ(c0lygLIZIZ.LJ);
                } else {
                    jLJJ = C721520SBv.LJJ(jLongValue);
                }
                nLEResourceAV.LJIIJJI(jLJJ);
                Intrinsics.checkNotNull(c0lygLIZIZ);
                int i = c0lygLIZIZ.LIZLLL;
                if (i != 90 && i != 270) {
                    nLEResourceAV.LJIILIIL(c0lygLIZIZ.LIZJ);
                    nLEResourceAV.LJIJI(c0lygLIZIZ.LIZIZ);
                } else {
                    nLEResourceAV.LJIILIIL(c0lygLIZIZ.LIZIZ);
                    nLEResourceAV.LJIJI(c0lygLIZIZ.LIZJ);
                }
                nLEResourceAV.LJIILJJIL(path);
                nLESegmentVideo.setAVFile(nLEResourceAV);
                long jLongValue2 = 0;
                nLESegmentVideo.setTimeClipStart(0L);
                if (editMedia.isVideo()) {
                    jLJJ2 = C721520SBv.LJJ(c0lygLIZIZ.LJ);
                } else {
                    jLJJ2 = C721520SBv.LJJ(jLongValue);
                }
                nLESegmentVideo.setTimeClipEnd(jLJJ2);
                nLESegmentVideo.setKeepTone(true);
                nLETrackSlot.LJLIIL(nLESegmentVideo);
                Long l2 = param.LIZ;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                nLETrackSlot.LJJIJLIJ(jLongValue2);
                nLETrack.LJJJJ(nLETrackSlot);
                nLETrack.setExtra("track_layer", String.valueOf(C721520SBv.LJJI(LJJIIJZLJL()) + 1));
                NLEModel nLEModelLJJIIJZLJL = LJJIIJZLJL();
                int iLJJI2 = C721520SBv.LJJI(LJJIIJZLJL()) + 1;
                Intrinsics.checkNotNullParameter(nLEModelLJJIIJZLJL, "<this>");
                nLEModelLJJIIJZLJL.setExtra("track_layer", String.valueOf(iLJJI2));
                LJJIIJZLJL().LJJJI(nLETrack);
                this.a.getMainTrack().LJLJJI();
                C722920SHf.LJFF(this.a);
                z = false;
            }
            Long l3 = param.LIZ;
            if (l3 != null) {
                this.a.getPlayer().LJIIIZ(l3.longValue());
            }
        }
        return nLETrackSlot;
    }

    @Override // X.InterfaceC723650SKa
    public final void LJIILIIL(float f, List<? extends NLEResType> targetResTypes, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(targetResTypes, "targetResTypes");
        C721120SAh.LIZ(f, LJJIIJZLJL(), targetResTypes);
        LJJL(commitLevel, null);
    }

    @Override // X.InterfaceC723650SKa
    public final void LJIILLIIL(List<EditMedia> selectedMedias, C0SHP param, CommitLevel commitLevel) {
        int i;
        int i2;
        NLEResType nLEResType;
        long micros;
        long micros2;
        Intrinsics.checkNotNullParameter(selectedMedias, "selectedMedias");
        Intrinsics.checkNotNullParameter(param, "param");
        Integer num = param.LIZJ;
        if (num != null) {
            int iIntValue = num.intValue();
            Long l = param.LIZIZ;
            if (l != null) {
                long jLongValue = l.longValue();
                NLETrackSlot nLETrackSlot = null;
                for (EditMedia editMedia : selectedMedias) {
                    String path = editMedia.getPath();
                    editMedia.isVideo();
                    C0LYG c0lygLIZIZ = C721520SBv.LIZIZ(this.a.getActivity(), path);
                    if (c0lygLIZIZ.LJ != 0) {
                        NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
                        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
                        NLEResourceAV nLEResourceAV = new NLEResourceAV();
                        int i3 = c0lygLIZIZ.LIZLLL;
                        if (i3 != 90 && i3 != 270) {
                            i = c0lygLIZIZ.LIZIZ;
                        } else {
                            i = c0lygLIZIZ.LIZJ;
                        }
                        if (i3 != 90 && i3 != 270) {
                            i2 = c0lygLIZIZ.LIZJ;
                        } else {
                            i2 = c0lygLIZIZ.LIZIZ;
                        }
                        if (editMedia.isVideo()) {
                            nLEResType = NLEResType.VIDEO;
                        } else {
                            nLEResType = NLEResType.IMAGE;
                        }
                        nLEResourceAV.LJIJ(nLEResType);
                        if (editMedia.isVideo()) {
                            micros = TimeUnit.MILLISECONDS.toMicros(c0lygLIZIZ.LJ);
                        } else {
                            micros = TimeUnit.MILLISECONDS.toMicros(jLongValue);
                        }
                        nLEResourceAV.LJIIJJI(micros);
                        nLEResourceAV.LJIILIIL(i2);
                        nLEResourceAV.LJIJI(i);
                        nLEResourceAV.LJIILJJIL(editMedia.getPath());
                        String originPath = editMedia.getOriginPath();
                        if (originPath == null) {
                            originPath = "";
                        }
                        nLEResourceAV.setExtra("original_path", originPath);
                        nLESegmentVideo.setAVFile(nLEResourceAV);
                        nLESegmentVideo.setTimeClipStart(0L);
                        if (editMedia.isVideo()) {
                            micros2 = TimeUnit.MILLISECONDS.toMicros(c0lygLIZIZ.LJ);
                        } else {
                            micros2 = TimeUnit.MILLISECONDS.toMicros(jLongValue);
                        }
                        nLESegmentVideo.setTimeClipEnd(micros2);
                        nLESegmentVideo.setKeepTone(true);
                        if (Intrinsics.areEqual(param.LIZLLL, Boolean.TRUE)) {
                            nLESegmentVideo.setVolume(0.0f);
                            nLETrackSlot2.setExtra("slot_mute_volume", "1.0");
                        }
                        C721120SAh.LJI(nLESegmentVideo);
                        nLETrackSlot2.LJLIIL(nLESegmentVideo);
                        NLERefactoredComposerFilter nLERefactoredComposerFilter = param.LJ;
                        if (nLERefactoredComposerFilter != null) {
                            nLETrackSlot2.LJJJJ(NLERefactoredComposerFilter.LJJJI(nLERefactoredComposerFilter.deepClone(true)));
                        }
                        NLERefactoredComposerFilter nLERefactoredComposerFilter2 = param.LJFF;
                        if (nLERefactoredComposerFilter2 != null) {
                            nLETrackSlot2.LJJJJ(NLERefactoredComposerFilter.LJJJI(nLERefactoredComposerFilter2.deepClone(true)));
                        }
                        nLETrackSlot2.setExtra("slot_extra_is_import_from_album", "true");
                        nLETrackSlot2.setExtra("is_upload_from_advanced_edit", "true");
                        if (editMedia.getInfiniComposerID() != null) {
                            nLETrackSlot2.setExtra("infini_composer_id", editMedia.getInfiniComposerID());
                        }
                        this.a.getMainTrack().setExtra("track_extra_is_import_from_album", "true");
                        this.a.getMainTrack().LJJJJJ(nLETrackSlot2, iIntValue);
                        iIntValue++;
                        if (nLETrackSlot == null) {
                            nLETrackSlot = nLETrackSlot2;
                        }
                    }
                }
                C0SB1.LJ(LJJIIJZLJL());
                this.a.getMainTrack().LJLJJI();
                C721120SAh.LJIIIIZZ(C722920SHf.LJIIJ(this.a));
                C721120SAh.LIZJ(C722920SHf.LJIIJ(this.a));
                LJJL(commitLevel, GsonUtil.LIZIZ(new C0SMR(ActionType.ADD_VIDEO.getNameId())));
                C722920SHf.LJIJJ(this.a, "select_slot_and_seek_to_start", new C0SNK(nLETrackSlot, 0, null, 14));
                C722920SHf.LJIJI(this.a, "main_track_slot_add_event", Unit.INSTANCE);
            }
        }
    }

    @Override // X.InterfaceC723650SKa
    public final void LJIIIZ(NLETrackSlot nleTrackSlot, int i, int i2, CommitLevel commitLevel) {
        NLETrack nLETrackLIZ;
        Intrinsics.checkNotNullParameter(nleTrackSlot, "nleTrackSlot");
        if (i != i2 && NLESegmentVideo.dynamicCast((NLENode) nleTrackSlot.LJJLIIIJILLIZJL()) != null) {
            ArrayList<NLEVideoAnimation> arrayListLJJLIL = nleTrackSlot.LJJLIL();
            if (arrayListLJJLIL != null) {
                Iterator<NLEVideoAnimation> it = arrayListLJJLIL.iterator();
                while (it.hasNext()) {
                    it.next();
                    this.f.LJIIZILJ(null);
                }
            }
            NLEModel nleModel = LJJIIJZLJL();
            Intrinsics.checkNotNullParameter(nleModel, "nleModel");
            if (C0SB1.LIZIZ && (nLETrackLIZ = C721260SAv.LIZ(nleModel)) != null) {
                int iLIZ = C0SB1.LIZ(nleModel, nleTrackSlot);
                if (iLIZ == -1) {
                    nleModel.setExtra("extra_key_realign_origin_slots", "true");
                } else {
                    NLETrackSlot nLETrackSlotLJJLIIIJL = nLETrackLIZ.LJJLIIIJL(iLIZ);
                    if (nLETrackSlotLJJLIIIJL != null) {
                        nLETrackLIZ.LJL(nLETrackSlotLJJLIIIJL);
                        nLETrackLIZ.LJJJJJ(nLETrackSlotLJJLIIIJL, i2);
                        nleModel.setExtra("extra_key_realign_origin_slots", "true");
                    }
                }
            }
            this.a.getMainTrack().LJL(nleTrackSlot);
            this.a.getMainTrack().LJJJJJ(nleTrackSlot, i2);
            if (i2 == this.a.getMainTrack().LJJLIIIJLLLLLLLZ().size() - 1) {
                nleTrackSlot.LJJZZIII(null);
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = this.a.getMainTrack().LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIJ.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NLETrackSlot nLETrackSlot = next;
                if (i3 == this.a.getMainTrack().LJJLIIIJLLLLLLLZ().size() - 1) {
                    nLETrackSlot.LJJZZIII(null);
                }
                i3 = i4;
            }
            if (!this.a.getMainTrack().hasExtra("track_extra_is_video_edit_location")) {
                this.a.getMainTrack().setExtra("track_extra_is_video_edit_location", "true");
            }
            LJJL(commitLevel, GsonUtil.LIZIZ(new C0SMR(ActionType.VIDEO_ORDER.getNameId())));
            C722920SHf.LJIJJ(this.a, "select_slot_and_seek_to_start", new C0SNK(nleTrackSlot, 0, null, 14));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC723650SKa
    public final void LJJIIJ(NLETrackSlot slot, long j, long j2, CommitLevel commitLevel) {
        int i;
        String str;
        long fadeInLength;
        String nameId;
        NLETrackType nLETrackTypeLJIILJJIL;
        long fadeOutLength = j2;
        Intrinsics.checkNotNullParameter(slot, "slot");
        if (C721520SBv.LJIILJJIL(slot)) {
            C721270SAw.LIZ("onClip 调整特效 slot的时间");
            NLESegmentEffect.LIZLLL(slot.LJJLIIIJILLIZJL());
            slot.LJJIJLIJ(slot.LJIIJJI() + j);
            slot.LJJIII(j + fadeOutLength);
            LJJL(commitLevel, null);
        }
        NLETrack nLETrackLJJLIIIJJI = LJJIIJZLJL().LJJLIIIJJI(slot);
        if (nLETrackLJJLIIIJJI != null && (nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI)) != null) {
            i = C712220Rpx.LIZ[nLETrackTypeLJIILJJIL.ordinal()];
        } else {
            i = -1;
        }
        if (i == 1) {
            str = "audio";
        } else if (i != 2) {
            if (i == 3) {
                str = "sticker";
            } else if (i == 4) {
                str = "video_effect";
            } else {
                str = "";
            }
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClipTrackSlot trackType = ");
        sb.append(str);
        C721270SAw.LIZIZ("EditorContext", StringBuilderCache.release(sb));
        switch (str.hashCode()) {
            case -1890252483:
                if (str.equals("sticker")) {
                    C722920SHf.LJIJI(this.a, "clip_sticker_slot_event", new C0SHW(slot, j, fadeOutLength));
                    this.f.LJIIJ((int) (LJJIIJZLJL().LJJJLZIJ() / 1000));
                    break;
                }
                break;
            case -409423403:
                if (str.equals("video_effect")) {
                    slot.LJJIJLIJ(slot.LJIIJJI() + j);
                    slot.LJJIII(j + fadeOutLength);
                    LJJL(commitLevel, null);
                    break;
                }
                break;
            case 93166550:
                if (str.equals("audio")) {
                    NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
                    slot.LJJIJLIJ(slot.LJIIJJI() + j);
                    slot.LJJIII(slot.LJIIJJI() + fadeOutLength);
                    nLESegmentAudioDynamicCast.setTimeClipStart(nLESegmentAudioDynamicCast.getTimeClipStart() + j);
                    nLESegmentAudioDynamicCast.setTimeClipEnd((long) (nLESegmentAudioDynamicCast.getTimeClipStart() + (fadeOutLength * nLESegmentAudioDynamicCast.getAbsSpeed())));
                    if (nLESegmentAudioDynamicCast.getFadeInLength() >= fadeOutLength) {
                        fadeInLength = fadeOutLength;
                    } else {
                        fadeInLength = nLESegmentAudioDynamicCast.getFadeInLength();
                    }
                    nLESegmentAudioDynamicCast.setFadeInLength(fadeInLength);
                    if (nLESegmentAudioDynamicCast.getFadeOutLength() < fadeOutLength) {
                        fadeOutLength = nLESegmentAudioDynamicCast.getFadeOutLength();
                    }
                    nLESegmentAudioDynamicCast.setFadeOutLength(fadeOutLength);
                    if (nLETrackLJJLIIIJJI != null && !nLETrackLJJLIIIJJI.hasExtra("track_extra_is_audio_adjust_duration")) {
                        nLETrackLJJLIIIJJI.setExtra("track_extra_is_audio_adjust_duration", "true");
                    }
                    if (C721520SBv.LJIIZILJ(slot)) {
                        nameId = ActionType.EDIT_SOUND_EFFECT.getNameId();
                    } else {
                        nameId = ActionType.ADJUST_INTERVAL.getNameId();
                    }
                    LJJL(commitLevel, nameId);
                    break;
                }
                break;
            case 112202875:
                if (str.equals(UGCMonitor.TYPE_VIDEO)) {
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
                    slot.LJJIJLIJ(slot.LJIIJJI() + j);
                    nLESegmentVideoDynamicCast.setTimeClipStart(nLESegmentVideoDynamicCast.getTimeClipStart() + ((long) (j * nLESegmentVideoDynamicCast.getAbsSpeed())));
                    nLESegmentVideoDynamicCast.setTimeClipEnd(nLESegmentVideoDynamicCast.getTimeClipStart() + ((long) (fadeOutLength * nLESegmentVideoDynamicCast.getAbsSpeed())));
                    LJJL(commitLevel, null);
                    break;
                }
                break;
        }
    }

    @Override // X.InterfaceC723650SKa
    public final void LJIJ(NLETrackSlot slot, int i, int i2, int i3, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLEResourceNode resource;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.a.getPlayer().pause();
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        long j = i2;
        if (Math.abs(j - TimeUnit.MICROSECONDS.toMillis(nLESegmentVideoDynamicCast.getTimeClipEnd() - nLESegmentVideoDynamicCast.getTimeClipStart())) < 3) {
            if (i3 == 0) {
                jLIZIZ = slot.LJIIJJI();
            } else {
                jLIZIZ = slot.LIZIZ();
            }
            this.a.getPlayer().LJIIIZ(jLIZIZ);
            return;
        }
        long j2 = i;
        long j3 = 1000;
        nLESegmentVideoDynamicCast.setTimeClipStart(j2 * j3);
        long j4 = (j2 + j) * j3;
        nLESegmentVideoDynamicCast.setTimeClipEnd(j4);
        slot.LJJIII(slot.LJIIJJI() + nLESegmentVideoDynamicCast.getDuration());
        if (C721520SBv.LJIILL(slot) && (resource = nLESegmentVideoDynamicCast.getResource()) != null) {
            resource.LJIIJJI(j4);
        }
        this.a.getMainTrack().LJLJJI();
        if (!this.a.getMainTrack().hasExtra("track_extra_is_video_adjust_duration")) {
            this.a.getMainTrack().setExtra("track_extra_is_video_adjust_duration", "true");
        }
        NLEModel nleModel = LJJIIJZLJL();
        long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
        long timeClipEnd = nLESegmentVideoDynamicCast.getTimeClipEnd();
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (C0SB1.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncClip::slot.startTime=");
            sb.append(slot.LJIIJJI());
            sb.append(", slot.endTime=");
            sb.append(slot.LIZIZ());
            sb.append(", startTime=");
            sb.append(timeClipStart);
            sb.append(", duration=");
            sb.append(timeClipEnd);
            C721270SAw.LIZ(StringBuilderCache.release(sb));
            int iLIZ = C0SB1.LIZ(nleModel, slot);
            NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
            if (nLETrackLIZ != null && (nLETrackSlotLJJLIIIJL = nLETrackLIZ.LJJLIIIJL(iLIZ)) != null) {
                NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL());
                nLESegmentAudioDynamicCast.setTimeClipStart(timeClipStart);
                nLESegmentAudioDynamicCast.setTimeClipEnd(timeClipEnd);
                NLETrack nLETrackLIZ2 = C721260SAv.LIZ(nleModel);
                if (nLETrackLIZ2 != null) {
                    nLETrackLIZ2.LJLJJI();
                }
                nleModel.setExtra("extra_key_realign_origin_slots", "true");
            }
        }
        C721120SAh.LIZLLL(LJJIIJZLJL());
        C721120SAh.LJIIIIZZ(LJJIIJZLJL());
        C721120SAh.LJFF(LJJIIJZLJL());
        LJJL(commitLevel, GsonUtil.LIZIZ(new C0SMR(ActionType.CLIP.getNameId())));
    }

    public final int LJJLIIIJLJLI(String str, String str2, NLETrack nLETrack, NLETrackSlot nLETrackSlot, boolean z) {
        Long lValueOf;
        String nameId;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast != null) {
            if (z) {
                NLEResType type = nLESegmentVideoDynamicCast.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                lValueOf = Long.valueOf(C724850SOq.LIZIZ(C721520SBv.LIZJ(str2, type, this.a.getActivity()).LJ));
            } else {
                String strLJ = nLESegmentVideoDynamicCast.getResource().LJ();
                Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
                NLEResType type2 = nLESegmentVideoDynamicCast.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                lValueOf = Long.valueOf(C724850SOq.LIZIZ(C721520SBv.LIZJ(strLJ, type2, this.a.getActivity()).LJ));
            }
            if (lValueOf == null) {
                return -1;
            }
            nLESegmentVideoDynamicCast.getResource().LJIIJJI(lValueOf.longValue());
            if (z) {
                nLETrack.setExtra(nLESegmentVideoDynamicCast.getResource().LJ(), str2);
                nLESegmentVideoDynamicCast.setReversedAVFile(NLEResourceAV.LJIJJ(nLESegmentVideoDynamicCast.getAVFile().deepClone(true)));
                nLESegmentVideoDynamicCast.getReversedAVFile().LJIILJJIL(str2);
                nLESegmentVideoDynamicCast.getReversedAVFile().LJIIJJI(lValueOf.longValue());
            }
            NLEModel nleModel = LJJIIJZLJL();
            long jLongValue = lValueOf.longValue();
            Intrinsics.checkNotNullParameter(nleModel, "nleModel");
            if (str != null && C0SB1.LIZIZ) {
                int iLIZ = C0SB1.LIZ(nleModel, nLETrackSlot);
                NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
                if (nLETrackLIZ != null && (nLETrackSlotLJJLIIIJL = nLETrackLIZ.LJJLIIIJL(iLIZ)) != null && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL())) != null) {
                    nLESegmentAudioDynamicCast.setRewind(z);
                    if (z) {
                        nLESegmentAudioDynamicCast.setReversedAVFile(NLEResourceAV.LJIJJ(nLESegmentAudioDynamicCast.getAVFile().deepClone(true)));
                        nLESegmentAudioDynamicCast.getReversedAVFile().LJIILJJIL(str);
                        nLESegmentAudioDynamicCast.getReversedAVFile().LJIIJJI(jLongValue);
                    }
                    if (nLESegmentAudioDynamicCast.getTimeClipEnd() > jLongValue) {
                        nLESegmentAudioDynamicCast.setTimeClipEnd(jLongValue);
                    }
                    long timeClipEnd = jLongValue - nLESegmentAudioDynamicCast.getTimeClipEnd();
                    nLESegmentAudioDynamicCast.setTimeClipEnd(jLongValue - nLESegmentAudioDynamicCast.getTimeClipStart());
                    nLESegmentAudioDynamicCast.setTimeClipStart(timeClipEnd);
                    nLETrackSlotLJJLIIIJL.LJJIII(nLETrackSlotLJJLIIIJL.LJIIJJI() + nLESegmentAudioDynamicCast.getDuration());
                }
            }
            nLESegmentVideoDynamicCast.setRewind(z);
            if (nLESegmentVideoDynamicCast.getTimeClipEnd() > lValueOf.longValue()) {
                nLESegmentVideoDynamicCast.setTimeClipEnd(lValueOf.longValue());
            }
            long jLongValue2 = lValueOf.longValue() - nLESegmentVideoDynamicCast.getTimeClipEnd();
            nLESegmentVideoDynamicCast.setTimeClipEnd(lValueOf.longValue() - nLESegmentVideoDynamicCast.getTimeClipStart());
            nLESegmentVideoDynamicCast.setTimeClipStart(jLongValue2);
            nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + nLESegmentVideoDynamicCast.getDuration());
            if (z) {
                nameId = ActionType.REVERSE_VIDEO.getNameId();
            } else {
                nameId = ActionType.CANCEL_REVERSE.getNameId();
            }
            this.a.getEditor().LJIILL(GsonUtil.LIZIZ(new C0SMR(nameId)));
            InterfaceC723030SHq interfaceC723030SHq = this.f;
            interfaceC723030SHq.seek(interfaceC723030SHq.LJ());
            return 0;
        }
        throw new IllegalStateException("video segment is null, invalid data");
    }

    @Override // X.InterfaceC723650SKa
    public final void LJJII(int i, int i2, NLETrackSlot slot, long j, long j2, long j3, boolean z, CommitLevel commitLevel) {
        int i3;
        String str;
        NLETrackType nLETrackTypeLJIILJJIL;
        Intrinsics.checkNotNullParameter(slot, "slot");
        String strLJIIIZ = null;
        if (C721520SBv.LJIILJJIL(slot)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("move video effect ");
            sb.append(j);
            sb.append(' ');
            sb.append(i2);
            C721270SAw.LIZ(StringBuilderCache.release(sb));
            long duration = slot.getDuration();
            slot.LJJIJLIJ(j);
            slot.LJJIII(slot.LJIIJJI() + duration);
            slot.LJJIIJ(i2);
            LJJL(commitLevel, null);
            return;
        }
        NLETrack nLETrackLJJLIIIJJI = LJJIIJZLJL().LJJLIIIJJI(slot);
        if (nLETrackLJJLIIIJJI != null && (nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrackLJJLIIIJJI)) != null) {
            i3 = C712220Rpx.LIZ[nLETrackTypeLJIILJJIL.ordinal()];
        } else {
            i3 = -1;
        }
        if (i3 == 1) {
            strLJIIIZ = "audio";
        } else if (i3 != 2) {
            if (i3 == 3) {
                strLJIIIZ = "sticker";
            } else {
                NLETrack nLETrackLJJLIIIJJI2 = LJJIIJZLJL().LJJLIIIJJI(slot);
                if (nLETrackLJJLIIIJJI2 != null) {
                    strLJIIIZ = C721520SBv.LJIIIZ(nLETrackLJJLIIIJJI2);
                }
            }
        } else {
            strLJIIIZ = UGCMonitor.TYPE_VIDEO;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onMoveTrackSlot trackType = ");
        if (strLJIIIZ == null) {
            str = "null";
        } else {
            str = strLJIIIZ;
        }
        sb2.append(str);
        C721270SAw.LIZIZ("EditorContext", StringBuilderCache.release(sb2));
        if (strLJIIIZ != null) {
            int iHashCode = strLJIIIZ.hashCode();
            if (iHashCode != -1890252483) {
                if (iHashCode != 93166550) {
                    if (iHashCode == 112202875 && strLJIIIZ.equals(UGCMonitor.TYPE_VIDEO)) {
                        LJJLIIIJJIZ(UGCMonitor.TYPE_VIDEO, slot, j, i, i2, j3, z, commitLevel);
                        this.f.LJIIIZ(j);
                        return;
                    }
                    return;
                }
                if (!strLJIIIZ.equals("audio")) {
                    return;
                }
                LJJLIIIJJIZ("audio", slot, j, i, i2, j3, z, commitLevel);
                return;
            }
            if (!strLJIIIZ.equals("sticker")) {
                return;
            }
            LJJLIIIJJIZ("sticker", slot, j, i, i2, j3, z, commitLevel);
            this.f.LJIIJ((int) (LJJIIJZLJL().LJJJLZIJ() / 1000));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c7 A[LOOP:2: B:85:0x01c7->B:112:0x0278, LOOP_START, PHI: r2
      0x01c7: PHI (r2v3 int) = (r2v2 int), (r2v4 int) binds: [B:84:0x01c5, B:112:0x0278] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJIZ(java.lang.String r23, com.bytedance.ies.nle.editor_jni.NLETrackSlot r24, long r25, int r27, int r28, long r29, boolean r31, com.ss.ugc.android.editor.core.api.CommitLevel r32) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SHO.LJJLIIIJJIZ(java.lang.String, com.bytedance.ies.nle.editor_jni.NLETrackSlot, long, int, int, long, boolean, com.ss.ugc.android.editor.core.api.CommitLevel):void");
    }
}
