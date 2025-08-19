package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLERenderSetting;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorViewModel;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721230SAs {
    public static Bitmap LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static C709180Rl3 LJII;
    public static C714120Rt1 LJIIIIZZ;
    public static String LJIIIZ;
    public static boolean LJIIL;
    public static PreviewRenderInfo LJIILL;
    public static NLERenderSetting LJIILLIIL;
    public static boolean LJIJ;
    public static final List<InfiniClipOriginalData> LJIIJ = new ArrayList();
    public static final List<InfiniClipOriginalData> LJIIJJI = new ArrayList();
    public static String LJIILIIL = "";
    public static String LJIILJJIL = "";
    public static final Map<String, ClipComposer> LJIIZILJ = new LinkedHashMap();

    static {
        new ArrayList();
        LJIJ = true;
    }

    public static long LJIIIIZZ(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel.canvasSupportCut() && !videoPublishEditModel.canvasCanExceedMaxCutTime()) {
            return videoPublishEditModel.getCanvasCutSuggestTime();
        }
        return 3600000L;
    }

    public static List LIZIZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList arrayList = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C721520SBv.LJIILIIL(nLETrack)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                if (next2.hasExtra("slot_extra_music_id")) {
                    String extra = next2.getExtra("slot_extra_music_id");
                    Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                    arrayList.add(extra);
                }
            }
        }
        return C722850SGy.LIZJ(arrayList);
    }

    public static void LIZ(NLETrackSlot nLETrackSlot, List list) {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.lastOrNull(list);
        if (nLETrackSlot2 != null && nLETrackSlot != null && (nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL()) != null) {
            long j = 2;
            if (nLESegmentTransitionLJJJLL.LIZLLL() > nLETrackSlot2.getDuration() / j) {
                nLESegmentTransitionLJJJLL.LJI(nLETrackSlot2.getDuration() / j);
            }
            nLETrackSlot2.LJJZZIII(nLESegmentTransitionLJJJLL);
        }
    }

    public static boolean LJ(NLETrackSlot nLETrackSlot, List list) {
        String strLJ;
        NLEResourceNode resource;
        NLEResourceNode resource2;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            return true;
        }
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) ((NLETrackSlot) arrayList.get(0)).LJJLIIIJILLIZJL());
        String strLJ2 = null;
        if (nLESegmentVideoDynamicCast != null && (resource2 = nLESegmentVideoDynamicCast.getResource()) != null) {
            strLJ = resource2.LJ();
        } else {
            strLJ = null;
        }
        NLESegmentVideo nLESegmentVideoDynamicCast2 = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (nLESegmentVideoDynamicCast2 != null && (resource = nLESegmentVideoDynamicCast2.getResource()) != null) {
            strLJ2 = resource.LJ();
        }
        return !TextUtils.equals(strLJ, strLJ2);
    }

    public static List LIZLLL(NLEModel nLEModel, NLEModel nLEModel2, int i) {
        ArrayList arrayList = new ArrayList();
        List<NLETrackSlot> listSubList = nLEModel.LJJJLL().LJJLIIJ().subList(i, Math.max((nLEModel.LJJJLL().LJJLIIIJLLLLLLLZ().size() - nLEModel2.LJJJLL().LJJLIIIJLLLLLLLZ().size()) + 1, 1) + i);
        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
        arrayList.addAll(listSubList);
        return arrayList;
    }

    public static List LIZJ(NLETrackSlot nLETrackSlot, NLEModel nLEModel, List list) {
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        if (nLETrackSlot == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        long jLJIIJJI = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.first(list)).LJIIJJI();
        long jLIZIZ = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last(list)).LIZIZ();
        ArrayList arrayList = new ArrayList();
        NLETrack nLETrackLIZ = C721260SAv.LIZ(nLEModel);
        if (nLETrackLIZ != null && (arrayListLJJLIIJ = nLETrackLIZ.LJJLIIJ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                if (next.LJIIJJI() >= jLJIIJJI && next.LIZIZ() <= jLIZIZ) {
                    Intrinsics.checkNotNull(next);
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public static void LJII(NLEModel nleModel, InterfaceC744940T3x publishEditModel, EditMusicViewModel mEditMusicViewModel, InterfaceC716890RxU musicController) {
        AVMusic aVMusic;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(mEditMusicViewModel, "mEditMusicViewModel");
        Intrinsics.checkNotNullParameter(musicController, "musicController");
        List<NLETrack> listLJFF = C721520SBv.LJFF(nleModel);
        if (listLJFF != null && !listLJFF.isEmpty()) {
            if (listLJFF.size() == 1 && !Intrinsics.areEqual(C712030Rpe.LIZ(listLJFF.get(0)), "EDITOR_MUSIC")) {
                publishEditModel.Vq().setShowAudioEditTip(false);
                return;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((NLETimeSpaceNode) it.next()).LIZJ()));
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    if (iIntValue < iIntValue2) {
                        iIntValue = iIntValue2;
                    }
                }
                for (NLETrack nLETrack : listLJFF) {
                    if (nLETrack.LIZJ() == iIntValue) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack.LJJLIIJ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.lastOrNull((List) arrayListLJJLIIJ);
                        if (nLETrackSlot != null) {
                            String strLJI = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL()).getResource().LJI();
                            Intrinsics.checkNotNull(strLJI);
                            if (strLJI.length() == 0 && ((aVMusic = C701690RXo.LJ().LIZ) == null || (strLJI = aVMusic.musicName) == null)) {
                                strLJI = "无";
                            }
                            publishEditModel.Vq().setShowAudioEditTip(true);
                            publishEditModel.Vq().setAudioEditTipTitle(strLJI);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            throw new NoSuchElementException();
        }
        publishEditModel.Vq().setShowAudioEditTip(false);
        mEditMusicViewModel.RT0(null);
        musicController.g6();
        C701690RXo.LJ().LJI(null, false);
        publishEditModel.tn();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(final FragmentActivity activity, final C712410RqG editorPro, final InterfaceC744940T3x publishEditModel, final FrameLayout.LayoutParams param, final int i, final int i2) {
        final PreviewRenderInfo previewRenderInfo = null;
        Object[] objArr = 0;
        final boolean z = true;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!activity.isFinishing()) {
            AdvancedEditorViewModel.Companion.getClass();
            AdvancedEditorViewModel advancedEditorViewModelLIZ = C721250SAu.LIZ(activity);
            if (advancedEditorViewModelLIZ.isShowState()) {
                C721270SAw.LIZJ("AdvancedEditorActivity is already showing.");
                return;
            }
            LJIILL = null;
            advancedEditorViewModelLIZ.setShownState(true);
            if (!publishEditModel.tf()) {
                LJIIIZ = publishEditModel.getNleData();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("restoreNleData = ");
                sb.append(LJIIIZ);
                C721270SAw.LIZLLL("AdvancedEditorHelper", StringBuilderCache.release(sb));
            }
            INLEPlayer iNLEPlayerLJIIIIZZ = editorPro.LIZIZ.LJIIIIZZ();
            NLESeekFlag nLESeekFlag = NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek;
            final Object[] objArr2 = objArr == true ? 1 : 0;
            int iR0 = iNLEPlayerLJIIIIZZ.R0(0L, nLESeekFlag, new INLEListenerSeek() { // from class: X.0SAt
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i3) {
                    C721270SAw.LIZIZ("AdvancedEditorHelper", "showAdvancedEditPage->seekDone");
                    C712410RqG c712410RqG = editorPro;
                    FragmentActivity fragmentActivity = activity;
                    InterfaceC744940T3x interfaceC744940T3x = publishEditModel;
                    C721230SAs.LJFF(i, i2, param, fragmentActivity, c712410RqG, interfaceC744940T3x, previewRenderInfo, objArr2, z);
                }
            });
            if (iR0 == 0) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showAdvancedEditPage->seek error, seekResult = ");
            sb2.append(iR0);
            C721270SAw.LIZLLL("AdvancedEditorHelper", StringBuilderCache.release(sb2));
            LJFF(i, i2, param, activity, editorPro, publishEditModel, null, null, true);
        }
    }

    public static void LJFF(final int i, final int i2, final FrameLayout.LayoutParams layoutParams, final FragmentActivity fragmentActivity, final C712410RqG c712410RqG, final InterfaceC744940T3x interfaceC744940T3x, final PreviewRenderInfo previewRenderInfo, final Integer num, final boolean z) {
        c712410RqG.LIZIZ.LJIIIIZZ().pause();
        final INLEMediaRuntime iNLEMediaRuntimeLJI = c712410RqG.LIZIZ.LJI();
        LIZ = iNLEMediaRuntimeLJI.LJJI();
        C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.davinci.AdvancedEditorHelper$preEnterAdvancedEditActivity$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:162:0x04d0  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 1234
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.davinci.AdvancedEditorHelper$preEnterAdvancedEditActivity$1.invoke():java.lang.Object");
            }
        });
    }
}
