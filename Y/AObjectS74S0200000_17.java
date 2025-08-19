package Y;

import X.C0QRY;
import X.C0S24;
import X.C0SLF;
import X.C0SPE;
import X.C0SPW;
import X.C0SU7;
import X.C0T0B;
import X.C1367710laQ;
import X.C2200071Aws;
import X.C713010RrE;
import X.C715150Rug;
import X.C716550Rww;
import X.C721190SAo;
import X.C721520SBv;
import X.C722920SHf;
import X.C723090SHw;
import X.C724460SNd;
import X.C724470SNe;
import X.InterfaceC733950Sju;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.social.camera.text.flow.SocialTextPublishItemController;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.utils.DraftVideoPlayerController;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponentV2;
import com.ss.android.ugc.aweme.tools.infini.sticker.delegate.InfiniLyricStickerDependenciesDelegate;
import com.ss.android.ugc.gamora.editor.preview.AwemeEditPreviewComponent;
import com.ss.ugc.android.editor.bottom.DefaultBottomPanel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AObjectS74S0200000_17 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
        }
    }

    public static final void onChanged$12(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        ((Observer) aObjectS74S0200000_17.l0).onChanged(obj);
        ((LiveData) aObjectS74S0200000_17.l1).removeObserver(aObjectS74S0200000_17);
    }

    public static final void onChanged$9(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        C713010RrE c713010RrE = (C713010RrE) obj;
        VEVideoEditor vEVideoEditorSA = ((AwemeEditPreviewComponent) aObjectS74S0200000_17.l0).sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LIZLLL(c713010RrE);
        }
    }

    public static final void onChanged$10(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        C713010RrE c713010RrE = (C713010RrE) obj;
        VEVideoEditor vEVideoEditorSA = ((AwemeEditPreviewComponent) aObjectS74S0200000_17.l0).sA();
        if (vEVideoEditorSA != null) {
            ((VEPreviewParams) aObjectS74S0200000_17.l1).getAutoEnhanceParams();
            vEVideoEditorSA.LIZLLL(c713010RrE);
        }
    }

    public static final void onChanged$11(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        FilterBean filterBean;
        C0S24 c0s24 = (C0S24) obj;
        if (c0s24 != null && (filterBean = c0s24.LIZIZ) != DataFunctionsKt.LIZIZ.getValue()) {
            C1367710laQ c1367710laQ = (C1367710laQ) aObjectS74S0200000_17.l0;
            boolean z = c0s24.LJ;
            c1367710laQ.LJI = filterBean;
            c1367710laQ.LIZIZ.IJ0(filterBean, true, z, true);
            ((Function1) aObjectS74S0200000_17.l1).invoke(filterBean);
            ((C1367710laQ) aObjectS74S0200000_17.l0).LIZLLL.removeObserver(aObjectS74S0200000_17);
        }
    }

    public static final void onChanged$2(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        if (((ChooseCoverVideoPlayerController) aObjectS74S0200000_17.l0).LJIIIZ().LJIJI != null) {
            C2200071Aws c2200071Aws = ((ChooseCoverVideoPlayerController) aObjectS74S0200000_17.l0).LJIIIZ().LJIJI;
            Intrinsics.checkNotNull(c2200071Aws);
            c2200071Aws.LIZJ(true, false);
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS74S0200000_17.l1;
            AudioEffectParam audioEffectParam = videoPublishEditModel.veAudioEffectParam;
            if (audioEffectParam != null) {
                ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = (ChooseCoverVideoPlayerController) aObjectS74S0200000_17.l0;
                audioEffectParam.setShowErrorToast(false);
                audioEffectParam.setPreprocessResult(null);
                chooseCoverVideoPlayerController.LJI.setValue(C715150Rug.LIZ(videoPublishEditModel.veAudioEffectParam));
            }
        }
    }

    public static final void onChanged$4(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        if (((DraftVideoPlayerController) aObjectS74S0200000_17.l0).LIZ().LJIJI != null) {
            C2200071Aws c2200071Aws = ((DraftVideoPlayerController) aObjectS74S0200000_17.l0).LIZ().LJIJI;
            Intrinsics.checkNotNull(c2200071Aws);
            c2200071Aws.LIZJ(true, false);
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS74S0200000_17.l1;
            AudioEffectParam audioEffectParam = videoPublishEditModel.veAudioEffectParam;
            if (audioEffectParam != null) {
                DraftVideoPlayerController draftVideoPlayerController = (DraftVideoPlayerController) aObjectS74S0200000_17.l0;
                audioEffectParam.setShowErrorToast(false);
                audioEffectParam.setPreprocessResult(null);
                draftVideoPlayerController.LJ.setValue(C715150Rug.LIZ(videoPublishEditModel.veAudioEffectParam));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS74S0200000_17 r5, java.lang.Object r6) {
        /*
            X.0SLF r6 = (X.C0SLF) r6
            com.bytedance.ies.nle.editor_jni.NLETrack r0 = r6.LIZ
            r2 = 0
            if (r0 == 0) goto L72
            com.bytedance.ies.nle.editor_jni.NLETrackType r1 = X.C722920SHf.LJIILJJIL(r0)
        Lb:
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.AUDIO
            if (r1 != r0) goto L25
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity r0 = (com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity) r0
            com.ss.ugc.android.editor.bottom.DefaultBottomPanel r0 = r0.r
            if (r0 == 0) goto L24
            X.0SNd r1 = r0.LIZ()
            if (r1 == 0) goto L24
            java.lang.Object r0 = r5.l1
            java.lang.String[] r0 = (java.lang.String[]) r0
            r1.LIZLLL(r0)
        L24:
            return
        L25:
            com.bytedance.ies.nle.editor_jni.NLETrack r0 = r6.LIZ
            if (r0 == 0) goto L2d
            com.bytedance.ies.nle.editor_jni.NLETrackType r2 = X.C722920SHf.LJIILJJIL(r0)
        L2d:
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.VIDEO
            if (r2 != r0) goto L24
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = r6.LIZIZ
            if (r0 == 0) goto L5a
            boolean r1 = X.C721520SBv.LJIILL(r0)
            r0 = 1
            if (r1 != r0) goto L5a
        L3c:
            java.lang.String r4 = "video_normal_speed"
            java.lang.String r3 = "video_reverse"
            java.lang.String r2 = "video_volume"
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity r0 = (com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity) r0
            com.ss.ugc.android.editor.bottom.DefaultBottomPanel r0 = r0.r
            if (r0 == 0) goto L24
            X.0SNd r1 = r0.LIZ()
            if (r1 == 0) goto L24
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4}
            r1.LIZIZ(r0)
            return
        L5a:
            r0 = 0
            goto L3c
        L5c:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity r0 = (com.ss.android.ugc.aweme.davinci.AdvancedEditorActivity) r0
            com.ss.ugc.android.editor.bottom.DefaultBottomPanel r0 = r0.r
            if (r0 == 0) goto L24
            X.0SNd r1 = r0.LIZ()
            if (r1 == 0) goto L24
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4}
            r1.LIZLLL(r0)
            return
        L72:
            r1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS74S0200000_17.onChanged$0(Y.AObjectS74S0200000_17, java.lang.Object):void");
    }

    public static final void onChanged$3(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        LifecycleOwner lifecycleOwner;
        Log.INSTANCE.d("SocialTextPublishItemController", "editStickerApiV2?.stickerService?.observe call");
        ((InterfaceC733950Sju) ((Function0) obj).invoke()).LJI((C0T0B) ((SocialTextPublishItemController) aObjectS74S0200000_17.l0).j.getValue());
        SocialTextPublishItemController socialTextPublishItemController = (SocialTextPublishItemController) aObjectS74S0200000_17.l0;
        View view = (View) socialTextPublishItemController.e.getValue();
        Object context = null;
        if (view != null) {
            context = view.getContext();
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
            C0QRY.LIZIZ.LIZ(socialTextPublishItemController.a, lifecycleOwner, new ALambdaS848S0100000_17(socialTextPublishItemController, 246));
        }
        final Lifecycle lifecycle = ((LifecycleOwner) aObjectS74S0200000_17.l1).getLifecycle();
        final SocialTextPublishItemController socialTextPublishItemController2 = (SocialTextPublishItemController) aObjectS74S0200000_17.l0;
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0T0C
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
                Function0<InterfaceC733950Sju> value;
                InterfaceC733950Sju interfaceC733950SjuInvoke;
                Log.INSTANCE.d("SocialTextPublishItemController", "unRegisterStickerListener call");
                SocialTextPublishItemController socialTextPublishItemController3 = socialTextPublishItemController2;
                InterfaceC730710Seg interfaceC730710SegLJFF = socialTextPublishItemController3.LJFF();
                if (interfaceC730710SegLJFF != null && (liveDataCe = interfaceC730710SegLJFF.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
                    interfaceC733950SjuInvoke.LJIIJJI((C0T0B) socialTextPublishItemController3.j.getValue());
                }
                lifecycle.removeObserver(this);
            }
        });
    }

    public static final void onChanged$6(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        float previewStartTime;
        int i;
        InfiniMusicPlayInfo infiniMusicPlayInfo;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        C723090SHw c723090SHw = (C723090SHw) obj;
        Observer observer = (Observer) aObjectS74S0200000_17.l0;
        if (c723090SHw != null && (aVMusic2 = c723090SHw.LIZ) != null) {
            previewStartTime = aVMusic2.getPreviewStartTime();
        } else {
            previewStartTime = 0.0f;
        }
        boolean z = false;
        if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
            i = aVMusic.shootDuration;
        } else {
            i = 0;
        }
        int musicStartTime = ((InfiniLyricStickerDependenciesDelegate) aObjectS74S0200000_17.l1).LJII().getEditorData().getAudioData().getMusicStartTime();
        if (c723090SHw != null && (infiniMusicPlayInfo = c723090SHw.LIZJ) != null) {
            z = infiniMusicPlayInfo.LIZJ;
        }
        observer.onChanged(new C716550Rww(previewStartTime, i, musicStartTime, z));
    }

    public static final void onChanged$7(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) aObjectS74S0200000_17.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = ((AwemeEditPreviewComponent) aObjectS74S0200000_17.l1).getSurfaceView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams2.width = layoutParams4.width;
        layoutParams2.height = layoutParams4.height;
        layoutParams2.topMargin = layoutParams4.topMargin;
        layoutParams2.leftMargin = layoutParams4.leftMargin;
        IStoryService iStoryService = ((AwemeEditPreviewComponent) aObjectS74S0200000_17.l1).V3;
        if (iStoryService != null) {
            iStoryService.avPerformanceLog(1, "stream-edit", "firstFrameView#updateLayoutParams");
        }
    }

    public static final void onChanged$8(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        ViewGroup.LayoutParams layoutParams = ((FrameLayout) aObjectS74S0200000_17.l0).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = ((AwemeEditPreviewComponent) aObjectS74S0200000_17.l1).getSurfaceView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams2.width = layoutParams4.width;
        layoutParams2.height = layoutParams4.height;
        layoutParams2.topMargin = layoutParams4.topMargin;
        layoutParams2.leftMargin = layoutParams4.leftMargin;
        IStoryService iStoryService = ((AwemeEditPreviewComponent) aObjectS74S0200000_17.l1).V3;
        if (iStoryService != null) {
            iStoryService.avPerformanceLog(1, "stream-edit", "firstFrameView#updateLayoutParams");
        }
    }

    public static final void onChanged$1(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        C724460SNd c724460SNdLIZ;
        C724470SNe c724470SNeLIZLLL;
        C724460SNd c724460SNdLIZ2;
        C724470SNe c724470SNeLIZLLL2;
        C721190SAo c721190SAo = (C721190SAo) obj;
        TrackPanel trackPanel = ((AdvancedEditorActivity) aObjectS74S0200000_17.l0).q;
        if (trackPanel != null) {
            trackPanel.LJFF();
        }
        NLEEditorContext nLEEditorContext = ((AdvancedEditorActivity) aObjectS74S0200000_17.l0).k;
        NLEEditorContext nLEEditorContext2 = null;
        if (nLEEditorContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            nLEEditorContext = null;
        }
        nLEEditorContext.getPlayer().pause();
        String string = ((AdvancedEditorActivity) aObjectS74S0200000_17.l0).getString(R.string.__res_0x7f110359);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C0SU7.LIZJ(string);
        if (c721190SAo.LIZ == NLETrackType.AUDIO) {
            NLEEditorContext nLEEditorContext3 = ((AdvancedEditorActivity) aObjectS74S0200000_17.l0).k;
            if (nLEEditorContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                nLEEditorContext3 = null;
            }
            List<NLETrack> listLJFF = C721520SBv.LJFF(C722920SHf.LJIIJ(nLEEditorContext3));
            if (listLJFF.isEmpty()) {
                TrackPanel trackPanel2 = ((AdvancedEditorActivity) aObjectS74S0200000_17.l0).q;
                if (trackPanel2 != null) {
                    trackPanel2.LIZIZ(TrackStyle.LINE);
                    return;
                }
                return;
            }
            NLETrack nLETrack = c721190SAo.LIZIZ;
            if (nLETrack == null) {
                NLETrack nLETrack2 = (NLETrack) CollectionsKt___CollectionsKt.lastOrNull((List) listLJFF);
                if (nLETrack2 == null) {
                    return;
                }
                AdvancedEditorActivity advancedEditorActivity = (AdvancedEditorActivity) aObjectS74S0200000_17.l0;
                String[] strArr = (String[]) aObjectS74S0200000_17.l1;
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrack2.LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
                Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
                while (it.hasNext()) {
                    NLETrackSlot next = it.next();
                    long j = 1000;
                    long jLJIIJJI = next.LJIIJJI() / j;
                    long jLIZLLL = next.LIZLLL() / j;
                    NLEEditorContext nLEEditorContext4 = advancedEditorActivity.k;
                    if (nLEEditorContext4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                        nLEEditorContext4 = null;
                    }
                    long jLJIIIIZZ = C722920SHf.LJIIIIZZ(nLEEditorContext4);
                    if (jLJIIJJI <= jLJIIIIZZ && jLJIIIIZZ <= jLIZLLL) {
                        TrackPanel trackPanel3 = advancedEditorActivity.q;
                        if (trackPanel3 != null) {
                            Intrinsics.checkNotNull(next);
                            trackPanel3.LIZLLL(next, TrackStyle.CLIP);
                        }
                    } else if (nLETrack2.LJJLIIJ().indexOf(next) == nLETrack2.LJJLIIJ().size() - 1) {
                        DefaultBottomPanel defaultBottomPanel = advancedEditorActivity.r;
                        if (defaultBottomPanel != null && (c724470SNeLIZLLL2 = defaultBottomPanel.LIZLLL()) != null) {
                            c724470SNeLIZLLL2.LIZIZ();
                        }
                        DefaultBottomPanel defaultBottomPanel2 = advancedEditorActivity.r;
                        if (defaultBottomPanel2 != null && (c724460SNdLIZ2 = defaultBottomPanel2.LIZ()) != null) {
                            c724460SNdLIZ2.LIZIZ(strArr);
                        }
                        NLEEditorContext nLEEditorContext5 = advancedEditorActivity.k;
                        if (nLEEditorContext5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editorContext");
                            nLEEditorContext5 = null;
                        }
                        C722920SHf.LJIJI(nLEEditorContext5, "selected_nle_track", nLETrack2);
                    }
                }
                return;
            }
            AdvancedEditorActivity advancedEditorActivity2 = (AdvancedEditorActivity) aObjectS74S0200000_17.l0;
            String[] strArr2 = (String[]) aObjectS74S0200000_17.l1;
            DefaultBottomPanel defaultBottomPanel3 = advancedEditorActivity2.r;
            if (defaultBottomPanel3 != null && (c724470SNeLIZLLL = defaultBottomPanel3.LIZLLL()) != null) {
                c724470SNeLIZLLL.LIZIZ();
            }
            DefaultBottomPanel defaultBottomPanel4 = advancedEditorActivity2.r;
            if (defaultBottomPanel4 != null && (c724460SNdLIZ = defaultBottomPanel4.LIZ()) != null) {
                c724460SNdLIZ.LIZIZ(strArr2);
            }
            ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLETrack.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
            if (!(true ^ arrayListLJJLIIJ2.isEmpty())) {
                return;
            }
            NLEEditorContext nLEEditorContext6 = advancedEditorActivity2.k;
            if (nLEEditorContext6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editorContext");
            } else {
                nLEEditorContext2 = nLEEditorContext6;
            }
            C722920SHf.LJIJI(nLEEditorContext2, "selected_nle_track", nLETrack);
        }
    }

    public static final void onChanged$5(AObjectS74S0200000_17 aObjectS74S0200000_17, Object obj) {
        NLETrackType nLETrackTypeLJIILJJIL;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ2;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ3;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ4;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ5;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ6;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ7;
        TrackPanelSlotType trackPanelSlotTypeLIZIZ8;
        EditMode editModeOM0;
        C0SLF c0slf = (C0SLF) obj;
        NLEModel nLEModelLJIIJ = C722920SHf.LJIIJ((NLEEditorContext) aObjectS74S0200000_17.l0);
        NLETrack nLETrack = c0slf.LIZ;
        if (nLETrack == null) {
            if (c0slf.LIZIZ == null) {
                NLETrackSlot nLETrackSlot = c0slf.LIZJ;
                if (nLETrackSlot != null) {
                    trackPanelSlotTypeLIZIZ8 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot);
                } else {
                    trackPanelSlotTypeLIZIZ8 = null;
                }
                if (trackPanelSlotTypeLIZIZ8 != null) {
                    switch (C0SPW.LIZIZ[trackPanelSlotTypeLIZIZ8.ordinal()]) {
                        case 1:
                            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.STICKER, null);
                            break;
                        case 2:
                            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.TEXT, null);
                            break;
                        case 3:
                        case 4:
                            ADVEditorBottomBarComponentV2 aDVEditorBottomBarComponentV2 = (ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1;
                            BottomBarMenu bottomBarMenu = aDVEditorBottomBarComponentV2.r;
                            BottomBarMenu bottomBarMenu2 = BottomBarMenu.TEXT;
                            if (bottomBarMenu != bottomBarMenu2 && bottomBarMenu != BottomBarMenu.STICKER) {
                                bottomBarMenu = bottomBarMenu2;
                            }
                            aDVEditorBottomBarComponentV2.Pr(bottomBarMenu, null);
                            break;
                        case 5:
                            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.EFFECT, null);
                            break;
                        case 6:
                            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.MUSIC, null);
                            break;
                    }
                    return;
                }
                C0SPE c0speU0 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
                if (c0speU0 != null && (editModeOM0 = c0speU0.OM0()) != null) {
                    int i = C0SPW.LIZ[editModeOM0.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.EFFECT, null);
                                    return;
                                }
                            } else {
                                ADVEditorBottomBarComponentV2 aDVEditorBottomBarComponentV22 = (ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1;
                                BottomBarMenu bottomBarMenu3 = aDVEditorBottomBarComponentV22.r;
                                BottomBarMenu bottomBarMenu4 = BottomBarMenu.TEXT;
                                if (bottomBarMenu3 != bottomBarMenu4 && bottomBarMenu3 != BottomBarMenu.STICKER) {
                                    bottomBarMenu3 = bottomBarMenu4;
                                }
                                aDVEditorBottomBarComponentV22.Pr(bottomBarMenu3, null);
                                return;
                            }
                        } else {
                            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.DEFAULT, null);
                            return;
                        }
                    } else {
                        ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.MUSIC, null);
                        return;
                    }
                }
                ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.DEFAULT, null);
                return;
            }
            nLETrackTypeLJIILJJIL = null;
        } else {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrack);
        }
        if (nLETrackTypeLJIILJJIL == NLETrackType.VIDEO) {
            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.CUT, null);
            return;
        }
        if (ADVEditorSupportSoundEffect.LIZ()) {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(TrackPanelSlotType.MUSIC);
            NLETrackSlot nLETrackSlot2 = c0slf.LIZIZ;
            if (nLETrackSlot2 != null) {
                trackPanelSlotTypeLIZIZ7 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot2);
            } else {
                trackPanelSlotTypeLIZIZ7 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(listListOf, trackPanelSlotTypeLIZIZ7)) {
                NLETrackSlot nLETrackSlot3 = c0slf.LIZIZ;
                if (nLETrackSlot3 != null && C721520SBv.LJIIZILJ(nLETrackSlot3)) {
                    ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.ADD_SOUND_EFFECT, null);
                    C0SPE c0speU02 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
                    if (c0speU02 == null) {
                        return;
                    }
                    c0speU02.oh1(EditMode.MUSIC_SPLIT);
                    return;
                }
                ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.ADD_MUSIC, null);
                C0SPE c0speU03 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
                if (c0speU03 == null) {
                    return;
                }
                c0speU03.oh1(EditMode.MUSIC_SPLIT);
                return;
            }
        }
        NLETrackSlot nLETrackSlot4 = c0slf.LIZIZ;
        if (nLETrackSlot4 != null) {
            trackPanelSlotTypeLIZIZ = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot4);
        } else {
            trackPanelSlotTypeLIZIZ = null;
        }
        if (trackPanelSlotTypeLIZIZ == TrackPanelSlotType.MUSIC) {
            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.MUSIC, null);
            return;
        }
        NLETrackSlot nLETrackSlot5 = c0slf.LIZIZ;
        if (nLETrackSlot5 != null) {
            trackPanelSlotTypeLIZIZ2 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot5);
        } else {
            trackPanelSlotTypeLIZIZ2 = null;
        }
        if (trackPanelSlotTypeLIZIZ2 == TrackPanelSlotType.NLE_RENDER_INFO_STICKER) {
            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.ADD_STICKER, null);
            C0SPE c0speU04 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
            if (c0speU04 == null) {
                return;
            }
            c0speU04.oh1(EditMode.STICKER);
            return;
        }
        NLETrackSlot nLETrackSlot6 = c0slf.LIZIZ;
        if (nLETrackSlot6 != null) {
            trackPanelSlotTypeLIZIZ3 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot6);
        } else {
            trackPanelSlotTypeLIZIZ3 = null;
        }
        if (trackPanelSlotTypeLIZIZ3 == TrackPanelSlotType.TEXT) {
            ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.ADD_TEXT, null);
            C0SPE c0speU05 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
            if (c0speU05 == null) {
                return;
            }
            c0speU05.oh1(EditMode.STICKER);
            return;
        }
        NLETrackSlot nLETrackSlot7 = c0slf.LIZIZ;
        if (nLETrackSlot7 != null) {
            trackPanelSlotTypeLIZIZ4 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot7);
        } else {
            trackPanelSlotTypeLIZIZ4 = null;
        }
        if (trackPanelSlotTypeLIZIZ4 != TrackPanelSlotType.SUBTITLE) {
            NLETrackSlot nLETrackSlot8 = c0slf.LIZIZ;
            if (nLETrackSlot8 != null) {
                trackPanelSlotTypeLIZIZ5 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot8);
            } else {
                trackPanelSlotTypeLIZIZ5 = null;
            }
            if (trackPanelSlotTypeLIZIZ5 != TrackPanelSlotType.SUBTITLE_TEXT_TEMPLATE) {
                NLETrackSlot nLETrackSlot9 = c0slf.LIZIZ;
                if (nLETrackSlot9 != null) {
                    trackPanelSlotTypeLIZIZ6 = ADVEditorExtKt.LIZIZ(nLEModelLJIIJ, nLETrackSlot9);
                } else {
                    trackPanelSlotTypeLIZIZ6 = null;
                }
                if (trackPanelSlotTypeLIZIZ6 != TrackPanelSlotType.EFFECT) {
                    return;
                }
                ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.GRAPHIC_EFFECT, null);
                C0SPE c0speU06 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
                if (c0speU06 == null) {
                    return;
                }
                c0speU06.oh1(EditMode.EFFECT);
                return;
            }
        }
        ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).Pr(BottomBarMenu.SUBTITLE, null);
        C0SPE c0speU07 = ((ADVEditorBottomBarComponentV2) aObjectS74S0200000_17.l1).u0();
        if (c0speU07 == null) {
            return;
        }
        c0speU07.oh1(EditMode.STICKER);
    }

    public AObjectS74S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
