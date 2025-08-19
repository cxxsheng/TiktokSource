package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPreMvp;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.InfoStickerFetcher;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifOpenAbilityEnable;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifSaveLocalBlacklist;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.ToolsCompileImageHeifSaveLocalEnable;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishVideoOutputSizeProcessor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYY extends InfiniBaseNLECompiler {
    public final InfiniPackData LJIILIIL;
    public final CreationData LJIILJJIL;
    public final boolean LJIILL;
    public final C749440TLf LJIILLIIL;

    public final boolean LJIILLIIL() {
        if (!this.LJIILL || !((Boolean) ToolsCompileImageHeifSaveLocalEnable.LIZ.getValue()).booleanValue()) {
            return false;
        }
        ArrayList<String> arrayList = ToolsCompileImageHeifSaveLocalBlacklist.LIZ;
        String strLIZIZ = C0TMK.LIZIZ(this.LJIILJJIL);
        if (strLIZIZ == null || ((List) ToolsCompileImageHeifSaveLocalBlacklist.LIZIZ.getValue()).contains(strLIZIZ)) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() {
        InfoStickerModel infoStickerModel = this.LJIILIIL.getStickerData().getInfoStickerModel();
        HashMap<String, StickerItemModel> mapLJJIIJ = C2268221DjV.LIZ().LJIIZILJ().LJJIIJ();
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            mapLJJIIJ.clear();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel.isSubtitle() || stickerItemModel.isSubtitleRule()) {
                    mapLJJIIJ.put(stickerItemModel.uuid, stickerItemModel);
                }
            }
        }
        InfoStickerModel infoStickerModel2 = this.LJIILIIL.getStickerData().getInfoStickerModel();
        if (infoStickerModel2 != null) {
            ((C1114560f07) this.LJFF.LIZJ()).LJIJJ(new C727830Sa2(new WeakReference(C2317371Fga.LIZ), infoStickerModel2, C2268221DjV.LIZ().LJIIZILJ().LJJIIJ()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0118  */
    @kotlin.Deprecated(message = "Use InfiniPackRemuxHelper#shouldRecode Instead")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL() {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TYY.LJIILL():boolean");
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final void LJFF(C756310Tes nleEditor) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        InfiniPackSyntheticData syntheticData = this.LJIILIIL.getSyntheticData();
        boolean z3 = false;
        if (syntheticData.getExportSizeType() == 0 && !syntheticData.getUseCanvasSize()) {
            z = true;
        } else {
            z = false;
        }
        if (syntheticData.getExportSizeType() != 0 && syntheticData.getExportSizeType() != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            float canvasHeightOnSurface = syntheticData.getCanvasHeightOnSurface() / syntheticData.getOriginalHeightOnSurface();
            Iterator<BaseStickerParams> it = new InfoStickerFetcher().LIZJ(LJIIJ()).iterator();
            while (it.hasNext()) {
                BaseStickerParams next = it.next();
                NLETrackSlot slot = next.getSlot();
                if (slot != null) {
                    slot.LJJIZ(C713950Rsk.LIZIZ(((next.getY() - 0.5f) * canvasHeightOnSurface) + 0.5f));
                    slot.LJJIJIIJI(slot.LJII() * canvasHeightOnSurface);
                    z3 = true;
                }
            }
            if (z3) {
                nleEditor.LIZJ();
                nleEditor.LJFF();
            }
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[InfiniPackSaveLocalCompiler.kt adjustPositionByCanvasRatio], sticker compiler, nleModel=" + LJIIJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0384  */
    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings LJIIIZ(java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TYY.LJIIIZ(java.lang.String):com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler, X.C0TXW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r16, final com.bytedance.ies.nle.editor_jni.INLEListenerCompile r17) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TYY.LIZ(java.lang.String, com.bytedance.ies.nle.editor_jni.INLEListenerCompile):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0TYY(String creationId, InfiniPackData packData, CreationData creationData, boolean z, boolean z2, int i) {
        Object next;
        boolean zBooleanValue = z2;
        boolean z3 = (i & 8) != 0 ? false : z;
        zBooleanValue = (i & 16) != 0 ? ((Boolean) ToolsCompileImageHeifOpenAbilityEnable.LIZ.getValue()).booleanValue() : zBooleanValue;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String uuid = packData.getUuid();
        String nleString = packData.getNleString();
        Intrinsics.checkNotNull(nleString);
        super(creationId, uuid, nleString, z3, creationData.getEditorData().getPackData(), 64);
        this.LJIILIIL = packData;
        this.LJIILJJIL = creationData;
        this.LJIILL = zBooleanValue;
        if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = LJIIJ().LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next2 = it.next();
                if (true ^ next2.LJJLIIIJ()) {
                    arrayList.add(next2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
            }
            Iterator it3 = arrayList2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (((NLETrackSlot) next).LJJLIIIJL() != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrackSlot nLETrackSlot = (NLETrackSlot) next;
            if (nLETrackSlot != null) {
                nLETrackSlot.LJJIII(-2L);
                NLEPreMvp nLEPreMvpLJJLIIIJL = nLETrackSlot.LJJLIIIJL();
                if (nLEPreMvpLJJLIIIJL != null) {
                    nLEPreMvpLJJLIIIJL.LJJIII(-2L);
                }
                try {
                    NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()).setTimeClipEnd(-2L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.com27.inf119", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LIZJ();
            LJFF();
        }
        this.LJIILLIIL = new C749440TLf(this.LJIILJJIL, this.LJIILIIL, new InterfaceC749450TLg() { // from class: X.0TYt
            @Override // X.InterfaceC749450TLg
            public final int[] LIZIZ() {
                C0TYY c0tyy = this.LIZ;
                return new InfiniPublishVideoOutputSizeProcessor(c0tyy.LJIILJJIL, c0tyy.LJIILIIL).LIZ();
            }
        });
    }
}
