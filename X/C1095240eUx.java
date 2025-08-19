package X;

import android.content.Context;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentTextTemplate;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETextTemplateClip;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095240eUx {
    public static final ArrayList<TextItem> LIZIZ(NLETemplateModel nLETemplateModel) {
        Intrinsics.checkNotNullParameter(nLETemplateModel, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrackSlot> nleSlots = nLETemplateModel.LJLIIL();
        Intrinsics.checkNotNullExpressionValue(nleSlots, "nleSlots");
        Iterator<NLETrackSlot> it = nleSlots.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(next.LJJLIIIJILLIZJL());
            int i = 1000;
            if (nLESegmentTextStickerLJIIIZ == null) {
                if (NLESegmentTextTemplate.LIZJ(next.LJJLIIIJILLIZJL()) != null) {
                    ArrayList<NLETextTemplateClip> textClips = nLETemplateModel.LJJZZIII(next);
                    Intrinsics.checkNotNullExpressionValue(textClips, "textClips");
                    Iterator<NLETextTemplateClip> it2 = textClips.iterator();
                    while (it2.hasNext()) {
                        NLETextTemplateClip next2 = it2.next();
                        long duration = next.getDuration();
                        String extra = next2.getExtra("material_id");
                        Intrinsics.checkNotNullExpressionValue(extra, "textClip.getExtra(MATERIAL_ID)");
                        double dLJIIIZ = next.LJIIIZ();
                        long jLJIIJJI = next.LJIIJJI() / i;
                        String strLIZIZ = next2.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        TextItem textItem = new TextItem(duration, true, extra, dLJIIIZ, jLJIIJJI, strLIZIZ);
                        C1113830eyw.LIZ("NLETemplateUtils", Intrinsics.stringPlus("createTextItems ", textItem));
                        arrayList.add(textItem);
                        i = 1000;
                    }
                }
            } else {
                long duration2 = next.getDuration();
                String extra2 = nLESegmentTextStickerLJIIIZ.getExtra("material_id");
                Intrinsics.checkNotNullExpressionValue(extra2, "nleSegmentText.getExtra(MATERIAL_ID)");
                double dLJIIIZ2 = next.LJIIIZ();
                long jLJIIJJI2 = next.LJIIJJI() / 1000;
                String strLJIIJ = nLESegmentTextStickerLJIIIZ.LJIIJ();
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "nleSegmentText.content");
                TextItem textItem2 = new TextItem(duration2, true, extra2, dLJIIIZ2, jLJIIJJI2, strLJIIJ);
                C1113830eyw.LIZ("NLETemplateUtils", Intrinsics.stringPlus("createTextItems ", textItem2));
                arrayList.add(textItem2);
            }
        }
        return new ArrayList<>(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem> LIZ(com.bytedance.ies.nle.editor_jni.NLETemplateModel r38) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1095240eUx.LIZ(com.bytedance.ies.nle.editor_jni.NLETemplateModel):java.util.ArrayList");
    }

    public static final void LIZLLL(NLETemplateModel nLETemplateModel, ArrayList<TextItem> arrayList) {
        TextItem next;
        TextItem next2;
        Intrinsics.checkNotNullParameter(nLETemplateModel, "<this>");
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<NLETrackSlot> nleSlots = nLETemplateModel.LJLIIL();
            Intrinsics.checkNotNullExpressionValue(nleSlots, "nleSlots");
            Iterator<NLETrackSlot> it = nleSlots.iterator();
            while (it.hasNext()) {
                NLETrackSlot next3 = it.next();
                NLESegmentTextSticker nLESegmentTextStickerLJIIIZ = NLESegmentTextSticker.LJIIIZ(next3.LJJLIIIJILLIZJL());
                if (nLESegmentTextStickerLJIIIZ != null) {
                    Iterator<TextItem> it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (Intrinsics.areEqual(next2.getMaterialId(), nLESegmentTextStickerLJIIIZ.getExtra("material_id"))) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    TextItem textItem = next2;
                    if (textItem != null) {
                        nLESegmentTextStickerLJIIIZ.LJIIL(textItem.getText());
                        next3.LJJIJIL((float) textItem.getRotation());
                        next3.LJJIJLIJ(textItem.getTargetStartTime() * 1000);
                        C1113830eyw.LIZ("NLETemplateUtils", Intrinsics.stringPlus("insertTextItems[] success: segmentText = ", nLESegmentTextStickerLJIIIZ));
                    }
                }
                if (NLESegmentTextTemplate.LIZJ(next3.LJJLIIIJILLIZJL()) != null) {
                    ArrayList<NLETextTemplateClip> textClips = nLETemplateModel.LJJZZIII(next3);
                    Intrinsics.checkNotNullExpressionValue(textClips, "textClips");
                    Iterator<NLETextTemplateClip> it3 = textClips.iterator();
                    while (it3.hasNext()) {
                        NLETextTemplateClip next4 = it3.next();
                        Iterator<TextItem> it4 = arrayList.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next = it4.next();
                                if (Intrinsics.areEqual(next.getMaterialId(), next4.getExtra("material_id"))) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        TextItem textItem2 = next;
                        if (textItem2 != null) {
                            next4.LJ(textItem2.getText());
                            C1113830eyw.LIZ("NLETemplateUtils", Intrinsics.stringPlus("insertTextItems[] success: textClip = ", next4));
                        }
                    }
                }
            }
        }
    }

    public static final void LJ(NLETemplateModel nLETemplateModel, Context context, MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(nLETemplateModel, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        C1113830eyw.LIZ("NLETemplateUtils", Intrinsics.stringPlus("updateMediaItem: ", mediaItem));
        LIZJ(nLETemplateModel, context, CollectionsKt__CollectionsKt.arrayListOf(mediaItem));
    }

    public static final void LIZJ(NLETemplateModel nLETemplateModel, Context context, ArrayList<MediaItem> arrayList) {
        boolean z;
        MediaItem next;
        NLEResType nLEResType;
        Intrinsics.checkNotNullParameter(nLETemplateModel, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<NLETrackSlot> nleSlots = nLETemplateModel.LJLIIIL();
            Intrinsics.checkNotNullExpressionValue(nleSlots, "nleSlots");
            Iterator<NLETrackSlot> it = nleSlots.iterator();
            while (it.hasNext()) {
                NLETrackSlot next2 = it.next();
                String extra = next2.LJJLIIIJILLIZJL().getExtra("material_id");
                if (extra != null && extra.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1113830eyw.LIZIZ("NLETemplateUtils", Intrinsics.stringPlus("materialId == null, slot = ", next2));
                } else {
                    Iterator<MediaItem> it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(next.a, extra)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    MediaItem mediaItem = next;
                    if (mediaItem != null) {
                        long j = 1000;
                        next2.LJJIJLIJ(mediaItem.b * j);
                        next2.LJJIIZI(false);
                        next2.LJJIJ(false);
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            if (mediaItem.f) {
                                nLESegmentVideoDynamicCast.getResource().LJIILJJIL(mediaItem.q);
                                nLESegmentVideoDynamicCast.getReversedAVFile().LJIILJJIL(mediaItem.l);
                            } else {
                                nLESegmentVideoDynamicCast.getResource().LJIILJJIL(mediaItem.l);
                            }
                            if (Intrinsics.areEqual(mediaItem.p, UGCMonitor.TYPE_VIDEO)) {
                                nLESegmentVideoDynamicCast.getResource().LJIIJJI(MediaUtil.LIZ.LIZ(context, mediaItem.l).LJ * 1000);
                            }
                            ItemCrop itemCropLIZIZ = C1094960eUV.LIZIZ(context, mediaItem.o, mediaItem.d, mediaItem.l, mediaItem.i, mediaItem.j);
                            NLEResourceNode resource = nLESegmentVideoDynamicCast.getResource();
                            String str = mediaItem.p;
                            if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO) && Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
                                nLEResType = NLEResType.IMAGE;
                            } else {
                                nLEResType = NLEResType.VIDEO;
                            }
                            resource.LJIJ(nLEResType);
                            nLESegmentVideoDynamicCast.setClip(C1094960eUV.LIZLLL(itemCropLIZIZ));
                            nLESegmentVideoDynamicCast.setCrop(C1094960eUV.LJ(itemCropLIZIZ));
                            nLESegmentVideoDynamicCast.setTimeClipStart(0L);
                            long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
                            long j2 = mediaItem.k;
                            Long.signum(j2);
                            nLESegmentVideoDynamicCast.setTimeClipEnd(timeClipStart + (j2 * j));
                            nLESegmentVideoDynamicCast.setVolume(mediaItem.s);
                        }
                        C1113830eyw.LIZ("NLETemplateUtils", Intrinsics.stringPlus("insertMediaItems[] success:  NLETrackSlot = ", next2));
                    }
                }
            }
        }
    }
}
