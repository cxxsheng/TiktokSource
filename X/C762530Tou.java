package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.CutSameConsumer;
import com.bytedance.ies.nle.editor_jni.CutSameJNI;
import com.bytedance.ies.nle.editor_jni.NLEAutoFillFrame;
import com.bytedance.ies.nle.editor_jni.NLEFTemplateDynamicSlotCutter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.services.composer.editor.MvThemeComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762530Tou {
    public final PackComposer LIZ;
    public NLEModel LIZIZ;

    public final SmartVideoModel LIZ() {
        MvThemeCreationData mvThemeCreationData;
        SmartVideoModel smartVideoModel;
        MvThemeComposer mvThemeComposer = this.LIZ.getMvThemeComposer();
        if (mvThemeComposer == null || (mvThemeCreationData = mvThemeComposer.getMvThemeCreationData()) == null || (smartVideoModel = mvThemeCreationData.smartVideoModel()) == null) {
            return new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
        }
        return smartVideoModel;
    }

    public C762530Tou(PackComposer composer) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        this.LIZ = composer;
    }

    public final void LIZIZ(boolean z, final CutSource cutSource, String str, final ArrayList<MediaItem> arrayList, final ArrayList<TextItem> arrayList2) {
        NLEModel nLEModel = null;
        if (z) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C433190Gry c433190Gry = C433190Gry.LIZIZ;
            C1G59.LIZLLL(c433190Gry, "VEVideoEditorCutSameImpl_", "prepareByNLETemplateSource start");
            final Context contextLIZIZ = C765500Tth.LIZIZ();
            NLETemplateSource nLETemplateSource = new NLETemplateSource(contextLIZIZ, cutSource, str, 8);
            nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(contextLIZIZ, null)));
            nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(contextLIZIZ));
            nLETemplateSource.LIZ(new C762270ToU() { // from class: X.0eYX
                @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onSuccess(NLETemplateModel nLETemplateModel) {
                    C762530Tou c762530Tou = this;
                    if (nLETemplateModel != null) {
                        c762530Tou.LIZIZ = nLETemplateModel;
                        ArrayList<NLETrack> arrayListLJJLIIIJL = nLETemplateModel.LJJLIIIJL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                        while (it.hasNext()) {
                            NLETrack next = it.next();
                            Intrinsics.checkNotNull(next);
                            C712030Rpe.LJJI(next);
                        }
                        List<SVMediaItem> svSelectedTemplateMediaItemList = this.LIZ().getSvSelectedTemplateMediaItemList();
                        ArrayList<NLETrackSlot> arrayListLJLIIIL = nLETemplateModel.LJLIIIL();
                        if (arrayListLJLIIIL != null) {
                            Iterator<NLETrackSlot> it2 = arrayListLJLIIIL.iterator();
                            while (it2.hasNext()) {
                                NLETrackSlot next2 = it2.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                                String strLJIILL = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL);
                                for (SVMediaItem sVMediaItem : svSelectedTemplateMediaItemList) {
                                    if (Intrinsics.areEqual(sVMediaItem.getMaterialId(), strLJIILL) && Intrinsics.areEqual(sVMediaItem.getGamePlayAlgorithm(), "optical_flow")) {
                                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) next2.LJJLIIIJILLIZJL());
                                        if (nLESegmentVideoDynamicCast != null) {
                                            nLESegmentVideoDynamicCast.clearCurveSpeedPoint();
                                            nLESegmentVideoDynamicCast.setSpeed(1.0f);
                                            nLESegmentVideoDynamicCast.setTimeClipStart(0L);
                                            nLESegmentVideoDynamicCast.setTimeClipEnd(nLESegmentVideoDynamicCast.getTimeClipStart() + nLESegmentVideoDynamicCast.getAVFile().getDuration());
                                        }
                                        long j = 1000;
                                        sVMediaItem.setTargetStartTime(next2.LJIIJJI() / j);
                                        sVMediaItem.setDuration(next2.getDuration() / j);
                                        next2.LJJZZI(new NLEAutoFillFrame());
                                    }
                                }
                            }
                        }
                        C1G59.LIZLLL(C433190Gry.LIZIZ, "VEVideoEditorCutSameImpl_", "prepare success");
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
                @Override // X.C762270ToU, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
                public final void onPreSuccess(NLETemplateModel nLETemplateModel) throws NoSuchAlgorithmException {
                    MvThemeCreationData mvThemeCreationData;
                    CutSameEditData mvCutSameData;
                    ArrayList arrayListEmptyList;
                    ArrayList arrayList3;
                    ArrayList<NLETrackSlot> arrayListLJLIIIL;
                    Object next;
                    if (nLETemplateModel != null) {
                        C1095240eUx.LIZJ(nLETemplateModel, contextLIZIZ, arrayList);
                        C1095240eUx.LIZLLL(nLETemplateModel, arrayList2);
                    }
                    MvThemeComposer mvThemeComposer = this.LIZ.getMvThemeComposer();
                    if (mvThemeComposer != null && (mvThemeCreationData = mvThemeComposer.getMvThemeCreationData()) != null && (mvCutSameData = mvThemeCreationData.getMvCutSameData()) != null && mvCutSameData.isDynamicSlot()) {
                        C762530Tou c762530Tou = this;
                        ArrayList<MediaItem> arrayList4 = arrayList;
                        c762530Tou.getClass();
                        if (nLETemplateModel == null) {
                            arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList<NLETrackSlot> arrayListLJLIIIL2 = nLETemplateModel.LJLIIIL();
                            Intrinsics.checkNotNull(arrayListLJLIIIL2);
                            Iterator<NLETrackSlot> it = arrayListLJLIIIL2.iterator();
                            while (it.hasNext()) {
                                NLETrackSlot next2 = it.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL, "getMainSegment(...)");
                                String strLJIILL = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL);
                                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                                    Iterator<MediaItem> it2 = arrayList4.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            MediaItem next3 = it2.next();
                                            if (next3.l.length() > 0 && Intrinsics.areEqual(next3.a, strLJIILL)) {
                                                String uuid = next2.getUUID();
                                                uuid.toString();
                                                arrayList5.add(uuid);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getFilliingSlotIDs[] ");
                            sb.append(arrayList5);
                            C1G59.LJIILJJIL(c433190Gry2, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb));
                            arrayListEmptyList = arrayList5;
                        }
                        ArrayList arrayList6 = new ArrayList(arrayListEmptyList);
                        C762530Tou c762530Tou2 = this;
                        String str2 = cutSource.a;
                        int size = arrayListEmptyList.size();
                        c762530Tou2.getClass();
                        String strLIZ = TemplateFilesManager.LIZ(str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(TemplateFilesManager.LIZIZ(C765500Tth.LIZIZ(), TemplateFilesManager.Directory.TEMPLATE_CACHE));
                        sb2.append('/');
                        sb2.append(strLIZ);
                        sb2.append("/Flexslots.json");
                        String strRelease = StringBuilderCache.release(sb2);
                        FileUtils fileUtils = FileUtils.LIZ;
                        Context contextLIZIZ2 = C765500Tth.LIZIZ();
                        fileUtils.getClass();
                        if (FileUtils.LJFF(contextLIZIZ2, strRelease)) {
                            arrayList3 = NLETemplateJNI.NLEFTemplateDynamicSlotCutter_fetchRecommendSlotDuratioinsFromLab(FileUtils.LJIIIIZZ(strRelease), size);
                            Intrinsics.checkNotNullExpressionValue(arrayList3, "fetchRecommendSlotDuratioinsFromLab(...)");
                        } else {
                            arrayList3 = new ArrayList();
                        }
                        NLEFTemplateDynamicSlotCutter.LIZ(arrayList6, arrayList3, nLETemplateModel);
                        C762530Tou c762530Tou3 = this;
                        c762530Tou3.getClass();
                        if (nLETemplateModel != null && (arrayListLJLIIIL = nLETemplateModel.LJLIIIL()) != null) {
                            List<SVMediaItem> svSelectedTemplateMediaItemList = c762530Tou3.LIZ().getSvSelectedTemplateMediaItemList();
                            Iterator<NLETrackSlot> it3 = arrayListLJLIIIL.iterator();
                            while (it3.hasNext()) {
                                NLETrackSlot next4 = it3.next();
                                NLESegment nLESegmentLJJLIIIJILLIZJL2 = next4.LJJLIIIJILLIZJL();
                                Intrinsics.checkNotNullExpressionValue(nLESegmentLJJLIIIJILLIZJL2, "getMainSegment(...)");
                                String strLJIILL2 = C712030Rpe.LJIILL(nLESegmentLJJLIIIJILLIZJL2);
                                Iterator it4 = svSelectedTemplateMediaItemList.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        SVMediaItem sVMediaItem = (SVMediaItem) next;
                                        String source = sVMediaItem.getSource();
                                        if (source != null && source.length() != 0 && Intrinsics.areEqual(sVMediaItem.getMaterialId(), strLJIILL2)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                SVMediaItem sVMediaItem2 = (SVMediaItem) next;
                                if (sVMediaItem2 != null) {
                                    long j = 1000;
                                    sVMediaItem2.setTargetStartTime(next4.LJIIJJI() / j);
                                    sVMediaItem2.setDuration(next4.getDuration() / j);
                                }
                            }
                        }
                    }
                }

                @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
                public final void onError(int i, String str2) {
                    C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepare error,code = ");
                    sb.append(i);
                    sb.append(", message = ");
                    sb.append(str2);
                    C1G59.LJII(c433190Gry2, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb));
                }
            });
            C1G59.LIZLLL(c433190Gry, "VEVideoEditorCutSameImpl_", "prepare start");
            nLETemplateSource.LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareByNLETemplateSource end: cost = ");
            sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
            sb.append("ms");
            C1G59.LIZLLL(c433190Gry, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb));
            return;
        }
        Context contextLIZIZ2 = C765500Tth.LIZIZ();
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(635);
        Intrinsics.checkNotNullParameter(aFLambdaS348S0000000_50, "<set-?>");
        EffectManagerSingleton.LIZIZ = aFLambdaS348S0000000_50;
        TemplateSource templateSource = new TemplateSource(contextLIZIZ2, cutSource, null, str);
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        C433190Gry c433190Gry2 = C433190Gry.LIZIZ;
        C1G59.LIZLLL(c433190Gry2, "VEVideoEditorCutSameImpl_", "downloadLvTemplateModel start");
        templateSource.LLJJJJJIL(new C1787100wUr(new C1787160wUx(contextLIZIZ2, null)));
        long jUptimeMillis3 = SystemClock.uptimeMillis();
        TemplateSource.nativePrepare(templateSource.c, 1);
        templateSource.LLJJJJ(jUptimeMillis3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("downloadLvTemplateModel end: cost = ");
        sb2.append(SystemClock.uptimeMillis() - jUptimeMillis2);
        sb2.append("ms");
        C1G59.LIZLLL(c433190Gry2, "VEVideoEditorCutSameImpl_", StringBuilderCache.release(sb2));
        List<VideoSegment> listLLJJIJIIJIL = templateSource.LLJJIJIIJIL();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
        templateSource.LLJJLIIIJLLLLLLLZ(C1113650eye.LIZ(listLLJJIJIIJIL, arrayList));
        templateSource.LLJJL(C1113650eye.LIZIZ(arrayList2));
        NLEModel nLEModel2 = this.LIZIZ;
        if (nLEModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel2 = null;
        }
        CutSameConsumer.LIZ(nLEModel2, templateSource.LLJJIII());
        NLEModel nLEModel3 = this.LIZIZ;
        if (nLEModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
        } else {
            nLEModel = nLEModel3;
        }
        nLEModel.LJJLIIJ(CutSameJNI.CutSameConsumer_getRatio(C1389630m9m.LIZ(templateSource.LLJJIII())));
    }
}
