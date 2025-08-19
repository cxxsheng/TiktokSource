package X;

import android.content.Context;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentAIMatting;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyStickerAnim;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.vesdk.VEEditor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096760eXP implements InterfaceC1097720eYx {
    public final C0S1H LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC1097720eYx
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1378190lrK
    public final int LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // X.InterfaceC1378190lrK
    public final void LJIJ() {
        this.LIZ.LJIIL(true);
    }

    @Override // X.InterfaceC1378190lrK
    public final int getDuration() {
        return this.LIZ.getDuration();
    }

    @Override // X.InterfaceC1378190lrK
    public final int pause() {
        return this.LIZ.pause();
    }

    @Override // X.InterfaceC1378190lrK
    public final int play() {
        return this.LIZ.play();
    }

    @Override // X.InterfaceC1378370lrc
    public final NLEModel getModel() {
        return C715280Rut.LIZ(this.LIZ.LJJL());
    }

    @Override // X.InterfaceC1378190lrK
    public final boolean isPlaying() {
        if (this.LIZ.getState() == VEEditor.VEState.STARTED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1378190lrK
    public final int[] LJIILLIIL() {
        return new int[]{this.LIZ.LJJ().width, this.LIZ.LJJ().height};
    }

    @Override // X.InterfaceC1378190lrK
    public final int[] LJIIZILJ() {
        return new int[]{this.LIZ.LJII().width, this.LIZ.LJII().height};
    }

    @Override // X.InterfaceC1378190lrK
    public final int prepare() {
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        C1G59.LIZJ(c0rk7, "CutSameAccess, commitNLEModel:");
        this.LIZ.LJLJI();
        C1G59.LIZJ(c0rk7, "CutSameAccess, videoPlayer.prepare():");
        return this.LIZ.prepare();
    }

    @Override // X.InterfaceC1378190lrK
    public final void LJIJJLI(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC1378370lrc
    public final int LIZJ(boolean z) {
        return this.LIZ.LJJJJZI();
    }

    public C1096760eXP(C0S1H videoPlayer) {
        Intrinsics.checkNotNullParameter(videoPlayer, "videoPlayer");
        this.LIZ = videoPlayer;
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC1378370lrc
    public final void LJFF(float f) {
        this.LIZ.LLILLL(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eXL] */
    @Override // X.InterfaceC1378190lrK
    public final void LJIJI(final Function1<? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJLJLLL(new InterfaceC1114870f0c() { // from class: X.0eXL
            @Override // X.InterfaceC1114870f0c
            public final void LIZ(int i, int i2) {
                listener.invoke(Long.valueOf(i2));
            }
        });
    }

    @Override // X.InterfaceC1378370lrc
    public final void LJ(TextItem item) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLETextTemplateClip next;
        Intrinsics.checkNotNullParameter(item, "item");
        NLEModel model = getModel();
        if (model != null && (arrayListLJJLIIIJL = model.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next2 = it.next();
                if (next2.LJJLJ() == NLETrackType.STICKER) {
                    arrayList.add(next2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next3 = it3.next();
                    NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(next3.LJJLIIIJILLIZJL());
                    if (nLESegmentTextStickerLJIIIZ == null || !Intrinsics.areEqual(item.getMaterialId(), nLESegmentTextStickerLJIIIZ.getExtra("material_id"))) {
                        NLESegmentTextTemplate nLESegmentTextTemplateLIZJ = NLESegmentTextTemplate.LIZJ(next3.LJJLIIIJILLIZJL());
                        if (nLESegmentTextTemplateLIZJ != null) {
                            ArrayList<NLETextTemplateClip> arrayListLJFF = nLESegmentTextTemplateLIZJ.LJFF();
                            Intrinsics.checkNotNullExpressionValue(arrayListLJFF, "getTextClips(...)");
                            Iterator<NLETextTemplateClip> it4 = arrayListLJFF.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    next = it4.next();
                                    if (Intrinsics.areEqual(next.getExtra("material_id"), item.getMaterialId())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            NLETextTemplateClip nLETextTemplateClip = next;
                            if (nLETextTemplateClip != null) {
                                nLETextTemplateClip.LJ(item.getText());
                                return;
                            }
                        }
                    } else {
                        nLESegmentTextStickerLJIIIZ.LJIIL(item.getText());
                        next3.LJJIJIL((float) item.getRotation());
                        next3.LJJIJLIJ(item.getTargetStartTime() * 1000);
                        return;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1378370lrc
    public final void LIZ(MediaItem item) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLEResType nLEResType;
        NLESegmentAIMatting nLESegmentAIMattingLJJJIL;
        Intrinsics.checkNotNullParameter(item, "item");
        Context contextLIZIZ = C765500Tth.LIZIZ();
        NLEModel model = getModel();
        if (model != null && (arrayListLJJLIIIJL = model.LJJLIIIJL()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.VIDEO) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    if (Intrinsics.areEqual(item.a, next2.LJJLIIIJILLIZJL().getExtra("material_id"))) {
                        long j = 1000;
                        next2.LJJIJLIJ(item.b * j);
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            if (item.f) {
                                nLESegmentVideoDynamicCast.getResource().LJIILJJIL(item.q);
                                NLEResourceAV reversedAVFile = nLESegmentVideoDynamicCast.getReversedAVFile();
                                if (reversedAVFile != null) {
                                    reversedAVFile.LJIILJJIL(item.l);
                                }
                            } else {
                                nLESegmentVideoDynamicCast.getResource().LJIILJJIL(item.l);
                            }
                            nLESegmentVideoDynamicCast.getResource().LJIJI(item.i);
                            nLESegmentVideoDynamicCast.getResource().LJIILIIL(item.j);
                            ItemCrop itemCropLIZIZ = C1094960eUV.LIZIZ(contextLIZIZ, item.o, item.d, item.l, item.i, item.j);
                            NLEResourceNode resource = nLESegmentVideoDynamicCast.getResource();
                            String str = item.p;
                            if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
                                nLEResType = NLEResType.IMAGE;
                            } else {
                                nLEResType = NLEResType.VIDEO;
                            }
                            resource.LJIJ(nLEResType);
                            nLESegmentVideoDynamicCast.setClip(C1094960eUV.LIZLLL(itemCropLIZIZ));
                            nLESegmentVideoDynamicCast.setCrop(C1094960eUV.LJ(itemCropLIZIZ));
                            nLESegmentVideoDynamicCast.setTimeClipStart(item.f13791m * j);
                            long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
                            long j2 = item.k;
                            Long.signum(j2);
                            nLESegmentVideoDynamicCast.setTimeClipEnd(timeClipStart + (j2 * j));
                            nLESegmentVideoDynamicCast.setVolume(item.s);
                            if (next2.LJJJJLI() != null && (nLESegmentAIMattingLJJJIL = next2.LJJJJLI().LJJJIL()) != null) {
                                if (nLESegmentAIMattingLJJJIL.LIZJ() != null && !nLESegmentAIMattingLJJJIL.LIZJ().LJIIJ()) {
                                    nLESegmentAIMattingLJJJIL.LJIIJ(nLESegmentAIMattingLJJJIL.LIZJ().LJ());
                                    return;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(TemplateFilesManager.LIZIZ(C765500Tth.LIZIZ(), TemplateFilesManager.Directory.MATTING_CACHE));
                                sb.append('/');
                                sb.append(DigestUtils.md5Hex(next2.LJJLIIIJILLIZJL().getResource().LJ()));
                                sb.append('/');
                                sb.append(next2.getUUID());
                                nLESegmentAIMattingLJJJIL.LJIIJ(StringBuilderCache.release(sb));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1378370lrc
    public final void LJI(String materialId, boolean z) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        String extra;
        NLESegmentSticker nLESegmentStickerLIZ;
        NLEStyStickerAnim nLEStyStickerAnimLIZIZ;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        NLEModel model = getModel();
        if (model == null) {
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = model.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.STICKER) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NLETrack nLETrack = (NLETrack) it2.next();
                if (nLETrack != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ()) != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        NLETrackSlot next2 = it3.next();
                        if (next2 != null && (nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL()) != null) {
                            extra = nLESegmentLJJLIIIJILLIZJL.getExtra("material_id");
                        } else {
                            extra = null;
                        }
                        if (Intrinsics.areEqual(extra, materialId) && (nLESegmentStickerLIZ = NLESegmentSticker.LIZ(next2.LJJLIIIJILLIZJL())) != null && (nLEStyStickerAnimLIZIZ = nLESegmentStickerLIZ.LIZIZ()) != null) {
                            nLEStyStickerAnimLIZIZ.setEnable(z);
                        }
                    }
                }
            }
        }
        this.LIZ.LJLJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
    @Override // X.InterfaceC1378370lrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r21, android.graphics.RectF r22) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1096760eXP.LIZIZ(java.lang.String, android.graphics.RectF):void");
    }

    @Override // X.InterfaceC1378190lrK
    public final int LJIL(int i, final boolean z, final C1096780eXR c1096780eXR) {
        return this.LIZ.LLIZLLLIL(i, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, new InterfaceC730860Sev() { // from class: X.0eXQ
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i2) {
                InterfaceC1096810eXU interfaceC1096810eXU = c1096780eXR;
                if (interfaceC1096810eXU != null) {
                    interfaceC1096810eXU.LIZ(i2);
                }
                if (i2 == 0 && z) {
                    C1096760eXP c1096760eXP = this;
                    if (c1096760eXP.LIZIZ) {
                        c1096760eXP.play();
                        return;
                    }
                }
                this.pause();
            }
        });
    }

    @Override // X.InterfaceC1378190lrK
    public final Integer LJIJJ(int[] timeStamps, int i, int i2, final C1378330lrY listener) {
        Intrinsics.checkNotNullParameter(timeStamps, "timeStamps");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return Integer.valueOf(this.LIZ.LJLJJL(timeStamps, i, i2, VEEditor.GET_FRAMES_FLAGS.GET_FRAMES_MODE_NORMAL, new InterfaceC730850Seu() { // from class: X.0eXS
            @Override // X.InterfaceC730850Seu
            public final int LIZ(byte[] bArr, int i3, int i4, int i5, float f) {
                listener.LIZ(bArr, i3, i4, i5);
                return 0;
            }
        }));
    }
}
